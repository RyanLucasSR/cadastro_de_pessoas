package br.com.ryanlucas.cadastro_de_pessoas;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class UpdatePessoa {

    Pessoa p;

    Connection conexao = FabricaConexao.getConexao();

    public void conferirPessoa(int codigo) throws SQLException {

        String select = "SELECT * FROM pessoas WHERE id = ?";

        PreparedStatement stmt = conexao.prepareStatement(select);
        stmt.setInt(1, codigo);

        ResultSet resultado = stmt.executeQuery();

        while (resultado.next()) {
            String nome = resultado.getString("nome");
            int idade = resultado.getInt("idade");

            p = new Pessoa(nome, idade, codigo);
        }
        System.out.println(p);
        stmt.close();
    }

    public void atualizar(int id, String nome, int idade) throws SQLException {
        String update = "UPDATE pessoas SET nome = ?, idade = ? WHERE id = ?";

        PreparedStatement stmt = conexao.prepareStatement(update);
        stmt.setString(1, nome);
        stmt.setInt(2, idade);
        stmt.setInt(3, id);

        int linhasAfetadas = stmt.executeUpdate();
        if(linhasAfetadas > 0) {
            System.out.println("Atualizado com sucesso!");

        }
        stmt.close();
    }
}
