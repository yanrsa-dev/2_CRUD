error id: file://<HOME>/Documentos/UFS/Eng%20de%20Dados/2_CRUD/src/factory/ConexaoBanco.java:java/lang/Throwable#getMessage().
file://<HOME>/Documentos/UFS/Eng%20de%20Dados/2_CRUD/src/factory/ConexaoBanco.java
empty definition using pc, found symbol in pc: java/lang/Throwable#getMessage().
empty definition using semanticdb
empty definition using fallback
non-local guesses:

offset: 1037
uri: file://<HOME>/Documentos/UFS/Eng%20de%20Dados/2_CRUD/src/factory/ConexaoBanco.java
text:
```scala
package factory;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexaoBanco {
        // Dados de teste para o banco de dados

        //url do database jdbc: postgresql = conexao postgre-java/ localhost: 5432 = porta / universidade = db
        private static final String url = "jdbc:postgresql://universidade.cctx3fvpbtwl.us-east-1.rds.amazonaws.com:5432/universidade";
        //username do db
        private static final String usuario = "postgres";
        //senha do db
        private static final String senha = "psql2006";
        
     public static Connection receberConexao() throws SQLException {
    return DriverManager.getConnection(url, usuario, senha);
    }

        public static void main(String[] args) {
            try (Connection conexao = receberConexao()) {
                System.out.println("Conexão estabelecida com sucesso!");
            } catch (SQLException e) {
                System.err.println("Falha ao conectar ao PostgreSQL: " + e.getMe@@ssage());
                e.printStackTrace();
            }
        }
}

```


#### Short summary: 

empty definition using pc, found symbol in pc: java/lang/Throwable#getMessage().