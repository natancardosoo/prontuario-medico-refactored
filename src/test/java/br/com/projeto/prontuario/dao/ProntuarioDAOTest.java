package br.com.projeto.prontuario.dao;

import br.com.projeto.prontuario.config.DatabaseConnection;
import br.com.projeto.prontuario.model.ProntuarioMedico;
import br.com.projeto.prontuario.model.TabelaEntidade;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.MockedStatic;
import org.mockito.junit.jupiter.MockitoExtension;

import java.sql.*;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
@DisplayName("Testes unitários para a classe ProntuarioDAO")
class ProntuarioDAOTest {

    private ProntuarioDAO prontuarioDAO;
    private Connection connection;
    private PreparedStatement preparedStatement;
    private ResultSet resultSet;

    @BeforeEach
    void setUp() throws SQLException {
        prontuarioDAO = new ProntuarioDAO();
        connection = mock(Connection.class);
        preparedStatement = mock(PreparedStatement.class);
        resultSet = mock(ResultSet.class);
    }

    @Test
    @DisplayName("Deve inserir prontuário com sucesso")
    void deveInserirProntuarioComSucesso() throws SQLException {
        ProntuarioMedico prontuario = new ProntuarioMedico(
                "Anamnese teste",
                "Plano terapêutico",
                "Encaminhamento",
                "1",
                "1");

        try (MockedStatic<DatabaseConnection> mockedConnection = mockStatic(DatabaseConnection.class)) {
            mockedConnection.when(DatabaseConnection::getConnection).thenReturn(connection);
            when(connection.prepareStatement(anyString())).thenReturn(preparedStatement);
            when(preparedStatement.executeUpdate()).thenReturn(1);

            assertDoesNotThrow(() -> prontuarioDAO.inserir(prontuario));

            verify(preparedStatement).setString(1, prontuario.getId_Funcionario());
            verify(preparedStatement).setString(2, prontuario.getId_Atendimento());
            verify(preparedStatement).setString(3, prontuario.getAnamnese());
            verify(preparedStatement).setString(4, prontuario.getPlano_terapeutico());
            verify(preparedStatement).setString(5, prontuario.getEncaminhamento());
            verify(preparedStatement).executeUpdate();
        }
    }

    @Test
    @DisplayName("Deve lançar SQLException ao inserir com erro")
    void deveLancarSQLExceptionAoInserirComErro() {
        ProntuarioMedico prontuario = new ProntuarioMedico(
                "Anamnese", "Plano", "Encaminhamento", "1", "1");

        try (MockedStatic<DatabaseConnection> mockedConnection = mockStatic(DatabaseConnection.class)) {
            mockedConnection.when(DatabaseConnection::getConnection)
                    .thenThrow(new SQLException("Erro de conexão"));

            assertThrows(SQLException.class, () -> {
                prontuarioDAO.inserir(prontuario);
            });
        }
    }

    @Test
    @DisplayName("Deve listar prontuários por CPF do paciente")
    void deveListarProntuariosPorCpfPaciente() throws SQLException {
        String cpf = "12345678900";

        try (MockedStatic<DatabaseConnection> mockedConnection = mockStatic(DatabaseConnection.class)) {
            mockedConnection.when(DatabaseConnection::getConnection).thenReturn(connection);
            when(connection.prepareStatement(anyString())).thenReturn(preparedStatement);
            when(preparedStatement.executeQuery()).thenReturn(resultSet);

            when(resultSet.next()).thenReturn(true, true, false);
            when(resultSet.getString("idProntuario")).thenReturn("1", "2");
            when(resultSet.getString("nome")).thenReturn("Dr. João", "Dr. Maria");
            when(resultSet.getString("data_atendimento")).thenReturn("20240115", "20240220");

            List<TabelaEntidade> lista = prontuarioDAO.listarPorCpfPaciente(cpf);

            assertNotNull(lista);
            assertEquals(2, lista.size());
            assertEquals("1", lista.get(0).getId());
            assertEquals("Dr. João", lista.get(0).getNomeMedico());
            assertEquals("15/01/2024", lista.get(0).getData());
            assertEquals("2", lista.get(1).getId());
            assertEquals("Dr. Maria", lista.get(1).getNomeMedico());
            assertEquals("20/02/2024", lista.get(1).getData());

            verify(preparedStatement).setString(1, cpf);
        }
    }

