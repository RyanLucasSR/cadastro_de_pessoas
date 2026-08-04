package br.com.ryanlucas.cadastro_de_pessoas;

import java.sql.SQLException;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) throws SQLException {

        AdicionarPessoas adicionar = new AdicionarPessoas();
        VerPessoas verPessoas = new VerPessoas();
        UpdatePessoa updatePessoa = new UpdatePessoa();
        DeletarPessoa deletarPessoa = new DeletarPessoa();

        Scanner entrada = new Scanner(System.in);

        Menu menu = new Menu();
        boolean continuar = true;

        while (continuar) {
            System.out.println(menu.menu1());

            System.out.println("Informe qual deseja: ");
            int opcao = entrada.nextInt();

            switch (opcao) {
                case 1:
                    entrada.nextLine();

                    System.out.println("Informe seu nome: ");
                    String nome = entrada.nextLine();

                    System.out.println("Informe sua idade: ");
                    int idade = entrada.nextInt();

                    adicionar.adicionarPessoas(nome, idade);

                    break;

                case 2:
                    System.out.println(menu.menu2());
                    System.out.println("Informe qual deseja: ");

                    int escolhaVerPessoas = entrada.nextInt();

                    if (escolhaVerPessoas == 1) {
                        verPessoas.verPessoas();

                    }else if (escolhaVerPessoas == 2) {
                        verPessoas.maioresDeIdade();

                    }else if (escolhaVerPessoas == 3) {
                        verPessoas.menorDeIdade();

                    }else {
                        System.out.println("Valor inserido invalido!");
                    }

                    break;

                case 3:
                    System.out.println("Informe o id: ");
                    int id = entrada.nextInt();

                    updatePessoa.conferirPessoa(id);

                    entrada.nextLine();

                    System.out.println("Deseja continuar? (S/N)");
                    String continuarUpdate = entrada.nextLine();

                    if (continuarUpdate.equalsIgnoreCase("S")
                            || continuarUpdate.equalsIgnoreCase("sim")) {

                        System.out.println("Informe o novo nome: ");
                        String novoNome = entrada.nextLine();

                        System.out.println("Informe o nova idade: ");
                        int novaIdade = entrada.nextInt();

                        updatePessoa.atualizar(id, novoNome, novaIdade);
                    }

                    break;
                case 4:
                    System.out.println("Informe o id: ");
                    int codigo = entrada.nextInt();

                    entrada.nextLine();
                    System.out.println("Deseja continuar? (S/N)");
                    String continuarDelete = entrada.nextLine();

                    if (continuarDelete.equalsIgnoreCase("S")
                    || continuarDelete.equalsIgnoreCase("sim")) {

                        deletarPessoa.deletarPessoa(codigo);
                    }
                    break;

                case 0:
                    System.out.println("Saindo...");

                    continuar = false;
                    break;
                default:
                    System.out.println("Valor invalido!");
            }
        }
    }
}
