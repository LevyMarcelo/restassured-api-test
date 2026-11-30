# Automação de Testes de API com REST Assured e Java

## 1. Visão geral do projeto

Projeto de automação de testes de API com REST Assured e Java, aplicando práticas de organização e reutilização de configurações, além da validação de respostas HTTP, contratos e comportamentos funcionais.

## 2. Objetivos

Desenvolver uma solução de automação de testes de API, priorizando:

- Validação de endpoints REST.
- Verificação de status codes e conteúdo das respostas.
- Validação de contratos utilizando JSON Schema.
- Cobertura de cenários positivos e negativos.
- Organização e reutilização de componentes.
- Execução dos testes por meio de suítes do TestNG.

## 3. API sob teste

[Swagger Petstore](https://petstore.swagger.io), aplicação de demonstração de uma loja de animais de estimação.

## 4. Tecnologias utilizadas

- **REST Assured 7.0.0:** biblioteca para automação e validação de APIs REST.
- **Java 25:** linguagem utilizada no desenvolvimento dos testes.
- **TestNG 7.12.0:** framework para organização e execução dos testes.
- **Hamcrest 3.0:** biblioteca para validações e matchers.
- **JSON Schema Validator 7.0.0:** validação estrutural dos contratos JSON.
- **Gradle 9.9.3:** ferramenta de build e gerenciamento de dependências.
- **dotenv-java 3.2.0:** gerenciamento das configurações por variáveis de ambiente e arquivo `.env`.
- **Git:** controle de versão.
- **GitHub Actions:** ferramenta de CI/CD.

## 5. Estratégia de testes

A estratégia contempla a validação do recurso `GET /pet/{petId}`, considerando diferentes perspectivas de qualidade:

- **Health Check:** verificação da disponibilidade da API.
- **Contract:** validação estrutural das respostas por meio de JSON Schema.
- **Positive:** validação dos comportamentos esperados.
- **Negative:** validação do tratamento de requisições para recursos inexistentes.

A implementação adota as seguintes práticas:

- Organização dos testes por grupos e suítes do TestNG.
- Centralização das configurações de conexão.
- Reutilização de dados de teste por meio de um componente de suporte.
- Validação de status codes, conteúdo das respostas e contratos JSON.

## 6. Escopo de testes

O escopo atualmente implementado contempla os seguintes cenários de consulta de pets:

| ID | Cenário | Tipo |
|---|---|---|
| CT-001 | Verificação de disponibilidade da API | Health Check |
| CT-002 | Validação do contrato de resposta ao consultar pet pelo ID | Contrato |
| CT-003 | Consultar pet pelo ID com sucesso | Positivo |
| CT-004 | Falha ao consultar pet pelo ID | Negativo |

### Principais validações

- Verificação do ID do pet retornado.
- Validação do status do pet.
- Verificação do preenchimento dos campos `name` e `photoUrls`.
- Conformidade da estrutura da resposta com o JSON Schema definido.
- Validação do tratamento de recursos inexistentes.

## 7. Arquitetura do projeto

A automação utiliza uma estrutura organizada em componentes com responsabilidades específicas:

- **PetTest:** implementação dos cenários automatizados de consulta de pets e respectivas assertions.
- **ApiAvailabilityTest:** verificação da disponibilidade da API.
- **BaseTest:** inicialização das configurações utilizadas pelos testes.
- **Configuration:** centralização do acesso às configurações da API.
- **PetDataProvider:** obtenção dinâmica de dados de teste por meio da API.
- **JSON Schema:** definição da estrutura esperada para validação contratual.
- **TestNG Suites:** organização dos testes por grupos de execução.

### Estrutura do projeto

```text
restassured-api-test/
│
├── .github/
│   └── workflows/
│       └── api-tests.yml
│
├── gradle/
│   └── wrapper/
│       ├── gradle-wrapper.jar
│       └── gradle-wrapper.properties
│
├── src/
│   └── test/
│       ├── java/
│       │   └── br/com/restassured/
│       │       ├── base/
│       │       │   └── BaseTest.java
│       │       ├── config/
│       │       │   └── Configuration.java
│       │       ├── support/
│       │       │   └── PetDataProvider.java
│       │       └── tests/
│       │           ├── healthcheck/
│       │           │   └── ApiAvailabilityTest.java
│       │           └── pet/
│       │               └── PetTest.java
│       │
│       └── resources/
│           ├── schemas/
│           │   └── pet.json
│           └── suites/
│               ├── contract.xml
│               ├── health_check.xml
│               ├── negative.xml
│               ├── positive.xml
│               └── suites_all.xml
│
├── .env.example
├── .gitignore
├── build.gradle
├── gradlew
├── gradlew.bat
├── settings.gradle
└── README.md
```

## 8. Pré-requisitos

A execução dos testes requer:

- JDK 25.
- Git.

O Gradle Wrapper é utilizado para executar o projeto com a versão do Gradle definida na configuração, sem necessidade de instalação independente do Gradle.

As dependências do projeto são gerenciadas pelo Gradle.

## 9. Instalação e configuração

**Clonar o repositório:**

```bash
git clone https://github.com/LevyMarcelo/restassured-api-test
```

**Acessar o diretório:**

```bash
cd restassured-api-test
```

**Configuração da API:**

O projeto utiliza variáveis de ambiente para configurar a URL base e o caminho dos endpoints.

Crie um arquivo `.env` na raiz do projeto, utilizando o `.env.example` como referência.

```properties
BASE_URL=https://petstore.swagger.io
BASE_PATH=/v2
```

O arquivo `.env` contém as configurações locais e não deve ser versionado no Git.

O projeto também permite configurar os parâmetros diretamente por variáveis de ambiente.

Na execução pelo GitHub Actions, as configurações são fornecidas por meio das variáveis de repositório `BASE_URL` e `BASE_PATH`, sem necessidade de disponibilizar o arquivo `.env` na pipeline.

## 10. Execução dos testes

O projeto utiliza suítes do TestNG para permitir a execução dos testes por grupo ou de todos os cenários.

**Executar todos os testes:**

Linux/macOS:

```bash
./gradlew clean test -Psuite=suites_all
```

Windows:

```bat
gradlew.bat clean test -Psuite=suites_all
```

**Executar por grupo:**

Linux/macOS:

```bash
# Health Check
./gradlew test -Psuite=health_check

# Testes de contrato
./gradlew test -Psuite=contract

# Testes positivos
./gradlew test -Psuite=positive

# Testes negativos
./gradlew test -Psuite=negative
```

Windows:

```bat
gradlew.bat test -Psuite=health_check
gradlew.bat test -Psuite=contract
gradlew.bat test -Psuite=positive
gradlew.bat test -Psuite=negative
```

Os arquivos XML responsáveis pela seleção dos grupos estão localizados em `src/test/resources/suites/`.

## 11. Integração contínua (CI/CD)

O projeto utiliza GitHub Actions para automatizar a execução dos testes de API em um fluxo de integração contínua.

A pipeline é acionada automaticamente em eventos de `push` e `pull_request`, executando as seguintes etapas:

- Checkout do repositório.
- Configuração do ambiente Java 25.
- Verificação das versões do Java e Gradle.
- Execução da suíte completa de testes por meio do Gradle Wrapper.
- Publicação dos relatórios de execução como artefatos da pipeline.

Os relatórios ficam disponíveis para consulta e download na seção de artefatos da execução correspondente no GitHub Actions.

A publicação dos relatórios é configurada para ocorrer independentemente do resultado dos testes, permitindo a análise das evidências também em execuções com falhas.

## 12. Relatórios e resultados

O projeto utiliza os recursos de geração de relatórios do Gradle para apresentar os resultados da execução dos testes.

Após a execução, os relatórios ficam disponíveis em:

```text
build/reports/tests/test/
```

Os resultados em formato XML ficam disponíveis em:

```text
build/test-results/test/
```

Na execução pelo GitHub Actions, os relatórios são disponibilizados como artefatos da pipeline, permitindo consultar os resultados mesmo após a finalização da execução.

