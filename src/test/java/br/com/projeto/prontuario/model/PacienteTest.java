package br.com.projeto.prontuario.model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Testes unitários para a classe Paciente")
class PacienteTest {

    private Paciente paciente;

    @BeforeEach
    void setUp() {
        paciente = new Paciente();
    }

    @Test
    @DisplayName("Deve criar um Paciente com construtor vazio")
    void deveCriarPacienteComConstrutorVazio() {
        assertNotNull(paciente);
        assertNull(paciente.getCpf());
        assertNull(paciente.getNome());
    }

    @Test
    @DisplayName("Deve criar um Paciente com apenas CPF")
    void deveCriarPacienteComCpf() {
        String cpf = "12345678900";
        Paciente pacienteComCpf = new Paciente(cpf);

        assertNotNull(pacienteComCpf);
        assertEquals(cpf, pacienteComCpf.getCpf());
    }

    @Test
    @DisplayName("Deve criar um Paciente com todos os atributos")
    void deveCriarPacienteComTodosAtributos() {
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

        Paciente pacienteCompleto = new Paciente(
                cpf, nome, email, dataNasc, celular,
                endereco, cidade, cep, nrSUS, genero);

        assertNotNull(pacienteCompleto);
        assertEquals(cpf, pacienteCompleto.getCpf());
        assertEquals(nome, pacienteCompleto.getNome());
        assertEquals(email, pacienteCompleto.getEmail());
        assertEquals(dataNasc, pacienteCompleto.getData_nasc());
        assertEquals(celular, pacienteCompleto.getCelular());
        assertEquals(endereco, pacienteCompleto.getEndereco());
        assertEquals(cidade, pacienteCompleto.getCidade());
        assertEquals(cep, pacienteCompleto.getCep());
        assertEquals(nrSUS, pacienteCompleto.getNr_SUS());
        assertEquals(genero, pacienteCompleto.getGenero());
    }

    @Test
    @DisplayName("Deve definir e obter CPF corretamente")
    void deveDefinirEObterCpf() {
        String cpf = "98765432100";
        paciente.setCpf(cpf);
        assertEquals(cpf, paciente.getCpf());
    }

    @Test
    @DisplayName("Deve definir e obter nome corretamente")
    void deveDefinirEObterNome() {
        String nome = "Maria Santos";
        paciente.setNome(nome);
        assertEquals(nome, paciente.getNome());
    }

    @Test
    @DisplayName("Deve definir e obter email corretamente")
    void deveDefinirEObterEmail() {
        String email = "maria@email.com";
        paciente.setEmail(email);
        assertEquals(email, paciente.getEmail());
    }

    @Test
    @DisplayName("Deve definir e obter data de nascimento corretamente")
    void deveDefinirEObterDataNascimento() {
        String dataNasc = "1985-05-20";
        paciente.setData_nasc(dataNasc);
        assertEquals(dataNasc, paciente.getData_nasc());
    }

    @Test
    @DisplayName("Deve definir e obter celular corretamente")
    void deveDefinirEObterCelular() {
        String celular = "11988888888";
        paciente.setCelular(celular);
        assertEquals(celular, paciente.getCelular());
    }

    @Test
    @DisplayName("Deve definir e obter endereço corretamente")
    void deveDefinirEObterEndereco() {
        String endereco = "Avenida Principal, 456";
        paciente.setEndereco(endereco);
        assertEquals(endereco, paciente.getEndereco());
    }

    @Test
    @DisplayName("Deve definir e obter cidade corretamente")
    void deveDefinirEObterCidade() {
        String cidade = "Rio de Janeiro";
        paciente.setCidade(cidade);
        assertEquals(cidade, paciente.getCidade());
    }

    @Test
    @DisplayName("Deve definir e obter CEP corretamente")
    void deveDefinirEObterCep() {
        String cep = "20000000";
        paciente.setCep(cep);
        assertEquals(cep, paciente.getCep());
    }

    @Test
    @DisplayName("Deve definir e obter número SUS corretamente")
    void deveDefinirEObterNrSUS() {
        int nrSUS = 987654321;
        paciente.setNr_SUS(nrSUS);
        assertEquals(nrSUS, paciente.getNr_SUS());
    }

    @Test
    @DisplayName("Deve definir e obter gênero corretamente")
    void deveDefinirEObterGenero() {
        String genero = "Feminino";
        paciente.setGenero(genero);
        assertEquals(genero, paciente.getGenero());
    }

    @Test
    @DisplayName("Deve permitir valores nulos nos atributos")
    void devePermitirValoresNulos() {
        paciente.setCpf(null);
        paciente.setNome(null);
        paciente.setEmail(null);

        assertNull(paciente.getCpf());
        assertNull(paciente.getNome());
        assertNull(paciente.getEmail());
    }

    @Test
    @DisplayName("Deve permitir atualização de todos os atributos")
    void devePermitirAtualizacaoDeAtributos() {
        // Valores iniciais
        paciente.setCpf("11111111111");
        paciente.setNome("Nome Inicial");

        // Atualizações
        paciente.setCpf("22222222222");
        paciente.setNome("Nome Atualizado");

        assertEquals("22222222222", paciente.getCpf());
        assertEquals("Nome Atualizado", paciente.getNome());
    }
}
