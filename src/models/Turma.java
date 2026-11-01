package models;

public class Turma {
    private Integer id_turma;
    private String cod_disc;
    private Integer numero;
    private Short ano;
    private Short semestre;

    public Turma() {
    }

    public Turma(Integer id_turma, String cod_disc, Integer numero, Short ano, Short semestre) {
        this.id_turma = id_turma;
        this.cod_disc = cod_disc;
        this.numero = numero;
        this.ano = ano;
        this.semestre = semestre;
    }

    public Integer getId_turma() {
        return id_turma;
    }

    public void setId_turma(Integer id_turma) {
        this.id_turma = id_turma;
    }

    public String getCod_disc() {
        return cod_disc;
    }

    public void setCod_disc(String cod_disc) {
        this.cod_disc = cod_disc;
    }

    public Integer getNumero() {
        return numero;
    }

    public void setNumero(Integer numero) {
        this.numero = numero;
    }

    public Short getAno() {
        return ano;
    }

    public void setAno(Short ano) {
        this.ano = ano;
    }

    public Short getSemestre() {
        return semestre;
    }

    public void setSemestre(Short semestre) {
        this.semestre = semestre;
    }
}

/*
CREATE SEQUENCE universidade.seq_turma INCREMENT 1 START 1;

CREATE TABLE universidade.turma(
    id_turma INT DEFAULT nextval('universidade.seq_turma'),
    cod_disc VARCHAR(8) NOT NULL,
    numero INT,
    ano SMALLINT,
    semestre SMALLINT,
    CONSTRAINT pk_turma PRIMARY KEY(id_turma),
    CONSTRAINT uq_turma UNIQUE(cod_disc, numero, semestre, ano)
);
*/
