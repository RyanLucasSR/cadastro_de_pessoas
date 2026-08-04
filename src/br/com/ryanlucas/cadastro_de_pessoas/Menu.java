package br.com.ryanlucas.cadastro_de_pessoas;

public class Menu {

    public String menu1(){
        return "[1]Adicionar pessoa\n" +
                "[2]Listar pessoas\n" +
                "[3]Atualizar pessoa\n" +
                "[4]Excluir pessoa\n" +
                "[0]Sair\n";
    }

    public String menu2(){
        return "[1]Listar todas\n" +
                "[2]Listar maiores de 18\n" +
                "[3]Listar menores de 18";
    }
}
