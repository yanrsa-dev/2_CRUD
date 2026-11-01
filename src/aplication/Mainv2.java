
    package aplication;

    import java.math.BigDecimal;
    import java.sql.Date;
    import java.util.Scanner;

    import dao.LecionaDao;
    import dao.ProfessorDao;
    import dao.TurmaDao;
    import dao.UsuarioDao;
    import models.Leciona;
    import models.Professor;
    import models.Turma;
    import models.Usuario;
    import util.UtilForReading;
    import util.UtilForVisual;

    public class Mainv2 {
        public static void main(String[] args) {

            try (Scanner sc = new Scanner(System.in)) {
                UsuarioDao userDao = new UsuarioDao();
            ProfessorDao profDao = new ProfessorDao();
            LecionaDao lecionaDao = new LecionaDao();
            TurmaDao turmaDao = new TurmaDao();
            

            boolean liga = true;
            while (liga) {
                System.out.print("CRUD JAVA POSTGRE\n");
                System.out.print("1- Inserir\n 2- Atualizar\n 3- Deletar \n 4- Visualizar \n 5- Encerrar \n");
                int op = Integer.parseInt(sc.nextLine());

                switch (op) {
                    case 1:
                        System.out.print("Interface de Inserção\n");
                        System.out.print("1- Inserir Usuario\n 2- Inserir Professor\n 3- Inserir Turma\n"
                                + " 4- Inserir Leciona\n 5- Voltar para tela inicial\n");
                        int op1 = Integer.parseInt(sc.nextLine());

                        switch (op1) {
                            case 1:
                                System.out.println("Irei coletar os dados do Usuario a ser inserido.");

                                System.out.print("Escreva um CPF [Obrigatório] (apenas 11 numeros): ");
                                BigDecimal cpf1 = new BigDecimal(sc.nextLine());

                                System.out.print("Escreva um nome [Obrigatório]: ");
                                String nome1 = sc.nextLine();

                                Date data_nascimento1 = UtilForReading.lerDataOpcional(sc,
                                        "Data de nascimento [Opcional] (AAAA-MM-DD)");

                                String[] emails = UtilForReading.lerLista(sc, "Digite um email [Opcional]");
                                String[] telefones = UtilForReading.lerLista(sc, "Digite um telefone [Opcional]");

                                String login1 = UtilForReading.lerOpcional(sc, "Login [Opcional]");

                                String senha1 = UtilForReading.lerOpcional(sc, "Senha [Opcional]");

                                Usuario user1 = new Usuario(
                                        cpf1,
                                        nome1,
                                        data_nascimento1,
                                        emails,
                                        telefones,
                                        login1,
                                        senha1);
                                userDao.insere(user1);
                                System.out.println("Solicitacao de insercao do usuario concluida.");
                                break;
                            case 2:
                                System.out.println("Irei coletar os dados do Professor a ser inserido.");

                                System.out.print("Escreva uma mat_professor [Obrigatório] (Modelo: P100,P1100,etc..): ");
                                String mat_professor1 = sc.nextLine();

                                BigDecimal cpfProf1 = UtilForReading.lerBigDecimalOpcional(sc,
                                        "CPF do professor [Opcional] (11 numeros; se informado, "
                                                + "deve ser de um Usuario ja cadastrado)");

                                String departamento1 = UtilForReading.lerOpcional(sc,
                                        "Departamento [Opcional] (exemplo: DCOMP; se informado, "
                                                + "deve ser um departamento ja cadastrado)");

                                String formacao1 = UtilForReading.lerOpcional(sc,
                                        "Formacao [Opcional] (Graduação, Especialização, Mestrado, Doutorado)");

                                Date data_admissao1 = UtilForReading.lerDataOpcional(sc,
                                        "Data de admissao [Opcional] (AAAA-MM-DD)");

                                String tipo_jornada_trabalho1 = UtilForReading.lerOpcional(sc,
                                        "Jornada [Opcional] (20h, 40h ou DE)");

                                Double salario1 = UtilForReading.lerDoubleOpcional(sc,
                                        "Salario [Opcional] (exemplo: 2010.0)");

                                Professor prof1 = new Professor(
                                        mat_professor1,
                                        cpfProf1,
                                        departamento1,
                                        formacao1,
                                        data_admissao1,
                                        tipo_jornada_trabalho1,
                                        salario1);
                                profDao.insere(prof1);
                                System.out.println("Solicitacao de insercao de Professor concluida.");
                                break;
                            case 3:
                                System.out.println("Irei coletar os dados da Turma a ser inserida.");

                                System.out.print("Escreva um codigo de disciplina [Obrigatório] (ate 8 caracteres; "
                                        + "deve existir na tabela disciplina): ");
                                String cod_disc1 = sc.nextLine();

                                Integer numero1 = UtilForReading.lerIntegerOpcional(sc,
                                        "Numero da turma [Opcional]");

                                Short ano1 = UtilForReading.lerShortOpcional(sc,
                                        "Ano [Opcional] (informe junto com semestre e use um par cadastrado)");

                                Short semestre1 = UtilForReading.lerShortOpcional(sc,
                                        "Semestre [Opcional] (informe junto com ano e use um par cadastrado)");

                                Turma turma1 = new Turma(
                                        null,
                                        cod_disc1,
                                        numero1,
                                        ano1,
                                        semestre1);
                                turmaDao.insere(turma1);
                                System.out.println("Solicitacao de insercao da Turma concluida. ID gerado: "
                                        + turma1.getId_turma());
                                break;
                            case 4:
                                System.out.println("Irei coletar os dados da associacao Leciona a ser inserida.");

                                System.out.print("Escreva o id_turma [Obrigatório] "
                                        + "(deve ser de uma Turma ja cadastrada): ");
                                Integer id_turma1 = Integer.valueOf(sc.nextLine());

                                System.out.print("Escreva a mat_professor [Obrigatório] "
                                        + "(deve ser de um Professor ja cadastrado): ");
                                String mat_professorLeciona1 = sc.nextLine();

                                Leciona leciona1 = new Leciona(id_turma1, mat_professorLeciona1);
                                lecionaDao.insere(leciona1);
                                System.out.println("Solicitacao de insercao de Leciona concluida.");
                                break;
                            case 5:
                                System.out.println("Voltando para a tela inicial.");
                                break;
                            default:
                                System.out.println("Opcao de insercao invalida.");
                                break;
                        }
                        break;
                    case 2:
                        System.out.print("Interface de Atualização\n");
                        System.out.print("1- Atualizar Usuario\n 2- Atualizar Professor\n 3- Atualizar Turma\n"
                                + " 4- Atualizar Leciona\n 5- Voltar para tela inicial\n");
                        int op2 = Integer.parseInt(sc.nextLine());

                        switch (op2) {
                            case 1:
                                System.out.println("Informe o CPF do Usuario que deseja atualizar.");
                                System.out.print("CPF [Obrigatorio]: ");
                                BigDecimal cpfAtualizacao = new BigDecimal(sc.nextLine());

                                Usuario usuarioAtual = null;
                                for (Usuario usuario : userDao.getUsuarios()) {
                                    if (usuario.getCpf().compareTo(cpfAtualizacao) == 0) {
                                        usuarioAtual = usuario;
                                        break;
                                    }
                                }

                                if (usuarioAtual == null) {
                                    System.out.println("Nenhum Usuario encontrado com esse CPF.");
                                    break;
                                }

                                System.out.println("Pressione ENTER para manter cada valor atual.");
                                String nomeAtualizado = UtilForReading.lerTextoAtualizacao(sc,
                                        "Nome [Obrigatorio]", usuarioAtual.getNome(), false);
                                Date dataNascimentoAtualizada = UtilForReading.lerDataAtualizacao(sc,
                                        "Data de nascimento (AAAA-MM-DD) [Opcional]",
                                        usuarioAtual.getData_nascimento());
                                String[] emailsAtualizados = UtilForReading.lerListaAtualizacao(sc,
                                        "Emails [Opcional]", usuarioAtual.getEmail());
                                String[] telefonesAtualizados = UtilForReading.lerListaAtualizacao(sc,
                                        "Telefones [Opcional]", usuarioAtual.getTelefone());
                                String loginAtualizado = UtilForReading.lerTextoAtualizacao(sc,
                                        "Login [Opcional]", usuarioAtual.getLogin(), true);
                                String senhaAtualizada = UtilForReading.lerTextoAtualizacao(sc,
                                        "Senha [Opcional]", usuarioAtual.getSenha(), true);

                                Usuario user_atualizado = new Usuario(
                                        cpfAtualizacao,
                                        nomeAtualizado,
                                        dataNascimentoAtualizada,
                                        emailsAtualizados,
                                        telefonesAtualizados,
                                        loginAtualizado,
                                        senhaAtualizada);
                                userDao.update(user_atualizado);
                                System.out.println("Solicitacao de atualizacao do usuario concluida.");
                                break;
                            case 2:
                                System.out.print("mat_professor do Professor a atualizar: ");
                                String matriculaProfessorAtualizar = sc.nextLine().trim();

                                Professor professorAtual = null;
                                for (Professor professor : profDao.getProfessores()) {
                                    if (professor.getMat_professor().equals(matriculaProfessorAtualizar)) {
                                        professorAtual = professor;
                                        break;
                                    }
                                }
                                if (professorAtual == null) {
                                    System.out.println("Nenhum Professor encontrado com essa matricula.");
                                    break;
                                }

                                System.out.println("ENTER mantem o valor atual; NULL limpa um campo opcional.");
                                BigDecimal cpfProfessorAtualizado = UtilForReading.lerBigDecimalAtualizacao(sc,
                                        "CPF [Opcional]", professorAtual.getCpf());
                                String departamentoProfessorAtualizado = UtilForReading.lerTextoAtualizacao(sc,
                                        "Departamento [Opcional]", professorAtual.getDepartamento(), true);
                                String formacaoProfessorAtualizada = UtilForReading.lerTextoAtualizacao(sc,
                                        "Formacao [Opcional]", professorAtual.getFormacao(), true);
                                Date dataAdmissaoAtualizada = UtilForReading.lerDataAtualizacao(sc,
                                        "Data de admissao (AAAA-MM-DD) [Opcional]",
                                        professorAtual.getData_admissao());
                                String jornadaAtualizada = UtilForReading.lerTextoAtualizacao(sc,
                                        "Jornada (20h, 40h ou DE) [Opcional]",
                                        professorAtual.getTipo_jornada_trabalho(), true);
                                Double salarioAtualizado = UtilForReading.lerDoubleAtualizacao(sc,
                                        "Salario [Opcional]", professorAtual.getSalario());

                                Professor professorAtualizado = new Professor(
                                        professorAtual.getMat_professor(),
                                        cpfProfessorAtualizado,
                                        departamentoProfessorAtualizado,
                                        formacaoProfessorAtualizada,
                                        dataAdmissaoAtualizada,
                                        jornadaAtualizada,
                                        salarioAtualizado);
                                profDao.update(professorAtualizado);
                                System.out.println("Solicitacao de atualizacao do Professor concluida.");
                                break;
                            case 3:
                                System.out.print("id_turma da Turma a atualizar: ");
                                Integer idTurmaAtualizar = Integer.valueOf(sc.nextLine());

                                Turma turmaAtual = null;
                                for (Turma turma : turmaDao.getTurmas()) {
                                    if (turma.getId_turma().equals(idTurmaAtualizar)) {
                                        turmaAtual = turma;
                                        break;
                                    }
                                }
                                if (turmaAtual == null) {
                                    System.out.println("Nenhuma Turma encontrada com esse id_turma.");
                                    break;
                                }

                                System.out.println("ENTER mantem o valor atual; NULL limpa um campo opcional.");
                                String codigoDisciplinaAtualizado = UtilForReading.lerTextoAtualizacao(sc,
                                        "cod_disc [Obrigatorio; deve existir na tabela disciplina]",
                                        turmaAtual.getCod_disc(), false);
                                Integer numeroTurmaAtualizado = UtilForReading.lerIntegerAtualizacao(sc,
                                        "numero [Opcional]", turmaAtual.getNumero());
                                Short anoTurmaAtualizado = UtilForReading.lerShortAtualizacao(sc,
                                        "ano [Opcional]", turmaAtual.getAno());
                                Short semestreTurmaAtualizado = UtilForReading.lerShortAtualizacao(sc,
                                        "semestre [Opcional]", turmaAtual.getSemestre());

                                Turma turmaAtualizada = new Turma(
                                        turmaAtual.getId_turma(),
                                        codigoDisciplinaAtualizado,
                                        numeroTurmaAtualizado,
                                        anoTurmaAtualizado,
                                        semestreTurmaAtualizado);
                                turmaDao.update(turmaAtualizada);
                                System.out.println("Solicitacao de atualizacao da Turma concluida.");
                                break;
                            case 4:
                                System.out.println("Informe a chave atual da associacao Leciona.");
                                System.out.print("id_turma atual [Obrigatorio]: ");
                                Integer idTurmaLecionaAntigo = Integer.valueOf(sc.nextLine());
                                System.out.print("mat_professor atual [Obrigatorio]: ");
                                String matriculaLecionaAntiga = sc.nextLine().trim();

                                Leciona lecionaAtual = null;
                                for (Leciona leciona : lecionaDao.getLecionas()) {
                                    if (leciona.getId_turma().equals(idTurmaLecionaAntigo)
                                            && leciona.getMat_professor().equals(matriculaLecionaAntiga)) {
                                        lecionaAtual = leciona;
                                        break;
                                    }
                                }
                                if (lecionaAtual == null) {
                                    System.out.println("Nenhuma associacao Leciona encontrada com essa chave.");
                                    break;
                                }

                                System.out.println("ENTER mantem o valor atual.");
                                Integer idTurmaLecionaNovo = UtilForReading.lerIntegerAtualizacaoObrigatoria(sc,
                                        "Novo id_turma [Obrigatorio; deve existir na tabela turma]",
                                        lecionaAtual.getId_turma());
                                String matriculaLecionaNova = UtilForReading.lerTextoAtualizacao(sc,
                                        "Nova mat_professor [Obrigatorio; deve existir na tabela professor]",
                                        lecionaAtual.getMat_professor(), false);

                                Leciona lecionaNova = new Leciona(idTurmaLecionaNovo, matriculaLecionaNova);
                                lecionaDao.update(lecionaAtual, lecionaNova);
                                System.out.println("Solicitacao de atualizacao de Leciona concluida.");
                                break;
                            case 5:
                                System.out.println("Voltando para a tela inicial.");
                                break;
                            default:
                                System.out.println("Opcao de atualização invalida.");
                                break;
                        }
                        break;
                    case 3:
                        System.out.print("Interface de Deleção\n");
                        System.out.print("1- Deletar Usuario\n 2- Deletar Professor\n 3- Deletar Turma\n"
                                + " 4- Deletar Leciona\n 5- Voltar para tela inicial\n");
                        int op3 = Integer.parseInt(sc.nextLine());

                        switch (op3) {
                            case 1:
                                System.out.println("Informe o CPF do Usuario que deseja deletar.");
                                System.out.print("CPF [Obrigatorio]: ");
                                BigDecimal cpfAtualizacao = new BigDecimal(sc.nextLine());

                                Usuario usuarioAserDeletado = null;
                                for (Usuario usuario : userDao.getUsuarios()) {
                                    if (usuario.getCpf().compareTo(cpfAtualizacao) == 0) {
                                        usuarioAserDeletado = usuario;
                                        break;
                                    }
                                }

                                if (usuarioAserDeletado == null) {
                                    System.out.println("Nenhum Usuario encontrado com esse CPF.");
                                    break;
                                }

                                userDao.delete(usuarioAserDeletado.getCpf());
                                System.out.println("Solicitacao de deleção do usuario concluida.");
                                break;
                            case 2:
                                System.out.print("mat_professor do Professor a deletar: ");
                                String matriculaProfessorADeletar = sc.nextLine().trim();

                                Professor professorAserDeletado = null;
                                for (Professor professor : profDao.getProfessores()) {
                                    if (professor.getMat_professor().equals(matriculaProfessorADeletar)) {
                                        professorAserDeletado = professor;
                                        break;
                                    }
                                }
                                if (professorAserDeletado == null) {
                                    System.out.println("Nenhum Professor encontrado com essa matricula.");
                                    break;
                                }

                                profDao.delete(professorAserDeletado.getMat_professor());
                                System.out.println("Solicitacao de deleção do Professor concluida.");
                                break;
                            case 3:
                                System.out.print("id_turma da Turma a deletar: ");
                                Integer idTurmaADeletar = Integer.valueOf(sc.nextLine());

                                Turma turmaAserDeletada = null;
                                for (Turma turma : turmaDao.getTurmas()) {
                                    if (turma.getId_turma().equals(idTurmaADeletar)) {
                                        turmaAserDeletada = turma;
                                        break;
                                    }
                                }
                                if (turmaAserDeletada == null) {
                                    System.out.println("Nenhuma Turma encontrada com esse id_turma.");
                                    break;
                                }

                                turmaDao.delete(turmaAserDeletada.getId_turma());
                                System.out.println("Solicitacao de deleção da Turma concluida.");
                                break;
                            case 4:
                                System.out.println("Informe a chave atual da associacao Leciona.");
                                System.out.print("id_turma atual [Obrigatorio]: ");
                                Integer idTurmaAserDeletado = Integer.valueOf(sc.nextLine());
                                System.out.print("mat_professor atual [Obrigatorio]: ");
                                String matriculaLecionaAserDeletada = sc.nextLine().trim();

                                Leciona lecionaAserDeletada = null;
                                for (Leciona leciona : lecionaDao.getLecionas()) {
                                    if (leciona.getId_turma().equals(idTurmaAserDeletado)
                                            && leciona.getMat_professor().equals(matriculaLecionaAserDeletada)) {
                                        lecionaAserDeletada = leciona;
                                        break;
                                    }
                                }
                                if (lecionaAserDeletada == null) {
                                    System.out.println("Nenhuma associacao Leciona encontrada com essa chave.");
                                    break;
                                }

                                lecionaDao.delete(lecionaAserDeletada);
                                System.out.println("Solicitacao de deleção de Leciona concluida.");
                                break;
                            case 5:
                                System.out.println("Voltando para a tela inicial.");
                                break;
                            default:
                                System.out.println("Opcao de deleção invalida.");
                                break;
                        }
                        break;
                    case 4:
                        UtilForVisual visual = new UtilForVisual();
                        System.out.print("Interface de Visualização\n");
                        System.out.print("1- Visualizar Usuarios\n 2- Visualizar Professores\n 3- Visualizar Turmas\n"
                                + " 4- Visualizar Lecionas\n 5- Voltar para tela inicial\n");
                        int op4 = Integer.parseInt(sc.nextLine());

                        switch (op4) {
                            case 1:
                                visual.vehUsuarios();
                                break;
                            case 2:
                                visual.vehProfessores();
                                break;
                            case 3:
                                visual.vehTurmas();
                                break;
                            case 4:
                               visual.vehLecionas();
                               break;
                            case 5:
                                System.out.println("Voltando para a tela inicial.");
                                break;
                            default:
                                System.out.println("Opcao de deleção invalida.");
                                break;
                        }
                        break;
                    case 5:
                        System.out.println("Encerrando...");
                        liga = false;
                        break;
                    default:
                        System.out.println("Opcao invalida ou ainda nao implementada.");
                        break;
                }
            }
        }
    }
}
