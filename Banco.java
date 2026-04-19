//Se estiver usando Eclipse ou VSCode

//Baixe o .jar aqui:
//https://repo1.maven.org/maven2/com/google/code/gson/gson/2.10.1/gson-2.10.1.jar

//Depois:
//Project → Properties → Java Build Path → Add External JARs → selecione gson-2.10.1.jar

import java.util.Scanner;
import java.util.ArrayList;
import java.io.FileWriter;
import java.io.FileReader;
import java.io.IOException;
import java.lang.reflect.Type;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.reflect.TypeToken;
import com.google.gson.JsonSyntaxException;

class ContaBancaria { //Inicia um objeto com as ações a serem realizadas futuramente
    String titular;
    String senha;
    double saldo;
    
    // Construtor padrão necessário para o Gson
    public ContaBancaria() {
        this.titular = "";
        this.senha = "";
        this.saldo = 0.0;
    }
    
    // Método para validar senha (melhoria de segurança)
    boolean validarSenha(String senhaInformada) {
        return this.senha.equals(senhaInformada);
    }

    //Deposita um valor na conta
    void depositar(double valor) {
        if (valor <= 0) {
            System.out.println("Valor de depósito deve ser positivo!");
            return;
        }
        saldo += valor;
        System.out.println("Depósito realizado! Saldo atual: " + saldo);
    }
    
    //Saca um valor na conta
    void sacar(double valor) {
        if (valor <= 0) {
            System.out.println("Valor de saque deve ser positivo!");
            return;
        }
        if (valor <= saldo) {
            saldo -= valor;
            System.out.println("Saque realizado! Saldo atual: " + saldo);
        } else {
            System.out.println("Saldo insuficiente.");
        }
    }
    
    //Mostra as informações da conta
    void mostrarInfo() {
        System.out.println("\nTitular: " + titular);
        System.out.println("Saldo: R$" + String.format("%.2f", saldo));
    }
}

// ===============================
//         CLASSE BANCO
// ===============================

public class Banco {
    
    //Inicializa o scanner e o arraylist
    static Scanner sc = new Scanner(System.in);
    static ArrayList<ContaBancaria> contas = new ArrayList<>();
    
    //Salvando em JSON
    static void salvarContasJSON() 
    {
        FileWriter writer = null;
        try 
        {
            Gson gson = new GsonBuilder().setPrettyPrinting().create();
            writer = new FileWriter("contas.json");

            gson.toJson(contas, writer);

            System.out.println("Contas salvas em JSON!");
        } catch (IOException e) 
        {
            System.out.println("Erro ao salvar contas: " + e.getMessage());
        } catch (Exception e) 
        {
            System.out.println("Erro inesperado ao salvar: " + e.getMessage());
        } finally 
        {
            if (writer != null) {
                try {
                    writer.close();
                } catch (IOException e) {
                    System.out.println("Erro ao fechar arquivo: " + e.getMessage());
                }
            }
        }
    }
    
    //Carregando contas do JSON
    static void carregarContasJSON() 
    {
        FileReader reader = null;
        try {
            Gson gson = new GsonBuilder().create();
            reader = new FileReader("contas.json");

            Type tipoLista = new TypeToken<ArrayList<ContaBancaria>>() {}.getType();

            contas = gson.fromJson(reader, tipoLista);

            if (contas == null)
                contas = new ArrayList<>();

            System.out.println("Contas carregadas do JSON!");
        } catch (IOException e) 
        {
            contas = new ArrayList<>();
            System.out.println("Nenhum arquivo encontrado. Banco iniciado vazio.");
        } catch (JsonSyntaxException e) 
        {
            contas = new ArrayList<>();
            System.out.println("Arquivo JSON corrompido. Banco iniciado vazio.");
        } catch (Exception e) 
        {
            contas = new ArrayList<>();
            System.out.println("Erro ao carregar contas. Banco iniciado vazio.");
        } finally 
        {
            if (reader != null) {
                try {
                    reader.close();
                } catch (IOException e) {
                    System.out.println("Erro ao fechar arquivo: " + e.getMessage());
                }
            }
        }
    }

