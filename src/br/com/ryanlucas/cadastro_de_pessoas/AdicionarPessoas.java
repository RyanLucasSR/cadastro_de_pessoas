package br.com.ryanlucas.cadastro_de_pessoas;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class AdicionarPessoas {

    Pessoa pessoa;
    Connection conexao = FabricaConexao.getConexao();

    public void adicionarPessoas(String nome, int idade) throws SQLException {

        String sql = "INSERT INTO pessoas (nome, idade) VALUES (?, ?)";
        PreparedStatement stmt = conexao.prepareStatement(sql);

        stmt.setString(1,  nome);
        stmt.setInt(2, idade);

        int linhasAfetadas = stmt.executeUpdate();
        if (linhasAfetadas > 0) {
            System.out.println("Adicionado com sucesso!");

        }
        stmt.close();
    }
}
