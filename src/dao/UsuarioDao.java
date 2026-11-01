package dao;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import factory.ConexaoBanco;
import models.Usuario;


public class UsuarioDao {
    private String tipo_tabela="universidade.usuario";
    //Create
    public void insere (Usuario usuario){

        String query= "INSERT INTO " + tipo_tabela + " VALUES (?,?,?,?,?,?,?)";

        Connection conn=null;
        
        PreparedStatement pstm=null;

        try{
            //cria conexao com o DB
            conn=ConexaoBanco.receberConexao();

            //cria PreparedStatement para executar a query
            pstm= (PreparedStatement) conn.prepareStatement(query);

               pstm.setBigDecimal(1,usuario.getCpf());//seta o cpf
               pstm.setString(2,usuario.getNome());//seta nome 
                 pstm.setDate(3,usuario.getData_nascimento());//seta dataq_nascimento
                  if (usuario.getEmail() == null) {
                      pstm.setNull(4, java.sql.Types.ARRAY);
                  } else {
                      pstm.setArray(4, conn.createArrayOf("varchar", usuario.getEmail()));
                  }//seta email
                   if (usuario.getTelefone() == null) {
                       pstm.setNull(5, java.sql.Types.ARRAY);
                   } else {
                       pstm.setArray(5, conn.createArrayOf("varchar", usuario.getTelefone()));
                   }
                    pstm.setString(6,usuario.getLogin());//seta login
                     pstm.setString(7,usuario.getSenha());//seta senha
            
            pstm.execute();
        }catch(Exception e){
            System.err.println("Erro Detectado Na função Insere em UsuarioDao (CATCH de FORA)" + e.getMessage());
            e.printStackTrace();
        } finally {
            try{
                if(pstm!=null){
                 pstm.close();
                 }
                    if(conn!=null){
                        conn.close();
                    }
            }catch(Exception e){
            System.err.println("Erro Detectado Na função Insere em UsuarioDao (CATCH de Dentro)" + e.getMessage());
            e.printStackTrace();
        }

        }

      }

      public List<Usuario> getUsuarios(){
        String query= "SELECT * FROM " + tipo_tabela;
        List<Usuario> usuarios = new ArrayList<Usuario>();
        Connection conn=null;
            PreparedStatement pstm=null;
                ResultSet rset=null;
        try{
            conn=ConexaoBanco.receberConexao();
            pstm= (PreparedStatement) conn.prepareStatement(query);
            rset=pstm.executeQuery();

            while(rset.next()){
                Usuario usuario = new Usuario();

                usuario.setCpf(rset.getBigDecimal("cpf"));
                usuario.setNome(rset.getString("nome"));
                usuario.setData_nascimento(rset.getDate("data_nascimento"));

                //TRATANDO EMAILS NULL
                java.sql.Array email = rset.getArray("email");
                usuario.setEmail(email == null ? null : (String[]) email.getArray());
                //TRATANDO TELEFONES NULL
                java.sql.Array telefone = rset.getArray("telefone");
                usuario.setTelefone(telefone == null ? null : (String[]) telefone.getArray());

                usuario.setLogin(rset.getString("login"));
                usuario.setSenha(rset.getString("senha"));
                usuarios.add(usuario);
            }

        }catch(Exception e){
            System.err.println("Erro Detectado Na função get em UsuarioDao (CATCH de FORA)" + e.getMessage());
            e.printStackTrace();
        } finally {
            try{
                if(pstm!=null){
                 pstm.close();
                 }
                if(conn!=null){
                 conn.close();
                }
                if (rset!=null){
                    rset.close();
                }
            }catch(Exception e){
            System.err.println("Erro Detectado Na função get em UsuarioDao (CATCH de Dentro)" + e.getMessage());
            e.printStackTrace();
        }
      }
      return usuarios;
    }

      public void update(Usuario usuario){

            String sql= "UPDATE " + tipo_tabela + 
            " SET nome = ? ,data_nascimento= ? , email = ?, telefone= ?, login= ? , senha= ?" 
            + " WHERE cpf = ?";

        Connection conn = null;
        PreparedStatement pstm = null;

        try{
            //cria Conexao com o banco Postgres
            conn=ConexaoBanco.receberConexao();

            //cria classe de execução da Query
            pstm=(PreparedStatement) conn.prepareStatement(sql);

            //Adicionando os valores que devem ser atualizados
             pstm.setString(1,usuario.getNome());//seta nome 
                 pstm.setDate(2,usuario.getData_nascimento());//seta dataq_nascimento
                  if (usuario.getEmail() == null) {
                      pstm.setNull(3, java.sql.Types.ARRAY);
                  } else {
                      pstm.setArray(3, conn.createArrayOf("varchar", usuario.getEmail()));
                  }//seta email
                   if (usuario.getTelefone() == null) {
                       pstm.setNull(4, java.sql.Types.ARRAY);
                   } else {
                       pstm.setArray(4, conn.createArrayOf("varchar", usuario.getTelefone()));
                   }
                    pstm.setString(5,usuario.getLogin());//seta login
                     pstm.setString(6,usuario.getSenha());//seta senha
            //Qual a primary key do usuario que queremos atualizar ?
            pstm.setBigDecimal(7,usuario.getCpf());//seta o cpf (os numeros sao os indices em VALUES (?,?,?,?,?,?,?))

            pstm.execute();//executando a query
              }catch(Exception e){
            System.err.println("Erro Detectado Na função update em UsuarioDao (CATCH de FORA)" + e.getMessage());
            e.printStackTrace();
        } finally {
            try{
                if(pstm!=null){
                 pstm.close();
                 }
                    if(conn!=null){
                        conn.close();
                    }
            }catch(Exception e){
            System.err.println("Erro Detectado Na função update em UsuarioDao (CATCH de Dentro)" + e.getMessage());
            e.printStackTrace();
        }

        }
            
      }

      public void delete(BigDecimal cpf){
        String sql = "DELETE FROM " + tipo_tabela + " WHERE cpf = ?";

         Connection conn = null;
        PreparedStatement pstm = null;

        try{
            //cria Conexao com o banco Postgres
            conn=ConexaoBanco.receberConexao();

            //cria classe de execução da Query
            pstm=(PreparedStatement) conn.prepareStatement(sql);

            //setando o cpf PK que queremos apagar
            pstm.setBigDecimal(1,cpf);
              pstm.execute();//executando a query
              }catch(Exception e){
            System.err.println("Erro Detectado Na função delete em UsuarioDao (CATCH de FORA)" + e.getMessage());
            e.printStackTrace();
        } finally {
            try{
                if(pstm!=null){
                 pstm.close();
                 }
                    if(conn!=null){
                        conn.close();
                    }
            }catch(Exception e){
            System.err.println("Erro Detectado Na função delete em UsuarioDao (CATCH de Dentro)" + e.getMessage());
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