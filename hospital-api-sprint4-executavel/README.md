# Hospital API - Sprint 4

Este projeto contém a implementação da API RESTful para o sistema de gerenciamento de consultas hospitalares, conforme os requisitos da Sprint 4.

## Estrutura do Projeto

O projeto segue a arquitetura em camadas:

*   `src/main/java/br/com/hospital/beans`: Camada Model (Entidades).
*   `src/main/java/br/com/hospital/dao`: Camada DAO (Acesso a Dados com JDBC).
*   `src/main/java/br/com/hospital/service`: Camada Service (Regras de Negócio e Validações).
*   `src/main/java/br/com/hospital/api`: Camada API (Endpoints RESTful com Spark Java).
*   `src/main/java/br/com/hospital/config`: Configuração do Banco de Dados.

## 1. Configuração do Banco de Dados (Oracle DB)

O projeto está configurado para usar o **H2 em memória** por padrão, o que permite a execução imediata para testes. Para usar o **Oracle DB**, siga os passos abaixo:

### 1.1. Configuração da Conexão

Edite o arquivo `src/main/java/br/com/hospital/config/DBConfig.java` e altere as seguintes linhas:

1.  Mude a variável `USE_ORACLE` para `true`:
    \`\`\`java
    private static final boolean USE_ORACLE = true; // Mude para 'true' para usar Oracle
    \`\`\`

2.  Substitua os placeholders (`<HOST>`, `<PORT>`, `<SID>`, `<USUARIO>`, `<SENHA>`) pelos dados reais do seu banco de dados Oracle:
    \`\`\`java
    private static final String DB_URL_ORACLE = "jdbc:oracle:thin:@<HOST>:<PORT>:<SID>";
    private static final String DB_USER_ORACLE = "<USUARIO>";
    private static final String DB_PASSWORD_ORACLE = "<SENHA>";
    \`\`\`

### 1.2. Configuração do Driver JDBC do Oracle

O driver JDBC do Oracle (`ojdbc8.jar` ou similar) não está disponível no repositório Maven Central. Você deve obtê-lo e instalá-lo no seu repositório Maven local.

1.  **Obtenha o arquivo JAR** do driver Oracle (ex: `ojdbc8.jar`).
2.  **Instale o JAR no seu repositório Maven local** (substitua o caminho e a versão conforme o seu arquivo):
    \`\`\`bash
    mvn install:install-file -Dfile=/caminho/para/ojdbc8.jar -DgroupId=com.oracle -DartifactId=ojdbc8 -Dversion=12.2.0.1 -Dpackaging=jar
    \`\`\`
3.  **Descomente a dependência** no arquivo `pom.xml` (linhas 38 a 42):
    \`\`\`xml
    <dependency>
        <groupId>com.oracle</groupId>
        <artifactId>ojdbc8</artifactId>
        <version>12.2.0.1</version>
    </dependency>
    \`\`\`

## 2. Execução do Projeto

O projeto utiliza o Maven para gerenciamento de dependências e empacotamento.

1.  **Compile e Empacote o Projeto:**
    \`\`\`bash
    mvn clean package
    \`\`\`
    Este comando irá gerar um arquivo JAR executável com todas as dependências (`jar-with-dependencies`) no diretório `target/`.

2.  **Execute a API:**
    \`\`\`bash
    java -jar target/hospital-api-1.0.0-jar-with-dependencies.jar
    \`\`\`

A API será iniciada na porta `4567`.

## 3. Testando a API

Você pode testar a API usando ferramentas como Postman ou cURL.

**Exemplo: Cadastrar um Paciente (POST)**

\`\`\`bash
curl -X POST http://localhost:4567/pacientes \\
-H "Content-Type: application/json" \\
-d '{"id": 3, "nome": "Pedro Álvares", "idade": 28}'
\`\`\`

**Exemplo: Listar Pacientes (GET)**

\`\`\`bash
curl http://localhost:4567/pacientes
\`\`\`

---
*Para mais detalhes sobre os endpoints, consulte a documentação final em PDF.*
