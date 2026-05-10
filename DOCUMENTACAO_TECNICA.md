# Documentação Técnica - Sistema Bancário

## 📋 Visão Geral

O Sistema Bancário é uma aplicação console desenvolvida em Java que simula operações bancárias básicas com persistência de dados em formato JSON.

## 🏗️ Arquitetura do Sistema

### Paradigma de Programação
- **Programação Orientada a Objetos (POO)**
- **Estrutura procedural para o fluxo principal**

### Componentes Principais

#### 1. Classe `ContaBancaria`
**Responsabilidade**: Representar uma conta bancária individual

**Atributos Privados**:
```java
String titular;    // Nome do titular da conta
String senha;      // Senha de acesso (texto simples)
double saldo;      // Saldo disponível na conta
```

**Métodos Públicos**:
- `ContaBancaria()`: Construtor padrão (necessário para desserialização JSON)
- `validarSenha(String senhaInformada)`: Validação de credenciais
- `depositar(double valor)`: Adição de valores ao saldo
- `sacar(double valor)`: Remoção de valores do saldo
- `mostrarInfo()`: Exibição de informações da conta

#### 2. Classe `Banco`
**Responsabilidade**: Gerenciar o sistema e operações globais

**Atributos Estáticos**:
```java
static Scanner sc = new Scanner(System.in);           // Entrada de dados
static ArrayList<ContaBancaria> contas = new ArrayList<>(); // Repositório de contas
```

**Métodos Estáticos**:
- `salvarContasJSON()`: Persistência dos dados
- `carregarContasJSON()`: Recuperação dos dados
- `login()`: Autenticação de usuários
- `criarConta()`: Criação de novas contas
- `main(String[] args)`: Ponto de entrada da aplicação

## 💾 Persistência de Dados

### Formato JSON
- **Arquivo**: `contas.json`
- **Biblioteca**: Google Gson 2.10.1
- **Encoding**: UTF-8 (padrão)

### Estrutura do Arquivo JSON
```json
[
  {
    "titular": "string",
    "senha": "string", 
    "saldo": "double"
  }
]
```

### Operações de I/O

#### Salvamento
```java
Gson gson = new GsonBuilder().setPrettyPrinting().create();
FileWriter writer = new FileWriter("contas.json");
gson.toJson(contas, writer);
```

#### Carregamento
```java
Gson gson = new GsonBuilder().create();
FileReader reader = new FileReader("contas.json");
Type tipoLista = new TypeToken<ArrayList<ContaBancaria>>() {}.getType();
contas = gson.fromJson(reader, tipoLista);
```

## 🔄 Fluxo de Execução

### 1. Inicialização
```
main() → carregarContasJSON() → Exibir Menu Principal
```

### 2. Loop Principal
```
while (opc != 9) {
    Exibir Menu Principal
    Ler opção do usuário
    Executar ação correspondente
}
```

### 3. Fluxo de Criação de Conta
```
criarConta() → Coletar dados → Validar → Adicionar ao ArrayList
```

### 4. Fluxo de Login
```
login() → Validar credenciais → Retornar ContaBancaria ou null
```

### 5. Loop da Conta
```
while (acao != 9) {
    Exibir Menu da Conta
    Ler opção
    Executar operação bancária
}
```

### 6. Finalização
```
salvarContasJSON() → Fechar Scanner → Encerrar programa
```

## 🛡️ Mecanismos de Segurança

### Validações Implementadas

#### Validação de Entrada
- **Nomes**: Não podem ser vazios
- **Senhas**: Não podem ser vazias
- **Valores numéricos**: Devem ser positivos
- **Saldo inicial**: Não pode ser negativo

#### Validações de Negócio
- **Saldo insuficiente**: Impede saques maiores que o saldo
- **Valores positivos**: Impede depósitos/saques de valores ≤ 0
- **Autenticação**: Verifica combinação nome/senha

#### Tratamento de Exceções
```java
try {
    // Operações de I/O
} catch (IOException e) {
    System.out.println("Erro de I/O: " + e.getMessage());
} catch (JsonSyntaxException e) {
    System.out.println("JSON corrompido");
} catch (Exception e) {
    System.out.println("Erro inesperado");
}
```

## 📊 Estrutura de Dados

