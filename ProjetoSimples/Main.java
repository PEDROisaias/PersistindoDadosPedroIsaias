package ProjetoSimples;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class Main {
    public static void main(String[] args) {
        
        String url = "jdbc:mysql://localhost:3306/loja";
        String usuario = "root";
        String senha = "";

        try {
            Connection con = DriverManager.getConnection(url, usuario, senha);
            System.out.println("Conexão estabelecida com sucesso!");
            
            String sql = "SELECT * FROM produtos";
            Statement stat = con.createStatement();
            ResultSet resultado = stat.executeQuery(sql);

            System.out.println("Lista de Produtos:");
            while (resultado.next()) {
                int id = resultado.getInt("id");
                String nome = resultado.getString("nome");
                double preco = resultado.getDouble("preco");

                System.out.println(id + " - " + nome + " - R$" + preco);
            }

            resultado.close();
            stat.close();
            con.close();
        } catch (SQLException e) {
            System.out.println("Erro ao conectar: " + e.getMessage());
        }
    }
}