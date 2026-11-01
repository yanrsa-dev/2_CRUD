package models;

public class Leciona {
    private Integer id_turma;
    private String mat_professor;

    public Leciona() {
    }

    public Leciona(Integer id_turma, String mat_professor) {
        this.id_turma = id_turma;
        this.mat_professor = mat_professor;
    }

    public Integer getId_turma() {
        return id_turma;
    }

    public void setId_turma(Integer id_turma) {
        this.id_turma = id_turma;
    }

    public String getMat_professor() {
        return mat_professor;
    }

    public void setMat_professor(String mat_professor) {
        this.mat_professor = mat_professor;
    }
}

/*
CREATE TABLE universidade.leciona(
    id_turma INT NOT NULL,
    mat_professor universidade.matricula NOT NULL,
    CONSTRAINT pk_leciona PRIMARY KEY (id_turma, mat_professor),
    CONSTRAINT fk_turma FOREIGN KEY (id_turma) REFERENCES universidade.turma(id_turma)
        ON DELETE CASCADE ON UPDATE CASCADE,
    CONSTRAINT fk_professor FOREIGN KEY (mat_professor) REFERENCES universidade.professor(mat_professor)
        ON DELETE CASCADE ON UPDATE CASCADE
);
*/
