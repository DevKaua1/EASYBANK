package Controller;

import Model.Conexao;
import Model.Cliente;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class Cliente_DAO {
    public void cadastrar(Cliente cliente) {
        String sql =
                "INSERT INTO clientes(nomecli, cpfcli, senha) VALUES (?, ?, ?)";

        try {

            Connection conn = Conexao.conectar();

            PreparedStatement stmt =
                    conn.prepareStatement(sql);

            stmt.setString(1, cliente.getNomecli());

            stmt.setString(2, cliente.getCpfcli());

            stmt.setString(3, cliente.getSenha());

            stmt.execute();

            stmt.close();

            conn.close();

            System.out.println("Cliente cadastrado!");

        } catch (
                SQLException e) {

            System.out.println("Erro ao cadastrar");
            e.printStackTrace();
        }

    }
}