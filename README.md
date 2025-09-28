# Primeiro Teste com JUnit 5

Este projeto demonstra como implementar e executar testes unitários usando **JUnit 5** com **Gradle** em Java. O projeto contém uma classe simples `Pessoa` e seus respectivos testes unitários.

## 📋 Sobre o Projeto

Este é um projeto educacional que implementa:

- Uma classe `Pessoa` com funcionalidade de cálculo de idade
- Testes unitários usando JUnit 5
- Configuração de build com Gradle
- Estrutura de projeto Java padrão

## 🏗️ Estrutura do Projeto

```bash
junit-gradle-empty/
├── build.gradle                 # Configuração do Gradle
├── settings.gradle              # Configurações do projeto
├── gradlew / gradlew.bat        # Gradle Wrapper
├── src/
│   ├── main/java/
│   │   └── one/digitalinnovation/junit/
│   │       └── Pessoa.java      # Classe principal
│   └── test/java/
│       └── one/digitalinnovation/junit/
│           └── PessoaTest.java  # Testes unitários
└── README.md
```

## 🚀 Tecnologias Utilizadas

- **Java** - Linguagem de programação
- **JUnit 5** - Framework de testes unitários
- **Gradle** - Sistema de build e gerenciamento de dependências
- **Java Time API** - Para manipulação de datas

## 📦 Dependências

O projeto utiliza as seguintes dependências (definidas no `build.gradle`):

```gradle
dependencies {
    testImplementation platform('org.junit:junit-bom:5.10.0')
    testImplementation 'org.junit.jupiter:junit-jupiter'
    testRuntimeOnly 'org.junit.platform:junit-platform-launcher'
}
```

## 🧪 Classe Pessoa

A classe `Pessoa` representa uma pessoa com nome e data de nascimento, fornecendo funcionalidade para calcular a idade:

### Atributos

- `nome` (String) - Nome da pessoa
- `nascimento` (LocalDate) - Data de nascimento

### Métodos

- `getNome()` - Retorna o nome da pessoa
- `getNascimento()` - Retorna a data de nascimento
- `getIdade()` - Calcula e retorna a idade em anos

### Exemplo de Uso

```java
Pessoa pessoa = new Pessoa("Darieldon", LocalDate.of(1994, 11, 9));
int idade = pessoa.getIdade(); // Retorna a idade calculada
```

## 🧪 Testes Unitários

### Classe PessoaTest

A classe de teste `PessoaTest` contém testes para validar o comportamento da classe `Pessoa`:

#### Teste Implementado

```java
@Test
void validarCalculoDeIdade(){
    Pessoa pessoa = new Pessoa("Darieldon", LocalDate.of(1994, 11, 9));
    Assertions.assertEquals(30, pessoa.getIdade());
}
```

**O que este teste faz:**

- Cria uma instância de `Pessoa` com nome "Darieldon" e data de nascimento 9 de novembro de 1994
- Verifica se o método `getIdade()` retorna 30 anos
- Utiliza `Assertions.assertEquals()` para comparar o valor esperado com o valor retornado

## 🏃‍♂️ Como Executar

### Pré-requisitos

- Java 8 ou superior
- Gradle (opcional, pois o projeto inclui Gradle Wrapper)

### Executando os Testes

#### Usando Gradle Wrapper (Recomendado)

```bash
# No Windows
gradlew.bat test

# No Linux/Mac
./gradlew test
```

#### Usando Gradle (se instalado globalmente)

```bash
gradle test
```

### Executando o Projeto

```bash
# Compilar o projeto
gradlew build

# Executar apenas os testes
gradlew test

# Limpar o build
gradlew clean
```

## 📊 Relatórios de Teste

Após executar os testes, os relatórios são gerados em:

- **HTML**: `build/reports/tests/test/index.html`
- **XML**: `build/test-results/test/TEST-one.digitalinnovation.junit.PessoaTest.xml`

## 🔧 Configuração do Gradle

### build.gradle

```gradle
plugins {
    id 'java'
}

group = 'io.github.darieldonmedeiros'
version = '1.0-SNAPSHOT'

repositories {
    mavenCentral()
}

dependencies {
    testImplementation platform('org.junit:junit-bom:5.10.0')
    testImplementation 'org.junit.jupiter:junit-jupiter'
    testRuntimeOnly 'org.junit.platform:junit-platform-launcher'
}

test {
    useJUnitPlatform()
}
```

### settings.gradle

```gradle
rootProject.name = 'junit-gradle-empty'
```

## 📚 Conceitos de JUnit 5 Demonstrados

1. **@Test** - Anotação para marcar métodos como testes
2. **Assertions.assertEquals()** - Verificação de igualdade entre valores esperados e reais
3. **Estrutura de Teste** - Padrão AAA (Arrange, Act, Assert)
4. **Testes Unitários** - Teste de uma unidade específica de código

## 🎯 Objetivos de Aprendizado

Este projeto demonstra:

- Como configurar JUnit 5 em um projeto Gradle
- Como escrever testes unitários básicos
- Como testar métodos que dependem de tempo (cálculo de idade)
- Como executar testes e interpretar resultados
- Estrutura padrão de um projeto Java com testes

## 📝 Próximos Passos

Para expandir este projeto, você pode:

- Adicionar mais casos de teste (testes de borda, casos negativos)
- Implementar testes parametrizados
- Adicionar testes de integração
- Implementar mocks para dependências externas
- Adicionar cobertura de código

## 👨‍💻 Autor

**Darieldon Medeiros.**

- Projeto criado como parte do curso DIO (Digital Innovation One)

---

_Este projeto é um exemplo educacional de como implementar testes unitários com JUnit 5 em Java._
