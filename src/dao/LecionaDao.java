package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import factory.ConexaoBanco;
import models.Leciona;

public class LecionaDao {
    private String tipo_tabela = "universidade.leciona";

    //Create
    public void insere(Leciona leciona) {
        String query = "INSERT INTO " + tipo_tabela
                + " (id_turma, mat_professor) VALUES (?, CAST(? AS universidade.matricula))";

        Connection conn = null;
        PreparedStatement pstm = null;

        try {
            //cria conexao com o DB
            conn = ConexaoBanco.receberConexao();

            //cria PreparedStatement para executar a query
            pstm = (PreparedStatement) conn.prepareStatement(query);

            pstm.setInt(1, leciona.getId_turma());
            pstm.setString(2, leciona.getMat_professor());

            pstm.execute();
        } catch (Exception e) {
            System.err.println("Erro Detectado Na função Insere em LecionaDao (CATCH de FORA)" + e.getMessage()+ " \n");
            e.printStackTrace();
        } finally {
            try {
                if (pstm != null) {
                    pstm.close();
                }
                if (conn != null) {
                    conn.close();
                }
            } catch (Exception e) {
                System.err.println("Erro Detectado Na função Insere em LecionaDao (CATCH de Dentro)" + e.getMessage()+ " \n");
                e.printStackTrace();
            }
        }
    }

    public List<Leciona> getLecionas() {
        String query = "SELECT * FROM " + tipo_tabela;
        List<Leciona> lecionas = new ArrayList<Leciona>();
        Connection conn = null;
        PreparedStatement pstm = null;
        ResultSet rset = null;

        try {
            conn = ConexaoBanco.receberConexao();
            pstm = (PreparedStatement) conn.prepareStatement(query);
            rset = pstm.executeQuery();

            while (rset.next()) {
                Leciona leciona = new Leciona();
                leciona.setId_turma(rset.getInt("id_turma"));
                leciona.setMat_professor(rset.getString("mat_professor"));
                lecionas.add(leciona);
            }
        } catch (Exception e) {
            System.err.println("Erro Detectado Na função get em LecionaDao (CATCH de FORA)" + e.getMessage()+ " \n");
            e.printStackTrace();
        } finally {
            try {
                if (rset != null) {
                    rset.close();
                }
                if (pstm != null) {
                    pstm.close();
                }
                if (conn != null) {
                    conn.close();
                }
            } catch (Exception e) {
                System.err.println("Erro Detectado Na função get em LecionaDao (CATCH de Dentro)" + e.getMessage()+ " \n");
                e.printStackTrace();
            }
        }
        return lecionas;
    }

    public void update(Leciona chaveAntiga, Leciona chaveNova) {
        String sql = "UPDATE " + tipo_tabela
                + " SET id_turma = ?, mat_professor = CAST(? AS universidade.matricula) "
                + "WHERE id_turma = ? AND mat_professor = CAST(? AS universidade.matricula)";

        Connection conn = null;
        PreparedStatement pstm = null;

        try {
            //cria Conexao com o banco Postgres
            conn = ConexaoBanco.receberConexao();

            //cria classe de execução da Query
            pstm = (PreparedStatement) conn.prepareStatement(sql);

            //Adicionando os valores que devem ser atualizados
            pstm.setInt(1, chaveNova.getId_turma());
            pstm.setString(2, chaveNova.getMat_professor());
            //Qual a chave primaria antiga da associação que queremos atualizar ?
            pstm.setInt(3, chaveAntiga.getId_turma());
            pstm.setString(4, chaveAntiga.getMat_professor());

            pstm.execute();//executando a query
        } catch (Exception e) {
            System.err.println("Erro Detectado Na função update em LecionaDao (CATCH de FORA)" + e.getMessage()+ " \n");
            e.printStackTrace();
        } finally {
            try {
                if (pstm != null) {
                    pstm.close();
                }
                if (conn != null) {
                    conn.close();
                }
            } catch (Exception e) {
                System.err.println("Erro Detectado Na função update em LecionaDao (CATCH de Dentro)" + e.getMessage()+ " \n");
                e.printStackTrace();
            }
        }
    }

    public void delete(Leciona leciona) {
        String sql = "DELETE FROM " + tipo_tabela
                + " WHERE id_turma = ? AND mat_professor = CAST(? AS universidade.matricula)";
        Connection conn = null;
        PreparedStatement pstm = null;

        try {
            //cria Conexao com o banco Postgres
            conn = ConexaoBanco.receberConexao();

            //cria classe de execução da Query
            pstm = (PreparedStatement) conn.prepareStatement(sql);

            //setando as chaves primarias da associação que queremos apagar
            pstm.setInt(1, leciona.getId_turma());
            pstm.setString(2, leciona.getMat_professor());
            pstm.execute();//executando a query
        } catch (Exception e) {
            System.err.println("Erro Detectado Na função delete em LecionaDao (CATCH de FORA)" + e.getMessage()+ " \n");
            e.printStackTrace();
        } finally {
            try {
                if (pstm != null) {
                    pstm.close();
                }
                if (conn != null) {
                    conn.close();
                }
            } catch (Exception e) {
                System.err.println("Erro Detectado Na função delete em LecionaDao (CATCH de Dentro)" + e.getMessage()+ " \n");
                e.printStackTrace();
            }
        }
    }
}

/*
CRUD
C=Create
R=Read
U=Update
D=Delete
*/
