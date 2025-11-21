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
@DisplayName("Testes unitários para a classe FuncionarioDAO")
class FuncionarioDAOTest {

    private FuncionarioDAO funcionarioDAO;
    private Connection connection;
    private PreparedStatement preparedStatement;
    private ResultSet resultSet;

    @BeforeEach
    void setUp() throws SQLException {
        funcionarioDAO = new FuncionarioDAO();
        connection = mock(Connection.class);
        preparedStatement = mock(PreparedStatement.class);
        resultSet = mock(ResultSet.class);
    }

    @Test
    @DisplayName("Deve buscar ID de funcionário por CPF com sucesso")
    void deveBuscarIdFuncionarioPorCpfComSucesso() throws SQLException {
        String cpf = "12345678900";
        Integer idEsperado = 10;

        try (MockedStatic<DatabaseConnection> mockedConnection = mockStatic(DatabaseConnection.class)) {
            mockedConnection.when(DatabaseConnection::getConnection).thenReturn(connection);
            when(connection.prepareStatement(anyString())).thenReturn(preparedStatement);
            when(preparedStatement.executeQuery()).thenReturn(resultSet);
            when(resultSet.next()).thenReturn(true);
            when(resultSet.getInt("idFuncionario")).thenReturn(idEsperado);

            Integer id = funcionarioDAO.buscarIdPorCpf(cpf);

            assertNotNull(id);
            assertEquals(idEsperado, id);
            verify(preparedStatement).setString(1, cpf);
        }
    }

    @Test
    @DisplayName("Deve retornar null quando funcionário não encontrado")
    void deveRetornarNullQuandoFuncionarioNaoEncontrado() throws SQLException {
        String cpf = "99999999999";

        try (MockedStatic<DatabaseConnection> mockedConnection = mockStatic(DatabaseConnection.class)) {
            mockedConnection.when(DatabaseConnection::getConnection).thenReturn(connection);
            when(connection.prepareStatement(anyString())).thenReturn(preparedStatement);
            when(preparedStatement.executeQuery()).thenReturn(resultSet);
            when(resultSet.next()).thenReturn(false);

            Integer id = funcionarioDAO.buscarIdPorCpf(cpf);

            assertNull(id);
            verify(preparedStatement).setString(1, cpf);
        }
    }

    @Test
    @DisplayName("Deve verificar se funcionário existe retornando true")
    void deveVerificarSeFuncionarioExisteRetornandoTrue() throws SQLException {
        String cpf = "12345678900";
        Integer id = 5;

        try (MockedStatic<DatabaseConnection> mockedConnection = mockStatic(DatabaseConnection.class)) {
            mockedConnection.when(DatabaseConnection::getConnection).thenReturn(connection);
            when(connection.prepareStatement(anyString())).thenReturn(preparedStatement);
            when(preparedStatement.executeQuery()).thenReturn(resultSet);
            when(resultSet.next()).thenReturn(true);
            when(resultSet.getInt("idFuncionario")).thenReturn(id);

            boolean existe = funcionarioDAO.existeFuncionario(cpf);

            assertTrue(existe);
            verify(preparedStatement).setString(1, cpf);
        }
    }

    @Test
    @DisplayName("Deve verificar se funcionário existe retornando false")
    void deveVerificarSeFuncionarioExisteRetornandoFalse() throws SQLException {
        String cpf = "99999999999";

        try (MockedStatic<DatabaseConnection> mockedConnection = mockStatic(DatabaseConnection.class)) {
            mockedConnection.when(DatabaseConnection::getConnection).thenReturn(connection);
            when(connection.prepareStatement(anyString())).thenReturn(preparedStatement);
            when(preparedStatement.executeQuery()).thenReturn(resultSet);
            when(resultSet.next()).thenReturn(false);

            boolean existe = funcionarioDAO.existeFuncionario(cpf);

            assertFalse(existe);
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
                funcionarioDAO.buscarIdPorCpf(cpf);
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

            funcionarioDAO.buscarIdPorCpf(cpf);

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
            when(resultSet.getInt("idFuncionario")).thenReturn(idZero);

            Integer id = funcionarioDAO.buscarIdPorCpf(cpf);

            assertNotNull(id);
            assertEquals(idZero, id);
        }
    }

    @Test
    @DisplayName("Deve usar existeFuncionario corretamente baseado em buscarIdPorCpf")
    void deveUsarExisteFuncionarioCorretamente() throws SQLException {
        String cpfExistente = "12345678900";
        String cpfInexistente = "99999999999";

        try (MockedStatic<DatabaseConnection> mockedConnection = mockStatic(DatabaseConnection.class)) {
            mockedConnection.when(DatabaseConnection::getConnection).thenReturn(connection);
            when(connection.prepareStatement(anyString())).thenReturn(preparedStatement);
            when(preparedStatement.executeQuery()).thenReturn(resultSet);

            // CPF existente
            when(resultSet.next()).thenReturn(true);
            when(resultSet.getInt("idFuncionario")).thenReturn(5);
            assertTrue(funcionarioDAO.existeFuncionario(cpfExistente));

            // CPF inexistente
            when(resultSet.next()).thenReturn(false);
            assertFalse(funcionarioDAO.existeFuncionario(cpfInexistente));
        }
    }
}
