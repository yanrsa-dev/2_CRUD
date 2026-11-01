package util;

import dao.ProfessorDao;
import dao.UsuarioDao;
import models.Leciona;
import models.Professor;
import models.Turma;
import models.Usuario;

import dao.LecionaDao;
import dao.TurmaDao;

public class UtilForVisual {

        UsuarioDao userDao= new UsuarioDao();
            ProfessorDao profDao= new ProfessorDao();
                TurmaDao turmaDao= new TurmaDao();
                    LecionaDao lecionaDao = new LecionaDao();

    public void vehUsuarios(){
         System.out.print("=====USUARIOS=============================== \n\n");
        for(Usuario u: userDao.getUsuarios()){
         System.out.printf("#nome: %s | cpf: %s | data_nascimento: %s | email: %s | telefone: %s | login: %s | senha: %s     \n\n"
         ,u.getNome(),u.getCpf(),u.getData_nascimento()
         ,java.util.Arrays.toString(u.getEmail()),java.util.Arrays.toString(u.getTelefone())
         ,u.getLogin(),u.getSenha());
        }
    }

    public void vehProfessores(){
         System.out.print("=====PROFESSORES=============================== \n\n");
        for(Professor p: profDao.getProfessores()){
         System.out.printf("#mat_professor: %s | cpf: %s" +
         "| departamento: %s | formacao: %s | data_formacao: %s " +
         "| tipo_jornada_trabalho: %s | salario: %f     \n\n"
         ,p.getMat_professor(),p.getCpf(),p.getDepartamento()
         ,p.getFormacao(),p.getData_admissao()
         ,p.getTipo_jornada_trabalho(),p.getSalario());
        }
    } 
    public void vehLecionas(){
         System.out.print("=====LECIONAS=============================== \n\n");
        for(Leciona l: lecionaDao.getLecionas()){
         System.out.printf("#id_turma: %d | mat_professor: %s   \n\n" 
         ,l.getId_turma(),l.getMat_professor());
        }
    }
    public void vehTurmas(){
         System.out.print("=====TURMAS=============================== \n\n");
        for(Turma t: turmaDao.getTurmas()){
         System.out.printf("#id_turma: %d | cod_disc: %s" +
         "| numero: %d | ano: %s | semestre: %s " +
         "| tipo_jornada_trabalho: %s | salario: %f     \n\n"
         ,t.getId_turma(),t.getCod_disc(),t.getNumero()
         ,t.getAno(),t.getSemestre());
        }
    }
    
    
  }