    @Test
    @DisplayName("Deve retornar lista vazia quando não há prontuários")
    void deveRetornarListaVaziaQuandoNaoHaProntuarios() throws SQLException {
        String cpf = "99999999999";

        try (MockedStatic<DatabaseConnection> mockedConnection = mockStatic(DatabaseConnection.class)) {
            mockedConnection.when(DatabaseConnection::getConnection).thenReturn(connection);
            when(connection.prepareStatement(anyString())).thenReturn(preparedStatement);
            when(preparedStatement.executeQuery()).thenReturn(resultSet);
            when(resultSet.next()).thenReturn(false);

            List<TabelaEntidade> lista = prontuarioDAO.listarPorCpfPaciente(cpf);

            assertNotNull(lista);
            assertTrue(lista.isEmpty());
        }
    }

    @Test
    @DisplayName("Deve formatar data corretamente")
    void deveFormatarDataCorretamente() throws SQLException {
        String cpf = "12345678900";

        try (MockedStatic<DatabaseConnection> mockedConnection = mockStatic(DatabaseConnection.class)) {
            mockedConnection.when(DatabaseConnection::getConnection).thenReturn(connection);
            when(connection.prepareStatement(anyString())).thenReturn(preparedStatement);
            when(preparedStatement.executeQuery()).thenReturn(resultSet);
            when(resultSet.next()).thenReturn(true, false);
            when(resultSet.getString("idProntuario")).thenReturn("1");
            when(resultSet.getString("nome")).thenReturn("Dr. Teste");
            // Data no formato YYYYMMDD
            when(resultSet.getString("data_atendimento")).thenReturn("20240315");

            List<TabelaEntidade> lista = prontuarioDAO.listarPorCpfPaciente(cpf);

            assertEquals(1, lista.size());
            assertEquals("15/03/2024", lista.get(0).getData());
        }
    }

    @Test
    @DisplayName("Deve obter prontuário por ID com sucesso")
    void deveObterProntuarioPorIdComSucesso() throws SQLException {
        String idProntuario = "5";
        String anamnese = "Anamnese teste";
        String planoTerapeutico = "Plano teste";
        String encaminhamento = "Encaminhamento teste";
        String cpf = "12345678900";

        try (MockedStatic<DatabaseConnection> mockedConnection = mockStatic(DatabaseConnection.class)) {
            mockedConnection.when(DatabaseConnection::getConnection).thenReturn(connection);
            when(connection.prepareStatement(anyString())).thenReturn(preparedStatement);
            when(preparedStatement.executeQuery()).thenReturn(resultSet);
            when(resultSet.next()).thenReturn(true);
            when(resultSet.getString("anamnese")).thenReturn(anamnese);
            when(resultSet.getString("plano_terapeutico")).thenReturn(planoTerapeutico);
            when(resultSet.getString("encaminhamento")).thenReturn(encaminhamento);
            when(resultSet.getString("cpf")).thenReturn(cpf);

            List<String> dados = prontuarioDAO.obterPorId(idProntuario);

            assertNotNull(dados);
            assertEquals(4, dados.size());
            assertEquals(anamnese, dados.get(0));
            assertEquals(planoTerapeutico, dados.get(1));
            assertEquals(encaminhamento, dados.get(2));
            assertEquals(cpf, dados.get(3));

            verify(preparedStatement).setString(1, idProntuario);
        }
    }

