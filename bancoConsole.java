import java.util.Scanner;
import java.util.ArrayList;

class Contas {
    String usuario;
    int idade, senha;
    float saldo;

    Contas(String usuario, int idade, int senha, float saldo) {
        this.usuario = usuario;
        this.idade = idade;
        this.senha = senha;
        this.saldo = saldo;
    }
}

public class Main {
    static Scanner leia = new Scanner(System.in);
    static ArrayList<Contas> contas = new ArrayList<>();
    static int opcao;

    // Verifica se um nome de usuário já está cadastrado
    static boolean usuarioExiste(String nome) {
        for (Contas c : contas) {
            if (c.usuario.equalsIgnoreCase(nome)) {
                return true;
            }
        }
        return false;
    }

    // Busca uma conta pelo nome de usuário
    static Contas buscarConta(String nome) {
        for (Contas c : contas) {
            if (c.usuario.equalsIgnoreCase(nome)) {
                return c;
            }
        }
        return null;
    }

    static void cadastrar() {
        System.out.println("\n===== CADASTRO =====");

        System.out.print("Qual seu nome de usuário? ");
        String novoUsuario = leia.next();

        while (usuarioExiste(novoUsuario)) {
            System.out.print("Esse nome já está sendo utilizado! Tente outro: ");
            novoUsuario = leia.next();
        }

        System.out.print("Qual sua idade? ");
        int novaIdade = leia.nextInt();

        while (novaIdade <= 0 || novaIdade > 120) {
            System.out.print("Idade inválida! Digite novamente: ");
            novaIdade = leia.nextInt();
        }

        System.out.print("Crie uma senha (apenas números): ");
        int novaSenha = leia.nextInt();

        Contas novaConta = new Contas(novoUsuario, novaIdade, novaSenha, 0.0f);
        contas.add(novaConta);

        System.out.println("\nSua conta foi criada com sucesso! Bem-vindo(a), " + novoUsuario + "!");
    }

    static void login() {
        System.out.println("\n===== LOGIN =====");

        System.out.print("Usuário: ");
        String nomeLogin = leia.next();

        System.out.print("Senha: ");
        int senhaLogin = leia.nextInt();

        Contas contaEncontrada = buscarConta(nomeLogin);

        if (contaEncontrada == null) {
            System.out.println("Usuário não encontrado!");
            return;
        }

        if (contaEncontrada.senha != senhaLogin) {
            System.out.println("Senha incorreta!");
            return;
        }

        System.out.println("\nLogin realizado com sucesso! Bem-vindo(a), " + contaEncontrada.usuario + "!");
        menuUsuario(contaEncontrada);
    }

    static void menuUsuario(Contas conta) {
        int opcaoUser = -1;

        while (opcaoUser != 0) {
            System.out.println("\n===== MENU DO USUÁRIO =====");
            System.out.println("Usuário: " + conta.usuario);
            System.out.printf("Saldo atual: R$ %.2f%n", conta.saldo);
            System.out.println("---------------------------");
            System.out.println("1 - Depositar");
            System.out.println("2 - Sacar");
            System.out.println("3 - Transferir");
            System.out.println("4 - Alterar senha");
            System.out.println("0 - Sair / Logout");
            System.out.print("Opção: ");

            opcaoUser = leia.nextInt();

            switch (opcaoUser) {
                case 1:
                    depositar(conta);
                    break;
                case 2:
                    sacar(conta);
                    break;
                case 3:
                    transferir(conta);
                    break;
                case 4:
                    alterarSenha(conta);
                    break;
                case 0:
                    System.out.println("Logout realizado. Até logo, " + conta.usuario + "!");
                    break;
                default:
                    System.out.println("Opção inválida! Tente novamente.");
            }
        }
    }