### ArrayList<ContaBancaria>
- **Tipo**: Lista dinâmica
- **Armazenamento**: Objetos ContaBancaria
- **Acesso**: Sequencial (O(n) para busca)
- **Complexidade**:
  - Inserção: O(1) amortizado
  - Busca: O(n)
  - Remoção: O(n)

### Scanner
- **Fluxo**: System.in
- **Uso**: Leitura de entrada do usuário
- **Tratamento**: Buffer limpo após leituras numéricas

## 🔧 Detalhes de Implementação

### Manipulação do Buffer do Scanner
```java
sc.nextLine(); // Limpar buffer após leitura de números
```

### Formatação de Saída
```java
System.out.println("Saldo: R$" + String.format("%.2f", saldo));
```

### Comparações de String
```java
if (c.titular.equals(nome) && c.validarSenha(senha))
```

## 🚀 Performance e Otimização

### Características Atuais
- **Memória**: O(n) onde n = número de contas
- **Tempo de inicialização**: O(m) onde m = tamanho do arquivo JSON
- **Busca linear**: O(n) para encontrar conta específica

### Limitações
- Busca linear ineficiente para muitos usuários
- Senhas armazenadas em texto simples
- Sem índices ou estruturas otimizadas
- Carregamento completo do arquivo na memória

## 🔍 Padrões de Projeto Utilizados

### 1. Factory Method (Implícito)
- Construtor `ContaBancaria()` para criação via Gson

### 2. Template Method (Parcial)
- Fluxo padrão de tratamento de exceções

### 3. Singleton (Implícito)
- Scanner e ArrayList são estáticos e únicos

## 📝 Convenções de Código

### Nomenclatura
- **Classes**: PascalCase (ContaBancaria, Banco)
- **Métodos**: camelCase (depositar, sacar, mostrarInfo)
- **Variáveis**: camelCase (titular, senha, saldo)
- **Constantes**: UPPER_CASE (não utilizado no projeto)

### Organização
- Imports no início do arquivo
- Classes separadas por comentários decorativos
- Métodos agrupados por funcionalidade
- Comentários explicativos em português

## 🧪 Testes e Validação

### Cenários de Teste Sugeridos

#### 1. Criação de Conta
- Nome válido, senha válida, saldo positivo ✅
- Nome vazio ❌
- Senha vazia ❌
- Saldo negativo ❌

#### 2. Login
- Credenciais corretas ✅
- Nome incorreto ❌
- Senha incorreta ❌
- Conta inexistente ❌

#### 3. Operações Financeiras
- Depósito positivo ✅
- Depósito zero/negativo ❌
- Saque com saldo suficiente ✅
- Saque maior que saldo ❌
- Saque zero/negativo ❌

#### 4. Persistência
- Salvamento normal ✅
- Carregamento de arquivo válido ✅
- Arquivo inexistente ❌ (tratado)
- JSON corrompido ❌ (tratado)

## 🔄 Ciclo de Vida dos Dados

### Criação
```
Input do usuário → Validação → Objeto ContaBancaria → ArrayList
```

### Persistência
```
ArrayList → Serialização JSON → Arquivo contas.json
```

### Recuperação
```
Arquivo contas.json → Desserialização JSON → ArrayList
```

### Atualização
```
Objeto modificado → ArrayList → Salvo automaticamente ao sair
```

## 📋 Dependências Externas

### Bibliotecas Necessárias
- **Java SE**: JDK 8+
- **Google Gson**: 2.10.1
  - Serialização/desserialização JSON
  - Pretty printing
  - Type token para genéricos

### Configuração de Build
```xml
<!-- Maven -->
<dependency>
    <groupId>com.google.code.gson</groupId>
    <artifactId>gson</artifactId>
    <version>2.10.1</version>
</dependency>
```

## 🚨 Considerações de Produção

### Limitações Atuais
- Armazenamento local (sem servidor)
- Segurança básica (senhas em texto)
- Interface limitada (console)
- Escalabilidade limitada

### Melhorias Recomendadas
1. **Segurança**: Criptografia de senhas
2. **Performance**: Índices para busca
3. **Interface**: GUI ou Web
4. **Persistência**: Banco de dados relacional
5. **Concorrência**: Thread safety
6. **Logging**: Sistema de logs robusto
7. **Validação**: Input mais rigoroso
8. **Testes**: Unit tests automatizados
