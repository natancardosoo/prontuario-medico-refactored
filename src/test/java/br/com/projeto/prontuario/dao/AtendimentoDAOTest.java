package br.com.projeto.prontuario.dao;

import br.com.projeto.prontuario.config.DatabaseConnection;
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
@DisplayName("Testes unitários para a classe AtendimentoDAO")
class AtendimentoDAOTest {

    private AtendimentoDAO atendimentoDAO;
    private Connection connection;
    private PreparedStatement preparedStatement;
    private ResultSet resultSet;

    @BeforeEach
    void setUp() throws SQLException {
        atendimentoDAO = new AtendimentoDAO();
        connection = mock(Connection.class);
        preparedStatement = mock(PreparedStatement.class);
        resultSet = mock(ResultSet.class);
    }

    @Test
    @DisplayName("Deve buscar ID de atendimento por CPF do paciente com sucesso")
    void deveBuscarIdAtendimentoPorCpfPacienteComSucesso() throws SQLException {
        String cpf = "12345678900";
        Integer idEsperado = 5;

        try (MockedStatic<DatabaseConnection> mockedConnection = mockStatic(DatabaseConnection.class)) {
            mockedConnection.when(DatabaseConnection::getConnection).thenReturn(connection);
            when(connection.prepareStatement(anyString())).thenReturn(preparedStatement);
            when(preparedStatement.executeQuery()).thenReturn(resultSet);
            when(resultSet.next()).thenReturn(true);
            when(resultSet.getInt("idAtendimento")).thenReturn(idEsperado);

            Integer id = atendimentoDAO.buscarIdPorCpfPaciente(cpf);

            assertNotNull(id);
            assertEquals(idEsperado, id);
            verify(preparedStatement).setString(1, cpf);
        }
    }

    @Test
    @DisplayName("Deve retornar null quando não há atendimento para o CPF")
    void deveRetornarNullQuandoNaoHaAtendimento() throws SQLException {
        String cpf = "99999999999";

        try (MockedStatic<DatabaseConnection> mockedConnection = mockStatic(DatabaseConnection.class)) {
            mockedConnection.when(DatabaseConnection::getConnection).thenReturn(connection);
            when(connection.prepareStatement(anyString())).thenReturn(preparedStatement);
            when(preparedStatement.executeQuery()).thenReturn(resultSet);
            when(resultSet.next()).thenReturn(false);

            Integer id = atendimentoDAO.buscarIdPorCpfPaciente(cpf);

            assertNull(id);
            verify(preparedStatement).setString(1, cpf);
        }
    }

    @Test
    @DisplayName("Deve retornar o último ID quando há múltiplos atendimentos")
    void deveRetornarUltimoIdQuandoHaMultiplosAtendimentos() throws SQLException {
        String cpf = "12345678900";
        Integer primeiroId = 3;
        Integer segundoId = 5;
        Integer terceiroId = 7;

        try (MockedStatic<DatabaseConnection> mockedConnection = mockStatic(DatabaseConnection.class)) {
            mockedConnection.when(DatabaseConnection::getConnection).thenReturn(connection);
            when(connection.prepareStatement(anyString())).thenReturn(preparedStatement);
            when(preparedStatement.executeQuery()).thenReturn(resultSet);
            when(resultSet.next()).thenReturn(true, true, true, false);
            when(resultSet.getInt("idAtendimento"))
                    .thenReturn(primeiroId, segundoId, terceiroId);

            Integer id = atendimentoDAO.buscarIdPorCpfPaciente(cpf);

            assertNotNull(id);
            assertEquals(terceiroId, id); // Deve retornar o último
            verify(preparedStatement).setString(1, cpf);
        }
    }

    @Test
    @DisplayName("Deve lançar SQLException quando houver erro na conexão")
    void deveLancarSQLExceptionQuandoErroNaConexao() {
        String cpf = "12345678900";

        try (MockedStatic<DatabaseConnection> mockedConnection = mockStatic(DatabaseConnection.class)) {
            mockedConnection.when(DatabaseConnection::getConnection)
                    .thenThrow(new SQLException("Erro de conexão"));

            assertThrows(SQLException.class, () -> {
                atendimentoDAO.buscarIdPorCpfPaciente(cpf);
            });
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

            atendimentoDAO.buscarIdPorCpfPaciente(cpf);

            // Verifica se os recursos foram fechados (try-with-resources)
            verify(preparedStatement).close();
            verify(resultSet).close();
        }
    }

    @Test
    @DisplayName("Deve lidar com ID zero")
    void deveLidarComIdZero() throws SQLException {
        String cpf = "12345678900";
        Integer idZero = 0;

        try (MockedStatic<DatabaseConnection> mockedConnection = mockStatic(DatabaseConnection.class)) {
            mockedConnection.when(DatabaseConnection::getConnection).thenReturn(connection);
            when(connection.prepareStatement(anyString())).thenReturn(preparedStatement);
            when(preparedStatement.executeQuery()).thenReturn(resultSet);
            when(resultSet.next()).thenReturn(true);
            when(resultSet.getInt("idAtendimento")).thenReturn(idZero);

            Integer id = atendimentoDAO.buscarIdPorCpfPaciente(cpf);

            assertNotNull(id);
            assertEquals(idZero, id);
        }
    }
}
