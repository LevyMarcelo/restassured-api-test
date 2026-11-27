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

[JSONPlaceholder](https://jsonplaceholder.typicode.com/), API REST pública de demonstração que disponibiliza recursos para testes e experimentação.

## 4. Tecnologias utilizadas

- **REST Assured 3.3.0:** biblioteca para automação e validação de APIs REST.
- **Java 8:** linguagem utilizada no desenvolvimento dos testes.
- **TestNG 6.14.3:** framework para organização e execução dos testes.
- **Hamcrest 1.3:** biblioteca para validações e matchers.
- **JSON Schema Validator 3.3.0:** validação estrutural dos contratos JSON.
- **Gradle:** ferramenta de build e gerenciamento de dependências.
- **Log4j2 2.11.1:** gerenciamento de logs.
- **Git:** controle de versão.

## 5. Estratégia de testes

A estratégia contempla a validação do recurso `/todos`, organizando os testes em quatro etapas de validação complementares:

- **Health Check:** verificação da disponibilidade do endpoint.
- **Contract:** validação da estrutura das respostas conforme o JSON Schema.
- **Functional:** validação do comportamento funcional e dos dados retornados.
- **Negative:** validação do tratamento de requisições para recursos inexistentes.

São adotadas as seguintes práticas:

- Separação dos testes por grupos do TestNG.
- Centralização da configuração de URL e caminho base.
- Validação de status codes HTTP.
- Verificação dos atributos e valores retornados no JSON.
- Validação estrutural das respostas por meio de JSON Schema.
- Organização das execuções em suítes específicas.

## 6. Escopo de testes

O escopo automatizado contempla quatro cenários:

| Grupo | Cenário | Validações |
|---|---|---|
| Health Check | Consulta de tarefa existente | Retorno HTTP 200 |
| Contract | Validação do contrato da resposta | Conformidade com JSON Schema |
| Functional | Consulta de tarefa existente | Status HTTP e atributos do JSON |
| Negative | Consulta de tarefa inexistente | Retorno HTTP 404 |

**Total: 4 cenários automatizados.**

### Principais validações

- Verificação dos campos `userId`, `id`, `title` e `completed` na resposta JSON.
- Conformidade da estrutura da resposta com o JSON Schema definido.

## 7. Arquitetura do projeto

A automação utiliza uma estrutura organizada em componentes com responsabilidades específicas:

- **API Tests:** implementação dos cenários automatizados e respectivas assertions.
- **BaseTest:** inicialização das configurações utilizadas pelos testes.
- **Configuration:** centralização do acesso às propriedades da API.
- **ReadProperties:** leitura dos parâmetros definidos no arquivo de configuração.
- **JSON Schema:** definição da estrutura esperada para validação contratual.
- **TestNG Suites:** organização dos testes por grupos de execução.

## 8. Estrutura do projeto

```text
restassured-api-test/
│
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── br/com/restassured/
│   │   │       ├── Configuration.java
│   │   │       └── ReadProperties.java
│   │   │
│   │   └── resources/
│   │       └── log4j2.xml
│   │
│   └── test/
│       ├── java/
│       │   └── br/com/restassured/
│       │       ├── api/
│       │       │   └── TodosTest.java
│       │       └── design/
│       │           └── BaseTest.java
│       │
│       └── resources/
│           ├── config/
│           │   └── configuration.properties
│           ├── schemas/
│           │   └── todos.json
│           └── suites/
│               ├── contract.xml
│               ├── functional.xml
│               ├── health_check.xml
│               ├── negative.xml
│               └── suites_all.xml
│
├── .gitignore
├── build.gradle
├── settings.gradle
└── README.md
```

## 9. Pré-requisitos

A execução dos testes requer:

- JDK 8 ou ambiente Java compatível com a configuração do projeto.
- Gradle instalado e compatível com o build.
- Git.

As dependências do projeto são gerenciadas pelo Gradle.

## 10. Instalação e configuração

**Clonar o repositório:**

```bash
git clone https://github.com/LevyMarcelo/restassured-api-test
```

**Acessar o diretório:**

```bash
cd restassured-api-test
```

**Configuração da API:**

Os parâmetros de conexão estão definidos em:

`src/test/resources/config/configuration.properties`

```properties
base.url = https://jsonplaceholder.typicode.com
base.path = /todos
```

O projeto utiliza essas propriedades para configurar a URL base e o caminho dos endpoints.

## 11. Execução dos testes

O projeto utiliza suítes do TestNG para permitir a execução dos testes por grupo ou de todos os cenários.

**Executar todos os testes:**

```bash
gradle test -Psuite=suites_all
```

**Executar por grupo:**

```bash
# Health Check
gradle test -Psuite=health_check

# Testes de contrato
gradle test -Psuite=contract

# Testes funcionais
gradle test -Psuite=functional

# Testes negativos
gradle test -Psuite=negative
```

Os arquivos XML responsáveis pela seleção dos grupos estão localizados em `src/test/resources/suites/`.

## 12. Relatórios e resultados

O projeto utiliza os recursos de geração de relatórios do Gradle para apresentar os resultados da execução dos testes.

Após a execução, os relatórios ficam disponíveis em:

```text
build/reports/tests/test/