    static void depositar(Contas conta) {
        System.out.print("\nValor para depositar: R$ ");
        float valor = leia.nextFloat();

        if (valor <= 0) {
            System.out.println("Valor inválido! O depósito deve ser maior que zero.");
            return;
        }

        conta.saldo += valor;
        System.out.printf("Depósito de R$ %.2f realizado com sucesso!%n", valor);
        System.out.printf("Novo saldo: R$ %.2f%n", conta.saldo);
    }

    static void sacar(Contas conta) {
        System.out.print("\nValor para sacar: R$ ");
        float valor = leia.nextFloat();

        if (valor <= 0) {
            System.out.println("Valor inválido! O saque deve ser maior que zero.");
            return;
        }

        if (valor > conta.saldo) {
            System.out.println("Saldo insuficiente!");
            System.out.printf("Saldo disponível: R$ %.2f%n", conta.saldo);
            return;
        }

        conta.saldo -= valor;
        System.out.printf("Saque de R$ %.2f realizado com sucesso!%n", valor);
        System.out.printf("Novo saldo: R$ %.2f%n", conta.saldo);
    }

    static void transferir(Contas contaOrigem) {
        System.out.print("\nNome do usuário destinatário: ");
        String nomeDestino = leia.next();

        if (nomeDestino.equalsIgnoreCase(contaOrigem.usuario)) {
            System.out.println("Você não pode transferir para sua própria conta!");
            return;
        }

        Contas contaDestino = buscarConta(nomeDestino);

        if (contaDestino == null) {
            System.out.println("Usuário destinatário não encontrado!");
            return;
        }

        System.out.print("Valor para transferir: R$ ");
        float valor = leia.nextFloat();

        if (valor <= 0) {
            System.out.println("Valor inválido! A transferência deve ser maior que zero.");
            return;
        }

        if (valor > contaOrigem.saldo) {
            System.out.println("Saldo insuficiente!");
            System.out.printf("Saldo disponível: R$ %.2f%n", contaOrigem.saldo);
            return;
        }

        contaOrigem.saldo -= valor;
        contaDestino.saldo += valor;

        System.out.printf("Transferência de R$ %.2f para %s realizada com sucesso!%n", valor, contaDestino.usuario);
        System.out.printf("Novo saldo: R$ %.2f%n", contaOrigem.saldo);
    }

    static void alterarSenha(Contas conta) {
        System.out.print("\nDigite sua senha atual: ");
        int senhaAtual = leia.nextInt();

        if (senhaAtual != conta.senha) {
            System.out.println("Senha incorreta! Operação cancelada.");
            return;
        }

        System.out.print("Digite a nova senha: ");
        int novaSenha = leia.nextInt();

        System.out.print("Confirme a nova senha: ");
        int confirmaSenha = leia.nextInt();

        if (novaSenha != confirmaSenha) {
            System.out.println("As senhas não coincidem! Operação cancelada.");
            return;
        }

        conta.senha = novaSenha;
        System.out.println("Senha alterada com sucesso!");
    }

    static void menuInicial() {
        opcao = -1;

        while (opcao != 0) {
            System.out.println("\n===== SISTEMA BANCÁRIO =====");
            System.out.println("1 - Cadastrar");
            System.out.println("2 - Realizar Login");
            System.out.println("0 - Sair");
            System.out.print("Opção: ");

            opcao = leia.nextInt();

            switch (opcao) {
                case 1:
                    cadastrar();
                    break;
                case 2:
                    if (contas.isEmpty()) {
                        System.out.println("Nenhuma conta cadastrada! Faça seu cadastro primeiro.");
                    } else {
                        login();
                    }
                    break;
                case 0:
                    System.out.println("Encerrando o sistema. Até logo!");
                    break;
                default:
                    System.out.println("Opção inválida! Tente novamente.");
            }
        }
    }

    public static void main(String[] args) {
        System.out.println("===== BEM-VINDO AO SISTEMA BANCÁRIO =====\n");
        menuInicial();
        leia.close();
    }
}