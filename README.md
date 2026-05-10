# Sistema Bancário em Java

Um sistema bancário simples desenvolvido em Java que permite criar contas, realizar operações bancárias e persistir dados em formato JSON.

## 📋 Descrição

Este projeto implementa um sistema bancário básico com as seguintes funcionalidades:
- Criação de contas bancárias
- Login em contas existentes
- Operações de depósito e saque
- Consulta de saldo
- Persistência de dados em arquivo JSON

## 🏗️ Estrutura do Projeto

```
Banco-de-Dados-main/
├── Banco.java                 # Código fonte principal
├── Banco-de-Dados/           # Diretório adicional
│   └── Banco.java           # Cópia do código fonte
├── contas.json              # Arquivo de dados gerado automaticamente
└── README.md               # Este arquivo de documentação
```

## 🚀 Como Usar

### Pré-requisitos

- Java JDK 8 ou superior
- Biblioteca Gson 2.10.1

### Instalação da Dependência

#### Usando Eclipse/VSCode:

1. Baixe o arquivo JAR do Gson: [gson-2.10.1.jar](https://repo1.maven.org/maven2/com/google/code/gson/gson/2.10.1/gson-2.10.1.jar)
2. No Eclipse: `Project → Properties → Java Build Path → Add External JARs`
3. Selecione o arquivo `gson-2.10.1.jar` baixado

#### Usando Maven:

```xml
<dependency>
    <groupId>com.google.code.gson</groupId>
    <artifactId>gson</artifactId>
    <version>2.10.1</version>
</dependency>
```

### Executando o Programa

1. Compile o código:
```bash
javac -cp ".;gson-2.10.1.jar" Banco.java
```

2. Execute o programa:
```bash
java -cp ".;gson-2.10.1.jar" Banco
```

## 📱 Funcionalidades

### Menu Principal
- **1 - Criar conta**: Cria uma nova conta bancária
- **2 - Acessar conta**: Faz login em uma conta existente
- **9 - Sair**: Encerra o programa e salva os dados

### Menu da Conta
- **1 - Depositar**: Adiciona dinheiro à conta
- **2 - Sacar**: Retira dinheiro da conta
- **3 - Mostrar saldo**: Exibe informações da conta
- **9 - Sair da conta**: Retorna ao menu principal

## 🔧 Características Técnicas

### Classes

#### `ContaBancaria`
Representa uma conta bancária com:
- **Atributos**:
  - `titular`: Nome do titular da conta
  - `senha`: Senha de acesso
  - `saldo`: Saldo disponível
- **Métodos**:
  - `validarSenha()`: Valida a senha informada
  - `depositar()`: Realiza depósitos
  - `sacar()`: Realiza saques
  - `mostrarInfo()`: Exibe informações da conta

#### `Banco`
Classe principal que gerencia o sistema:
- **Atributos estáticos**:
  - `sc`: Scanner para entrada de dados
  - `contas`: ArrayList com todas as contas
- **Métodos estáticos**:
  - `salvarContasJSON()`: Persiste dados em arquivo
  - `carregarContasJSON()`: Carrega dados do arquivo
  - `login()`: Autentica usuário
  - `criarConta()`: Cria nova conta
  - `main()`: Método principal

### Persistência de Dados

O sistema utiliza **JSON** para persistência:
- **Arquivo**: `contas.json`
- **Biblioteca**: Gson 2.10.1
- **Formato**: JSON com pretty printing
- **Recuperação**: Automática ao iniciar o programa
- **Backup**: Salvo automaticamente ao sair

### Validações e Segurança

- Validação de senhas
- Verificação de valores positivos em transações
- Controle de saldo insuficiente
- Tratamento de exceções de I/O
- Validação de entrada de dados

## 📊 Exemplo de Uso

### Criando uma Conta
```
==== MENU PRINCIPAL ====
1 - Criar conta
2 - Acessar conta
9 - Sair
Escolha: 1
Nome do titular: João Silva
Crie uma senha: 123456
Saldo inicial: R$1000.00
Conta criada com sucesso!
```

### Acessando e Operando
```
==== MENU PRINCIPAL ====
1 - Criar conta
2 - Acessar conta
9 - Sair
Escolha: 2
Nome: João Silva
Senha: 123456

--- Conta de João Silva ---
1 - Depositar
2 - Sacar
3 - Mostrar saldo
9 - Sair da conta
Opção: 1
Valor: R$500.00
Depósito realizado! Saldo atual: 1500.0
```

## 🔍 Estrutura do JSON

```json
[
  {
    "titular": "João Silva",
    "senha": "123456",
    "saldo": 1500.0
  },
  {
    "titular": "Maria Santos",
    "senha": "senha123",
    "saldo": 500.0
  }
]
```

## 🛠️ Possíveis Melhorias

- [ ] Implementar criptografia de senhas
- [ ] Adicionar número da conta
- [ ] Implementar transferências entre contas
- [ ] Adicionar histórico de transações
- [ ] Interface gráfica (Swing/JavaFX)
- [ ] Conexão com banco de dados relacional
- [ ] Validação de formato de e-mail
- [ ] Limite de saque diário
- [ ] Tipos de conta (corrente, poupança)

## 📝 Notas

- O arquivo `contas.json` é criado automaticamente na primeira execução
- Os dados são salvos automaticamente ao sair do programa
- Em caso de erro no arquivo JSON, o sistema inicia com uma lista vazia
- O sistema é case-sensitive para nomes e senhas

## 👨‍💻 Autor

Desenvolvido como projeto educacional para demonstrar conceitos de:
- Programação orientada a objetos em Java
- Manipulação de arquivos JSON
- Tratamento de exceções
- Interface de linha de comando
- Persistência de dados
