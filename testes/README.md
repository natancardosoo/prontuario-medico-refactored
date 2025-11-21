# 📋 Testes Unitários - Prontuário Médico

Este diretório contém a documentação dos testes unitários implementados para o projeto Prontuário Médico.

## 📁 Estrutura dos Testes

Os testes unitários estão localizados em `src/test/java/br/com/projeto/prontuario/` seguindo a mesma estrutura de pacotes do código fonte.

```
src/test/java/br/com/projeto/prontuario/
├── model/
│   ├── PacienteTest.java
│   ├── ProntuarioMedicoTest.java
│   └── TabelaEntidadeTest.java
├── dao/
│   ├── PacienteDAOTest.java
│   ├── ProntuarioDAOTest.java
│   ├── AtendimentoDAOTest.java
│   └── FuncionarioDAOTest.java
└── config/
    └── DatabaseConnectionTest.java
```

## 🧪 Testes Implementados

### Model (Entidades)

#### PacienteTest

- ✅ Criação de Paciente com construtor vazio
- ✅ Criação de Paciente com apenas CPF
- ✅ Criação de Paciente com todos os atributos
- ✅ Testes de getters e setters para todos os atributos
- ✅ Validação de valores nulos
- ✅ Validação de atualização de atributos

**Total de testes: 14**

#### ProntuarioMedicoTest

- ✅ Criação de ProntuarioMedico com todos os atributos
- ✅ Testes de getters e setters para todos os atributos
- ✅ Validação de valores nulos
- ✅ Validação de strings vazias
- ✅ Validação de atualização de atributos
- ✅ Validação de múltiplas atualizações

**Total de testes: 9**

#### TabelaEntidadeTest

- ✅ Criação de TabelaEntidade com todos os atributos
- ✅ Testes de getters e setters para todos os atributos
- ✅ Validação de valores nulos
- ✅ Validação de strings vazias
- ✅ Validação de atualização de atributos
- ✅ Validação de diferentes formatos de data

**Total de testes: 9**

### DAO (Data Access Object)

#### PacienteDAOTest

- ✅ Buscar paciente por CPF com sucesso
- ✅ Retornar null quando paciente não encontrado
- ✅ Lançar SQLException quando houver erro na conexão
- ✅ Verificar se CPF existe (retornando true)
- ✅ Verificar se CPF existe (retornando false)
- ✅ Fechar recursos corretamente

**Total de testes: 6**

#### ProntuarioDAOTest

- ✅ Inserir prontuário com sucesso
- ✅ Lançar SQLException ao inserir com erro
- ✅ Listar prontuários por CPF do paciente
- ✅ Retornar lista vazia quando não há prontuários
- ✅ Formatar data corretamente
- ✅ Obter prontuário por ID com sucesso
- ✅ Retornar lista vazia quando prontuário não encontrado
- ✅ Lidar com valores nulos no resultado

**Total de testes: 8**

#### AtendimentoDAOTest

- ✅ Buscar ID de atendimento por CPF do paciente
- ✅ Retornar null quando não há atendimento
- ✅ Retornar o último ID quando há múltiplos atendimentos
- ✅ Lançar SQLException quando houver erro na conexão
- ✅ Fechar recursos corretamente
- ✅ Lidar com ID zero

**Total de testes: 6**

#### FuncionarioDAOTest

- ✅ Buscar ID de funcionário por CPF com sucesso
- ✅ Retornar null quando funcionário não encontrado
- ✅ Verificar se funcionário existe (retornando true)
- ✅ Verificar se funcionário existe (retornando false)
- ✅ Lançar SQLException quando houver erro na conexão
- ✅ Fechar recursos corretamente
- ✅ Lidar com ID zero
- ✅ Usar existeFuncionario corretamente

**Total de testes: 8**

### Config

#### DatabaseConnectionTest

- ✅ Criar uma conexão com o banco de dados
- ✅ Retornar uma nova conexão a cada chamada
- ✅ Fechar conexão corretamente
- ✅ Ter URL de conexão no formato correto
- ✅ Ter metadata do banco de dados
- ✅ Permitir múltiplas conexões simultâneas
- ✅ Lançar SQLException com credenciais inválidas

**Total de testes: 7**

## 📊 Estatísticas

- **Total de classes testadas: 8**
- **Total de testes implementados: 67**
- **Cobertura:**
  - Model: 100% (3/3 classes)
  - DAO: 100% (4/4 classes)
  - Config: 100% (1/1 classe)

## 🛠️ Tecnologias Utilizadas

- **JUnit 5** (versão 5.10.1) - Framework de testes
- **Mockito** (versão 5.7.0) - Framework para mocks e stubs
- **Maven Surefire Plugin** (versão 3.2.2) - Execução de testes

## 🚀 Como Executar os Testes

### Executar todos os testes

```bash
mvn test
```

### Executar testes de uma classe específica

```bash
mvn test -Dtest=PacienteTest
```

### Executar testes de um pacote específico

```bash
mvn test -Dtest=br.com.projeto.prontuario.model.*
```

### Executar testes com relatório de cobertura (requer plugin adicional)

```bash
mvn clean test
```

## 📝 Notas Importantes

### Testes de DAO

Os testes das classes DAO utilizam **Mockito** para simular conexões com o banco de dados, evitando a necessidade de um banco de dados real durante a execução dos testes. Isso torna os testes:

- ✅ Mais rápidos
- ✅ Independentes de configuração externa
- ✅ Reproduzíveis
- ✅ Isolados

### Testes de DatabaseConnection

Os testes de `DatabaseConnection` podem requerer que o banco de dados esteja configurado e acessível. Em ambientes de CI/CD, considere:

- Usar um banco de dados de teste
- Configurar variáveis de ambiente para credenciais
- Usar containers Docker para isolar o ambiente de teste

## 📚 Referências

- [JUnit 5 Documentation](https://junit.org/junit5/docs/current/user-guide/)
- [Mockito Documentation](https://javadoc.io/doc/org.mockito/mockito-core/latest/org/mockito/Mockito.html)
- [Maven Surefire Plugin](https://maven.apache.org/surefire/maven-surefire-plugin/)

---

**Última atualização:** Novembro 2025  
**Autor:** Sistema de Testes Automatizados
