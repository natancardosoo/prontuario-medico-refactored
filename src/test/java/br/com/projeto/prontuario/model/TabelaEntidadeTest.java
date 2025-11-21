package br.com.projeto.prontuario.model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Testes unitários para a classe TabelaEntidade")
class TabelaEntidadeTest {

    private TabelaEntidade tabelaEntidade;

    @BeforeEach
    void setUp() {
        tabelaEntidade = new TabelaEntidade("1", "Dr. João Silva", "15/01/2024");
    }

    @Test
    @DisplayName("Deve criar uma TabelaEntidade com todos os atributos")
    void deveCriarTabelaEntidadeComTodosAtributos() {
        String id = "5";
        String nomeMedico = "Dr. Maria Santos";
        String data = "20/05/2024";

        TabelaEntidade novaEntidade = new TabelaEntidade(id, nomeMedico, data);

        assertNotNull(novaEntidade);
        assertEquals(id, novaEntidade.getId());
        assertEquals(nomeMedico, novaEntidade.getNomeMedico());
        assertEquals(data, novaEntidade.getData());
    }

    @Test
    @DisplayName("Deve obter e definir ID corretamente")
    void deveObterEDefinirId() {
        String novoId = "10";
        tabelaEntidade.setId(novoId);
        assertEquals(novoId, tabelaEntidade.getId());
    }

    @Test
    @DisplayName("Deve obter e definir nome do médico corretamente")
    void deveObterEDefinirNomeMedico() {
        String novoNome = "Dr. Pedro Oliveira";
        tabelaEntidade.setNomeMedico(novoNome);
        assertEquals(novoNome, tabelaEntidade.getNomeMedico());
    }

    @Test
    @DisplayName("Deve obter e definir data corretamente")
    void deveObterEDefinirData() {
        String novaData = "25/12/2024";
        tabelaEntidade.setData(novaData);
        assertEquals(novaData, tabelaEntidade.getData());
    }

    @Test
    @DisplayName("Deve permitir valores nulos nos atributos")
    void devePermitirValoresNulos() {
        tabelaEntidade.setId(null);
        tabelaEntidade.setNomeMedico(null);
        tabelaEntidade.setData(null);

        assertNull(tabelaEntidade.getId());
        assertNull(tabelaEntidade.getNomeMedico());
        assertNull(tabelaEntidade.getData());
    }

    @Test
    @DisplayName("Deve permitir strings vazias nos atributos")
    void devePermitirStringsVazias() {
        tabelaEntidade.setId("");
        tabelaEntidade.setNomeMedico("");
        tabelaEntidade.setData("");

        assertEquals("", tabelaEntidade.getId());
        assertEquals("", tabelaEntidade.getNomeMedico());
        assertEquals("", tabelaEntidade.getData());
    }

    @Test
    @DisplayName("Deve permitir atualização de todos os atributos")
    void devePermitirAtualizacaoDeAtributos() {
        String idOriginal = tabelaEntidade.getId();
        String nomeOriginal = tabelaEntidade.getNomeMedico();
        String dataOriginal = tabelaEntidade.getData();

        tabelaEntidade.setId("99");
        tabelaEntidade.setNomeMedico("Dr. Novo Médico");
        tabelaEntidade.setData("01/01/2025");

        assertNotEquals(idOriginal, tabelaEntidade.getId());
        assertNotEquals(nomeOriginal, tabelaEntidade.getNomeMedico());
        assertNotEquals(dataOriginal, tabelaEntidade.getData());
    }

    @Test
    @DisplayName("Deve manter valores após múltiplas atualizações")
    void deveManterValoresAposMultiplasAtualizacoes() {
        tabelaEntidade.setNomeMedico("Primeiro Nome");
        assertEquals("Primeiro Nome", tabelaEntidade.getNomeMedico());

        tabelaEntidade.setNomeMedico("Segundo Nome");
        assertEquals("Segundo Nome", tabelaEntidade.getNomeMedico());

        tabelaEntidade.setNomeMedico("Terceiro Nome");
        assertEquals("Terceiro Nome", tabelaEntidade.getNomeMedico());
    }

    @Test
    @DisplayName("Deve criar entidade com diferentes formatos de data")
    void deveCriarEntidadeComDiferentesFormatosDeData() {
        TabelaEntidade entidade1 = new TabelaEntidade("1", "Dr. Teste", "01/01/2024");
        TabelaEntidade entidade2 = new TabelaEntidade("2", "Dr. Teste", "31/12/2024");
        TabelaEntidade entidade3 = new TabelaEntidade("3", "Dr. Teste", "15/06/2024");

        assertEquals("01/01/2024", entidade1.getData());
        assertEquals("31/12/2024", entidade2.getData());
        assertEquals("15/06/2024", entidade3.getData());
    }
}