    @Test
    @DisplayName("Deve retornar lista vazia quando prontuário não encontrado")
    void deveRetornarListaVaziaQuandoProntuarioNaoEncontrado() throws SQLException {
        String idProntuario = "999";

        try (MockedStatic<DatabaseConnection> mockedConnection = mockStatic(DatabaseConnection.class)) {
            mockedConnection.when(DatabaseConnection::getConnection).thenReturn(connection);
            when(connection.prepareStatement(anyString())).thenReturn(preparedStatement);
            when(preparedStatement.executeQuery()).thenReturn(resultSet);
            when(resultSet.next()).thenReturn(false);

            List<String> dados = prontuarioDAO.obterPorId(idProntuario);

            assertNotNull(dados);
            assertTrue(dados.isEmpty());
        }
    }

    @Test
    @DisplayName("Deve lidar com valores nulos no resultado")
    void deveLidarComValoresNulosNoResultado() throws SQLException {
        String idProntuario = "5";

        try (MockedStatic<DatabaseConnection> mockedConnection = mockStatic(DatabaseConnection.class)) {
            mockedConnection.when(DatabaseConnection::getConnection).thenReturn(connection);
            when(connection.prepareStatement(anyString())).thenReturn(preparedStatement);
            when(preparedStatement.executeQuery()).thenReturn(resultSet);
            when(resultSet.next()).thenReturn(true);
            when(resultSet.getString("anamnese")).thenReturn(null);
            when(resultSet.getString("plano_terapeutico")).thenReturn(null);
            when(resultSet.getString("encaminhamento")).thenReturn(null);
            when(resultSet.getString("cpf")).thenReturn(null);

            List<String> dados = prontuarioDAO.obterPorId(idProntuario);

            assertNotNull(dados);
            assertEquals(4, dados.size());
            assertNull(dados.get(0));
            assertNull(dados.get(1));
            assertNull(dados.get(2));
            assertNull(dados.get(3));
        }
    }

    @Test
    @DisplayName("Deve fechar recursos corretamente ao inserir")
    void deveFecharRecursosCorretamenteAoInserir() throws SQLException {
        ProntuarioMedico prontuario = new ProntuarioMedico(
                "Anamnese", "Plano", "Encaminhamento", "1", "1");

        try (MockedStatic<DatabaseConnection> mockedConnection = mockStatic(DatabaseConnection.class)) {
            mockedConnection.when(DatabaseConnection::getConnection).thenReturn(connection);
            when(connection.prepareStatement(anyString())).thenReturn(preparedStatement);
            when(preparedStatement.executeUpdate()).thenReturn(1);

            prontuarioDAO.inserir(prontuario);

            // Verifica se os recursos foram fechados (try-with-resources)
            verify(preparedStatement).close();
        }
    }

    @Test
    @DisplayName("Deve fechar recursos corretamente ao listar por CPF")
    void deveFecharRecursosCorretamenteAoListarPorCpf() throws SQLException {
        String cpf = "12345678900";

        try (MockedStatic<DatabaseConnection> mockedConnection = mockStatic(DatabaseConnection.class)) {
            mockedConnection.when(DatabaseConnection::getConnection).thenReturn(connection);
            when(connection.prepareStatement(anyString())).thenReturn(preparedStatement);
            when(preparedStatement.executeQuery()).thenReturn(resultSet);
            when(resultSet.next()).thenReturn(false);

            prontuarioDAO.listarPorCpfPaciente(cpf);

            // Verifica se os recursos foram fechados (try-with-resources)
            verify(preparedStatement).close();
            verify(resultSet).close();
        }
    }

    @Test
    @DisplayName("Deve fechar recursos corretamente ao obter por ID")
    void deveFecharRecursosCorretamenteAoObterPorId() throws SQLException {
        String idProntuario = "5";

        try (MockedStatic<DatabaseConnection> mockedConnection = mockStatic(DatabaseConnection.class)) {
            mockedConnection.when(DatabaseConnection::getConnection).thenReturn(connection);
            when(connection.prepareStatement(anyString())).thenReturn(preparedStatement);
            when(preparedStatement.executeQuery()).thenReturn(resultSet);
            when(resultSet.next()).thenReturn(false);

            prontuarioDAO.obterPorId(idProntuario);

            // Verifica se os recursos foram fechados (try-with-resources)
            verify(preparedStatement).close();
            verify(resultSet).close();
        }
    }
}
