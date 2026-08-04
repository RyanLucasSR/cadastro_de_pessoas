package br.com.ryanlucas.cadastro_de_pessoas;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class VerPessoas {

    List<Pessoa> pessoas = new ArrayList<>();
    List<Pessoa> pessoasMaiores = new ArrayList<>();
    List<Pessoa> pessoasMenores = new ArrayList<>();

    Connection conexao = FabricaConexao.getConexao();

    public void verPessoas() throws SQLException {
        pessoas.clear();

        String sql = "SELECT * FROM pessoas";
        PreparedStatement stmt = conexao.prepareStatement(sql);

        ResultSet resultado = stmt.executeQuery();

        while (resultado.next()) {
            String nome = resultado.getString("nome");
            int idade = resultado.getInt("idade");
            int id = resultado.getInt("id");

            pessoas.add(new Pessoa(nome, idade, id));
        }

        pessoas.forEach(System.out::println);
        stmt.close();
    }

    public void maioresDeIdade() throws SQLException {
        pessoas.clear();

        String sql = "SELECT * FROM pessoas WHERE idade >= 18";
        Statement stmt = conexao.createStatement();

        ResultSet resultado = stmt.executeQuery(sql);
        while (resultado.next()) {
            int id = resultado.getInt("id");
            int idade = resultado.getInt("idade");
            String nome = resultado.getString("nome");

            pessoas.add(new Pessoa(nome, idade, id));
        }
        pessoas.forEach(System.out::println);
        stmt.close();
    }

    public void menorDeIdade() throws SQLException {
        pessoas.clear();

        String sql = "SELECT * FROM pessoas WHERE idade < 18";
        Statement stmt = conexao.createStatement();

        ResultSet resultado = stmt.executeQuery(sql);
        while (resultado.next()) {
            int id = resultado.getInt("id");
            int idade = resultado.getInt("idade");
            String nome = resultado.getString("nome");

            pessoas.add(new Pessoa(nome, idade, id));
        }
        pessoas.forEach(System.out::println);
        stmt.close();
    }
}
