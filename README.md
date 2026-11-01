Como compilar e rodar essa bagaça

1- Testando a Conexao
    1.1 - compilando: javac -d bin src/factory/ConexaoBanco.java
    1.2 - rodando: java -cp "bin:lib/postgresql-42.7.14.jar" factory.ConexaoBanco

2 - Rodando a Interface
    2.1 - compilando: javac -d bin -cp "lib/postgresql-42.7.14.jar"   src/models/Usuario.java   src/dao/UsuarioDao.java src/models/Professor.java  src/dao/ProfessorDao.java  src/models/Turma.java src/dao/TurmaDao.java src/models/Leciona.java src/dao/LecionaDao.java  src/factory/ConexaoBanco.java src/util/UtilForReading.java src/util/UtilForVisual.java  src/aplication/Mainv2.java
    2.2 - rodando: java -cp "bin:lib/postgresql-42.7.14.jar" aplication.Mainv2