package factory;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexaoBanco {
        // Dados de teste para o banco de dados

        //url do database jdbc: postgresql = conexao postgre-java/ localhost: 5432 = porta / universidade = db
        private static final String url = "jdbc:postgresql://api-crud.cnvqzbu6wp5x.us-east-1.rds.amazonaws.com/pg";
        //username do db
        private static final String usuario = "postgres";
        //senha do db
        private static final String senha = "postgres";
        
     public static Connection receberConexao() throws SQLException {
    return DriverManager.getConnection(url, usuario, senha);
    }

        public static void main(String[] args) {
            try (Connection conexao = receberConexao()) {
                System.out.println("Conexão estabelecida com sucesso!");
            } catch (SQLException e) {
                System.err.println("Falha ao conectar ao PostgreSQL: " + e.getMessage());
                e.printStackTrace();
            }
        }
}
