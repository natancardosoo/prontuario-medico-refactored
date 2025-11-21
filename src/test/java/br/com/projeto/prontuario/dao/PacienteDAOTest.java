package br.com.projeto.prontuario.dao;

import br.com.projeto.prontuario.config.DatabaseConnection;
import br.com.projeto.prontuario.model.Paciente;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.MockedStatic;
import org.mockito.junit.jupiter.MockitoExtension;

import java.sql.*;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
@DisplayName("Testes unitários para a classe PacienteDAO")
class PacienteDAOTest {

    private PacienteDAO pacienteDAO;
    private Connection connection;
    private PreparedStatement preparedStatement;
    private ResultSet resultSet;

    @BeforeEach
    void setUp() throws SQLException {
        pacienteDAO = new PacienteDAO();
        connection = mock(Connection.class);
        preparedStatement = mock(PreparedStatement.class);
        resultSet = mock(ResultSet.class);
    }

    @Test
    @DisplayName("Deve buscar paciente por CPF com sucesso")
    void deveBuscarPacientePorCpfComSucesso() throws SQLException {
        String cpf = "12345678900";
        String nome = "João Silva";
        String email = "joao@email.com";
        String dataNasc = "1990-01-15";
        String celular = "11999999999";
        String endereco = "Rua Teste, 123";
        String cidade = "São Paulo";
        String cep = "01234567";
        int nrSUS = 123456789;
        String genero = "Masculino";

        try (MockedStatic<DatabaseConnection> mockedConnection = mockStatic(DatabaseConnection.class)) {
            mockedConnection.when(DatabaseConnection::getConnection).thenReturn(connection);
            when(connection.prepareStatement(anyString())).thenReturn(preparedStatement);
            when(preparedStatement.executeQuery()).thenReturn(resultSet);
            when(resultSet.next()).thenReturn(true);
            when(resultSet.getString("cpf")).thenReturn(cpf);
            when(resultSet.getString("nome")).thenReturn(nome);
            when(resultSet.getString("email")).thenReturn(email);
            when(resultSet.getString("data_nasc")).thenReturn(dataNasc);
            when(resultSet.getString("celular")).thenReturn(celular);
            when(resultSet.getString("endereco")).thenReturn(endereco);
            when(resultSet.getString("cidade")).thenReturn(cidade);
            when(resultSet.getString("cep")).thenReturn(cep);
            when(resultSet.getInt("nr_SUS")).thenReturn(nrSUS);
            when(resultSet.getString("genero")).thenReturn(genero);

            Paciente paciente = pacienteDAO.buscarPorCpf(cpf);

            assertNotNull(paciente);
            assertEquals(cpf, paciente.getCpf());
            assertEquals(nome, paciente.getNome());
            assertEquals(email, paciente.getEmail());
            assertEquals(dataNasc, paciente.getData_nasc());
            assertEquals(celular, paciente.getCelular());
            assertEquals(endereco, paciente.getEndereco());
            assertEquals(cidade, paciente.getCidade());
            assertEquals(cep, paciente.getCep());
            assertEquals(nrSUS, paciente.getNr_SUS());
            assertEquals(genero, paciente.getGenero());

            verify(preparedStatement).setString(1, cpf);
        }
    }

    @Test
    @DisplayName("Deve retornar null quando paciente não encontrado")
    void deveRetornarNullQuandoPacienteNaoEncontrado() throws SQLException {
        String cpf = "99999999999";

        try (MockedStatic<DatabaseConnection> mockedConnection = mockStatic(DatabaseConnection.class)) {
            mockedConnection.when(DatabaseConnection::getConnection).thenReturn(connection);
            when(connection.prepareStatement(anyString())).thenReturn(preparedStatement);
            when(preparedStatement.executeQuery()).thenReturn(resultSet);
            when(resultSet.next()).thenReturn(false);

            Paciente paciente = pacienteDAO.buscarPorCpf(cpf);

            assertNull(paciente);
            verify(preparedStatement).setString(1, cpf);
        }
    }

    @Test
    @DisplayName("Deve lançar SQLException quando houver erro na conexão")
    void deveLancarSQLExceptionQuandoErroNaConexao() {
        try (MockedStatic<DatabaseConnection> mockedConnection = mockStatic(DatabaseConnection.class)) {
            mockedConnection.when(DatabaseConnection::getConnection)
                    .thenThrow(new SQLException("Erro de conexão"));

            assertThrows(SQLException.class, () -> {
                pacienteDAO.buscarPorCpf("12345678900");
            });
        }
    }

    @Test
    @DisplayName("Deve verificar se CPF existe retornando true")
    void deveVerificarSeCpfExisteRetornandoTrue() throws SQLException {
        String cpf = "12345678900";

        try (MockedStatic<DatabaseConnection> mockedConnection = mockStatic(DatabaseConnection.class)) {
            mockedConnection.when(DatabaseConnection::getConnection).thenReturn(connection);
            when(connection.prepareStatement(anyString())).thenReturn(preparedStatement);
            when(preparedStatement.executeQuery()).thenReturn(resultSet);
            when(resultSet.next()).thenReturn(true);
            when(resultSet.getString("cpf")).thenReturn(cpf);
            when(resultSet.getString("nome")).thenReturn("Nome");
            when(resultSet.getString("email")).thenReturn("email@test.com");
            when(resultSet.getString("data_nasc")).thenReturn("1990-01-01");
            when(resultSet.getString("celular")).thenReturn("11999999999");
            when(resultSet.getString("endereco")).thenReturn("Endereço");
            when(resultSet.getString("cidade")).thenReturn("Cidade");
            when(resultSet.getString("cep")).thenReturn("01234567");
            when(resultSet.getInt("nr_SUS")).thenReturn(123456789);
            when(resultSet.getString("genero")).thenReturn("Masculino");

            boolean existe = pacienteDAO.existeCpf(cpf);

            assertTrue(existe);
        }
    }

    @Test
    @DisplayName("Deve verificar se CPF existe retornando false")
    void deveVerificarSeCpfExisteRetornandoFalse() throws SQLException {
        String cpf = "99999999999";

        try (MockedStatic<DatabaseConnection> mockedConnection = mockStatic(DatabaseConnection.class)) {
            mockedConnection.when(DatabaseConnection::getConnection).thenReturn(connection);
            when(connection.prepareStatement(anyString())).thenReturn(preparedStatement);
            when(preparedStatement.executeQuery()).thenReturn(resultSet);
            when(resultSet.next()).thenReturn(false);

            boolean existe = pacienteDAO.existeCpf(cpf);

            assertFalse(existe);
        }
    }

    @Test
    @DisplayName("Deve fechar recursos corretamente")
    void deveFecharRecursosCorretamente() throws SQLException {
        String cpf = "12345678900";

        try (MockedStatic<DatabaseConnection> mockedConnection = mockStatic(DatabaseConnection.class)) {
            mockedConnection.when(DatabaseConnection::getConnection).thenReturn(connection);
            when(connection.prepareStatement(anyString())).thenReturn(preparedStatement);
            when(preparedStatement.executeQuery()).thenReturn(resultSet);
            when(resultSet.next()).thenReturn(false);

            pacienteDAO.buscarPorCpf(cpf);

            // Verifica se os recursos foram fechados (try-with-resources)
            verify(preparedStatement).close();
            verify(resultSet).close();
        }
    }
}
