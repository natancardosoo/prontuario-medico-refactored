# 🔧 Como Instalar o Maven no Windows

## Opção 1: Instalação Manual

### Passo 1: Baixar o Maven

1. Acesse: https://maven.apache.org/download.cgi
2. Baixe o arquivo `apache-maven-X.X.X-bin.zip` (versão mais recente)

### Passo 2: Extrair o Maven

1. Extraia o arquivo ZIP para `C:\Program Files\Apache\maven` (ou outro local de sua preferência)

### Passo 3: Configurar Variáveis de Ambiente

1. **Abra as Variáveis de Ambiente:**

   - Pressione `Win + R`
   - Digite `sysdm.cpl` e pressione Enter
   - Vá na aba "Avançado"
   - Clique em "Variáveis de Ambiente"

2. **Adicionar MAVEN_HOME:**

   - Em "Variáveis do sistema", clique em "Novo"
   - Nome da variável: `MAVEN_HOME`
   - Valor da variável: `C:\Program Files\Apache\maven` (caminho onde você extraiu)

3. **Adicionar ao PATH:**

   - Selecione a variável `Path` em "Variáveis do sistema"
   - Clique em "Editar"
   - Clique em "Novo"
   - Adicione: `%MAVEN_HOME%\bin`
   - Clique em "OK" em todas as janelas

4. **Reinicie o terminal** (ou reinicie o computador)

### Passo 4: Verificar Instalação

```bash
mvn --version
```

## Opção 2: Usar Chocolatey (Gerenciador de Pacotes)

Se você tem o Chocolatey instalado:

```powershell
choco install maven
```

## Opção 3: Usar IDE com Maven Integrado

### IntelliJ IDEA

- O Maven já vem integrado
- Basta clicar com botão direito no projeto → Maven → Reload Project
- Depois: Run → Run 'All Tests'

### Eclipse

- Instale o plugin M2E (Maven Integration for Eclipse)
- Clique com botão direito no projeto → Run As → Maven test

### VS Code / Cursor

- Instale a extensão "Extension Pack for Java"
- O Maven será gerenciado automaticamente

## ✅ Verificar se Funcionou

Após instalar, execute no terminal:

```bash
mvn --version
```

Você deve ver algo como:

```
Apache Maven 3.9.x
Maven home: C:\Program Files\Apache\maven
Java version: 22.x.x
```
