package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import factory.ConexaoBanco;
import models.Professor;

public class ProfessorDao {
    private String tipo_tabela = "universidade.professor";

    //Create
    public void insere(Professor professor) {
        String query = "INSERT INTO " + tipo_tabela
                + " (mat_professor, cpf, departamento, formacao, data_admissao, "
                + "tipo_jornada_trabalho, salario) VALUES "
                + "(CAST(? AS universidade.matricula), CAST(? AS universidade.tipo_cpf), ?, "
                + "CAST(? AS universidade.tipo_formacao), ?, "
                + "CAST(? AS universidade.tipo_jornada), ?)";

        Connection conn = null;
        PreparedStatement pstm = null;

        try {
            //cria conexao com o DB
            conn = ConexaoBanco.receberConexao();

            //cria PreparedStatement para executar a query
            pstm = (PreparedStatement) conn.prepareStatement(query);

            pstm.setString(1, professor.getMat_professor());
            pstm.setBigDecimal(2, professor.getCpf());
            pstm.setString(3, professor.getDepartamento());
            pstm.setString(4, professor.getFormacao());
            pstm.setDate(5, professor.getData_admissao());
            pstm.setString(6, professor.getTipo_jornada_trabalho());
            if (professor.getSalario() == null) {
                pstm.setNull(7, java.sql.Types.DOUBLE);
            } else {
                pstm.setDouble(7, professor.getSalario());
            }

            pstm.execute();
        } catch (Exception e) {
            System.err.println("Erro Detectado Na função Insere em ProfessorDao (CATCH de FORA)" + e.getMessage() + " \n");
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
                System.err.println("Erro Detectado Na função Insere em ProfessorDao (CATCH de Dentro)" + e.getMessage()+ " \n");
                e.printStackTrace();
            }
        }
    }

    public List<Professor> getProfessores() {
        String query = "SELECT * FROM " + tipo_tabela;
        List<Professor> professores = new ArrayList<Professor>();
        Connection conn = null;
        PreparedStatement pstm = null;
        ResultSet rset = null;

        try {
            conn = ConexaoBanco.receberConexao();
            pstm = (PreparedStatement) conn.prepareStatement(query);
            rset = pstm.executeQuery();

            while (rset.next()) {
                Professor professor = new Professor();
                professor.setMat_professor(rset.getString("mat_professor"));
                professor.setCpf(rset.getBigDecimal("cpf"));
                professor.setDepartamento(rset.getString("departamento"));
                professor.setFormacao(rset.getString("formacao"));
                professor.setData_admissao(rset.getDate("data_admissao"));
                professor.setTipo_jornada_trabalho(rset.getString("tipo_jornada_trabalho"));
                double salario = rset.getDouble("salario");
                professor.setSalario(rset.wasNull() ? null : salario);
                professores.add(professor);
            }
        } catch (Exception e) {
            System.err.println("Erro Detectado Na função get em ProfessorDao (CATCH de FORA)" + e.getMessage()+ " \n");
            e.printStackTrace();
        } finally {
            try {
                if (pstm != null) {
                    pstm.close();
                }
                if (conn != null) {
                    conn.close();
                }
                if (rset != null) {
                    rset.close();
                }
            } catch (Exception e) {
                System.err.println("Erro Detectado Na função get em ProfessorDao (CATCH de Dentro)" + e.getMessage()+ " \n");
                e.printStackTrace();
            }
        }
        return professores;
    }

    public void update(Professor professor) {
        String sql = "UPDATE " + tipo_tabela
                + " SET cpf = CAST(? AS universidade.tipo_cpf), departamento = ?, "
                + "formacao = CAST(? AS universidade.tipo_formacao), data_admissao = ?, "
                + "tipo_jornada_trabalho = CAST(? AS universidade.tipo_jornada), salario = ? "
                + "WHERE mat_professor = CAST(? AS universidade.matricula)";

        Connection conn = null;
        PreparedStatement pstm = null;

        try {
            //cria Conexao com o banco Postgres
            conn = ConexaoBanco.receberConexao();

            //cria classe de execução da Query
            pstm = (PreparedStatement) conn.prepareStatement(sql);

            //Adicionando os valores que devem ser atualizados
            pstm.setBigDecimal(1, professor.getCpf());
            pstm.setString(2, professor.getDepartamento());
            pstm.setString(3, professor.getFormacao());
            pstm.setDate(4, professor.getData_admissao());
            pstm.setString(5, professor.getTipo_jornada_trabalho());
            if (professor.getSalario() == null) {
                pstm.setNull(6, java.sql.Types.DOUBLE);
            } else {
                pstm.setDouble(6, professor.getSalario());
            }
            //Qual a primary key do professor que queremos atualizar ?
            pstm.setString(7, professor.getMat_professor());

            pstm.execute();//executando a query
        } catch (Exception e) {
            System.err.println("Erro Detectado Na função update em ProfessorDao (CATCH de FORA)" + e.getMessage()+ " \n");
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
                System.err.println("Erro Detectado Na função update em ProfessorDao (CATCH de Dentro)" + e.getMessage()+ " \n");
                e.printStackTrace();
            }
        }
    }

    public void delete(String mat_professor) {
        String sql = "DELETE FROM " + tipo_tabela
                + " WHERE mat_professor = CAST(? AS universidade.matricula)";
        Connection conn = null;
        PreparedStatement pstm = null;

        try {
            //cria Conexao com o banco Postgres
            conn = ConexaoBanco.receberConexao();

            //cria classe de execução da Query
            pstm = (PreparedStatement) conn.prepareStatement(sql);

            //setando a matricula PK que queremos apagar
            pstm.setString(1, mat_professor);
            pstm.execute();//executando a query
        } catch (Exception e) {
            System.err.println("Erro Detectado Na função delete em ProfessorDao (CATCH de FORA)" + e.getMessage()+ " \n");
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
                System.err.println("Erro Detectado Na função delete em ProfessorDao (CATCH de Dentro)" + e.getMessage()+ " \n");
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
