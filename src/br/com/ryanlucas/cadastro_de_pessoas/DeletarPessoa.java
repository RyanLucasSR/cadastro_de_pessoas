package br.com.ryanlucas.cadastro_de_pessoas;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class DeletarPessoa {

    Connection conexao = FabricaConexao.getConexao();

    public void deletarPessoa(int id) throws SQLException {
        String sql = "DELETE FROM pessoas WHERE id = ?";

        PreparedStatement stmt = conexao.prepareStatement(sql);
        stmt.setInt(1, id);

        if(stmt.executeUpdate() > 0) {
            System.out.println("Pessoa removida com sucesso");
        }else {
            System.out.println("Não foi possivel remover!!");
        }

        stmt.close();
    }
}
