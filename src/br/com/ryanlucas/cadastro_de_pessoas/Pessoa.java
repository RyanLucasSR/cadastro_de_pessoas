package br.com.ryanlucas.cadastro_de_pessoas;

public class Pessoa {

    private String nome;
    private int idade;
    private int id;

    public Pessoa(String nome, int idade, int id) {
        setNome(nome);
        setIdade(idade);
        setId(id);
    }

    public int getIdade() {
        return idade;
    }
    public void setIdade(int idade) {
        if (idade > 0) {
            this.idade = idade;
        }
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        if (nome != null) {
            this.nome = nome;
        }
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    @Override
    public String toString() {
        return String.format("=============\nId: %d\nNome: %s\nIdade: %d" +
                "\n=============\n", getId(), getNome(), getIdade());
    }
}
