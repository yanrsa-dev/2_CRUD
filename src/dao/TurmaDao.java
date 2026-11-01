package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import factory.ConexaoBanco;
import models.Turma;

public class TurmaDao {
    private String tipo_tabela = "universidade.turma";

    //Create
    public void insere(Turma turma) {
        String query = "INSERT INTO " + tipo_tabela
                + " (cod_disc, numero, ano, semestre) VALUES (?, ?, ?, ?) RETURNING id_turma";

        Connection conn = null;
        PreparedStatement pstm = null;
        ResultSet rset = null;

        try {
            //cria conexao com o DB
            conn = ConexaoBanco.receberConexao();

            //cria PreparedStatement para executar a query
            pstm = (PreparedStatement) conn.prepareStatement(query);

            pstm.setString(1, turma.getCod_disc());
            if (turma.getNumero() == null) {
                pstm.setNull(2, java.sql.Types.INTEGER);
            } else {
                pstm.setInt(2, turma.getNumero());
            }
            if (turma.getAno() == null) {
                pstm.setNull(3, java.sql.Types.SMALLINT);
            } else {
                pstm.setShort(3, turma.getAno());
            }
            if (turma.getSemestre() == null) {
                pstm.setNull(4, java.sql.Types.SMALLINT);
            } else {
                pstm.setShort(4, turma.getSemestre());
            }

            rset = pstm.executeQuery();
            if (rset.next()) {
                turma.setId_turma(rset.getInt("id_turma"));
            }
        } catch (Exception e) {
            System.err.println("Erro Detectado Na função Insere em TurmaDao (CATCH de FORA)" + e.getMessage()+ " \n");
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
                System.err.println("Erro Detectado Na função Insere em TurmaDao (CATCH de Dentro)" + e.getMessage()+ " \n");
                e.printStackTrace();
            }
        }
    }

    public List<Turma> getTurmas() {
        String query = "SELECT * FROM " + tipo_tabela;
        List<Turma> turmas = new ArrayList<Turma>();
        Connection conn = null;
        PreparedStatement pstm = null;
        ResultSet rset = null;

        try {
            conn = ConexaoBanco.receberConexao();
            pstm = (PreparedStatement) conn.prepareStatement(query);
            rset = pstm.executeQuery();

            while (rset.next()) {
                Turma turma = new Turma();
                turma.setId_turma(rset.getInt("id_turma"));
                turma.setCod_disc(rset.getString("cod_disc"));

                int numero = rset.getInt("numero");
                turma.setNumero(rset.wasNull() ? null : numero);

                short ano = rset.getShort("ano");
                turma.setAno(rset.wasNull() ? null : ano);

                short semestre = rset.getShort("semestre");
                turma.setSemestre(rset.wasNull() ? null : semestre);
                turmas.add(turma);
            }
        } catch (Exception e) {
            System.err.println("Erro Detectado Na função get em TurmaDao (CATCH de FORA)" + e.getMessage()+ " \n");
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
                System.err.println("Erro Detectado Na função get em TurmaDao (CATCH de Dentro)" + e.getMessage()+ " \n");
                e.printStackTrace();
            }
        }
        return turmas;
    }

    public void update(Turma turma) {
        String sql = "UPDATE " + tipo_tabela
                + " SET cod_disc = ?, numero = ?, ano = ?, semestre = ? WHERE id_turma = ?";

        Connection conn = null;
        PreparedStatement pstm = null;

        try {
            //cria Conexao com o banco Postgres
            conn = ConexaoBanco.receberConexao();

            //cria classe de execução da Query
            pstm = (PreparedStatement) conn.prepareStatement(sql);

            //Adicionando os valores que devem ser atualizados
            pstm.setString(1, turma.getCod_disc());
            if (turma.getNumero() == null) {
                pstm.setNull(2, java.sql.Types.INTEGER);
            } else {
                pstm.setInt(2, turma.getNumero());
            }
            if (turma.getAno() == null) {
                pstm.setNull(3, java.sql.Types.SMALLINT);
            } else {
                pstm.setShort(3, turma.getAno());
            }
            if (turma.getSemestre() == null) {
                pstm.setNull(4, java.sql.Types.SMALLINT);
            } else {
                pstm.setShort(4, turma.getSemestre());
            }
            //Qual a primary key da turma que queremos atualizar ?
            pstm.setInt(5, turma.getId_turma());

            pstm.execute();//executando a query
        } catch (Exception e) {
            System.err.println("Erro Detectado Na função update em TurmaDao (CATCH de FORA)" + e.getMessage()+ " \n");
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
                System.err.println("Erro Detectado Na função update em TurmaDao (CATCH de Dentro)" + e.getMessage()+ " \n");
                e.printStackTrace();
            }
        }
    }

    public void delete(Integer id_turma) {
        String sql = "DELETE FROM " + tipo_tabela + " WHERE id_turma = ?";
        Connection conn = null;
        PreparedStatement pstm = null;

        try {
            //cria Conexao com o banco Postgres
            conn = ConexaoBanco.receberConexao();

            //cria classe de execução da Query
            pstm = (PreparedStatement) conn.prepareStatement(sql);

            //setando o id_turma PK que queremos apagar
            pstm.setInt(1, id_turma);
            pstm.execute();//executando a query
        } catch (Exception e) {
            System.err.println("Erro Detectado Na função delete em TurmaDao (CATCH de FORA)" + e.getMessage()+ " \n");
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
                System.err.println("Erro Detectado Na função delete em TurmaDao (CATCH de Dentro)" + e.getMessage()+ " \n");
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
