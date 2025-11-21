package br.com.projeto.prontuario.model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Testes unitários para a classe ProntuarioMedico")
class ProntuarioMedicoTest {

    private ProntuarioMedico prontuario;

    @BeforeEach
    void setUp() {
        prontuario = new ProntuarioMedico(
                "Anamnese teste",
                "Plano terapêutico teste",
                "Encaminhamento teste",
                "1",
                "1");
    }

    @Test
    @DisplayName("Deve criar um ProntuarioMedico com todos os atributos")
    void deveCriarProntuarioComTodosAtributos() {
        String anamnese = "Paciente relata dor de cabeça";
        String planoTerapeutico = "Prescrição de analgésicos";
        String encaminhamento = "Encaminhamento para neurologista";
        String idFuncionario = "5";
        String idAtendimento = "10";

        ProntuarioMedico novoProntuario = new ProntuarioMedico(
                anamnese, planoTerapeutico, encaminhamento,
                idFuncionario, idAtendimento);

        assertNotNull(novoProntuario);
        assertEquals(anamnese, novoProntuario.getAnamnese());
        assertEquals(planoTerapeutico, novoProntuario.getPlano_terapeutico());
        assertEquals(encaminhamento, novoProntuario.getEncaminhamento());
        assertEquals(idFuncionario, novoProntuario.getId_Funcionario());
        assertEquals(idAtendimento, novoProntuario.getId_Atendimento());
    }

    @Test
    @DisplayName("Deve obter e definir anamnese corretamente")
    void deveObterEDefinirAnamnese() {
        String novaAnamnese = "Nova anamnese atualizada";
        prontuario.setAnamnese(novaAnamnese);
        assertEquals(novaAnamnese, prontuario.getAnamnese());
    }

    @Test
    @DisplayName("Deve obter e definir plano terapêutico corretamente")
    void deveObterEDefinirPlanoTerapeutico() {
        String novoPlano = "Novo plano terapêutico";
        prontuario.setPlano_terapeutico(novoPlano);
        assertEquals(novoPlano, prontuario.getPlano_terapeutico());
    }

    @Test
    @DisplayName("Deve obter e definir encaminhamento corretamente")
    void deveObterEDefinirEncaminhamento() {
        String novoEncaminhamento = "Novo encaminhamento";
        prontuario.setEncaminhamento(novoEncaminhamento);
        assertEquals(novoEncaminhamento, prontuario.getEncaminhamento());
    }

    @Test
    @DisplayName("Deve obter e definir ID do funcionário corretamente")
    void deveObterEDefinirIdFuncionario() {
        String novoIdFuncionario = "15";
        prontuario.setId_Funcionario(novoIdFuncionario);
        assertEquals(novoIdFuncionario, prontuario.getId_Funcionario());
    }

    @Test
    @DisplayName("Deve obter e definir ID do atendimento corretamente")
    void deveObterEDefinirIdAtendimento() {
        String novoIdAtendimento = "20";
        prontuario.setId_Atendimento(novoIdAtendimento);
        assertEquals(novoIdAtendimento, prontuario.getId_Atendimento());
    }

    @Test
    @DisplayName("Deve permitir valores nulos nos atributos")
    void devePermitirValoresNulos() {
        prontuario.setAnamnese(null);
        prontuario.setPlano_terapeutico(null);
        prontuario.setEncaminhamento(null);
        prontuario.setId_Funcionario(null);
        prontuario.setId_Atendimento(null);

        assertNull(prontuario.getAnamnese());
        assertNull(prontuario.getPlano_terapeutico());
        assertNull(prontuario.getEncaminhamento());
        assertNull(prontuario.getId_Funcionario());
        assertNull(prontuario.getId_Atendimento());
    }

    @Test
    @DisplayName("Deve permitir strings vazias nos atributos")
    void devePermitirStringsVazias() {
        prontuario.setAnamnese("");
        prontuario.setPlano_terapeutico("");
        prontuario.setEncaminhamento("");

        assertEquals("", prontuario.getAnamnese());
        assertEquals("", prontuario.getPlano_terapeutico());
        assertEquals("", prontuario.getEncaminhamento());
    }

    @Test
    @DisplayName("Deve permitir atualização de todos os atributos")
    void devePermitirAtualizacaoDeAtributos() {
        String anamneseOriginal = prontuario.getAnamnese();
        String anamneseAtualizada = "Anamnese completamente atualizada";

        prontuario.setAnamnese(anamneseAtualizada);

        assertNotEquals(anamneseOriginal, prontuario.getAnamnese());
        assertEquals(anamneseAtualizada, prontuario.getAnamnese());
    }

    @Test
    @DisplayName("Deve manter valores após múltiplas atualizações")
    void deveManterValoresAposMultiplasAtualizacoes() {
        prontuario.setAnamnese("Primeira atualização");
        assertEquals("Primeira atualização", prontuario.getAnamnese());

        prontuario.setAnamnese("Segunda atualização");
        assertEquals("Segunda atualização", prontuario.getAnamnese());

        prontuario.setAnamnese("Terceira atualização");
        assertEquals("Terceira atualização", prontuario.getAnamnese());
    }
}