    // ---- LOGIN ----
    static ContaBancaria login() {
        System.out.print("Nome: ");
        String nome = sc.nextLine().trim();
        
        if (nome.isEmpty()) {
            System.out.println("Nome não pode ser vazio!\n");
            return null;
        }

        System.out.print("Senha: ");
        String senha = sc.nextLine().trim();
        
        if (senha.isEmpty()) {
            System.out.println("Senha não pode ser vazia!\n");
            return null;
        }
        
        //Verifica se a conta existe dentro da lista
        for (ContaBancaria c : contas) {
            if (c.titular.equals(nome) && c.validarSenha(senha)) {
                return c;
            }
        }

        System.out.println("Conta não encontrada ou senha incorreta.\n");
        return null;
    }

    // ---- CRIAR CONTA ----
    static void criarConta() {
        //Inicialização de metodo que adiciona valores às variaveis
        ContaBancaria c = new ContaBancaria();

        System.out.print("Nome do titular: ");
        c.titular = sc.nextLine().trim();
        
        if (c.titular.isEmpty()) {
            System.out.println("Nome não pode ser vazio!\n");
            return;
        }

        System.out.print("Crie uma senha: ");
        c.senha = sc.nextLine().trim();
        
        if (c.senha.isEmpty()) {
            System.out.println("Senha não pode ser vazia!\n");
            return;
        }

        System.out.print("Saldo inicial: R$");
        double saldoInicial = sc.nextDouble();
        sc.nextLine(); // limpar buffer
        
        if (saldoInicial < 0) {
            System.out.println("Saldo inicial não pode ser negativo!\n");
            return;
        }
        
        c.saldo = saldoInicial;
        
        //Adiciona os dados da conta na lista
        contas.add(c);

        System.out.println("Conta criada com sucesso!\n");
    }

    // ---- MAIN ----
    public static void main(String[] args) {
        
        carregarContasJSON(); //carrega se existir

        int opc = 0;

        while (opc != 9) {

            System.out.println("==== MENU PRINCIPAL ====");
            System.out.println("1 - Criar conta");
            System.out.println("2 - Acessar conta");
            System.out.println("9 - Sair");
            System.out.print("Escolha: ");
            try {
                opc = sc.nextInt();
                sc.nextLine(); // limpar buffer
            } catch (Exception e) {
                System.out.println("Entrada inválida! Digite um número.");
                sc.nextLine(); // limpar buffer em caso de erro
                opc = 0; // valor inválido para continuar o loop
            }

            //Executa o metodo de criar conta
            if (opc == 1) {
                criarConta();
            } //Executa o metodo de acessar uma conta existente
            else if (opc == 2) {
                ContaBancaria contaLogada = login();

                if (contaLogada != null) {

                    int acao = 0;
                    while (acao != 9) {
                        System.out.println("\n--- Conta de " + contaLogada.titular + " ---");
                        System.out.println("1 - Depositar");
                        System.out.println("2 - Sacar");
                        System.out.println("3 - Mostrar saldo");
                        System.out.println("9 - Sair da conta");
                        System.out.print("Opção: ");
                        
                        try {
                            acao = sc.nextInt();
                            sc.nextLine(); // limpar buffer

                            if (acao == 1) {
                                System.out.print("Valor: R$");
                                double valor = sc.nextDouble();
                                sc.nextLine(); // limpar buffer
                                contaLogada.depositar(valor);
                            } 
                            else if (acao == 2) {
                                System.out.print("Valor: R$");
                                double valor = sc.nextDouble();
                                sc.nextLine(); // limpar buffer
                                contaLogada.sacar(valor);
                            }
                            else if (acao == 3)
                            {
                                contaLogada.mostrarInfo();
                            }
                            else if (acao != 9) {
                                System.out.println("Opção inválida! Tente novamente.");
                            }
                        } catch (Exception e) {
                            System.out.println("Entrada inválida! Digite um número.");
                            sc.nextLine(); // limpar buffer em caso de erro
                            acao = 0; // reset para continuar o loop
                        }
                    }
                }
            }
            else if (opc != 9) {
                System.out.println("Opção inválida! Tente novamente.\n");
            }
        }
        
        salvarContasJSON(); //salva antes de sair
        System.out.println("Programa encerrado!");
        sc.close();
    }
}
