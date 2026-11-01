package models;

import java.math.BigDecimal;
import java.sql.Date;

public class Professor {
    private String mat_professor;
    private BigDecimal cpf;
    private String departamento;
    private String formacao;
    private Date data_admissao;
    private String tipo_jornada_trabalho;
    private Double salario;

    public Professor() {
    }

    public Professor(String mat_professor, BigDecimal cpf, String departamento, String formacao,
            Date data_admissao, String tipo_jornada_trabalho, Double salario) {
        this.mat_professor = mat_professor;
        this.cpf = cpf;
        this.departamento = departamento;
        this.formacao = formacao;
        this.data_admissao = data_admissao;
        this.tipo_jornada_trabalho = tipo_jornada_trabalho;
        this.salario = salario;
    }

    public String getMat_professor() {
        return mat_professor;
    }

    public void setMat_professor(String mat_professor) {
        this.mat_professor = mat_professor;
    }

    public BigDecimal getCpf() {
        return cpf;
    }

    public void setCpf(BigDecimal cpf) {
        this.cpf = cpf;
    }

    public String getDepartamento() {
        return departamento;
    }

    public void setDepartamento(String departamento) {
        this.departamento = departamento;
    }

    public String getFormacao() {
        return formacao;
    }

    public void setFormacao(String formacao) {
        this.formacao = formacao;
    }

    public Date getData_admissao() {
        return data_admissao;
    }

    public void setData_admissao(Date data_admissao) {
        this.data_admissao = data_admissao;
    }

    public String getTipo_jornada_trabalho() {
        return tipo_jornada_trabalho;
    }

    public void setTipo_jornada_trabalho(String tipo_jornada_trabalho) {
        this.tipo_jornada_trabalho = tipo_jornada_trabalho;
    }

    public Double getSalario() {
        return salario;
    }

    public void setSalario(Double salario) {
        this.salario = salario;
    }
}

/*
CREATE TYPE universidade.tipo_jornada AS ENUM ('20h', '40h', 'DE');
CREATE TYPE universidade.tipo_formacao AS ENUM ('Graduação', 'Especialização', 'Mestrado', 'Doutorado');

CREATE TABLE universidade.professor(
    mat_professor universidade.matricula,
    cpf universidade.tipo_cpf UNIQUE,
    departamento VARCHAR(5),
    formacao universidade.tipo_formacao,
    data_admissao DATE,
    tipo_jornada_trabalho universidade.tipo_jornada,
    salario FLOAT,
    CONSTRAINT pk_professor PRIMARY KEY(mat_professor),
    CONSTRAINT fk_usuario FOREIGN KEY (cpf) REFERENCES universidade.usuario(cpf)
    ON DELETE SET NULL ON UPDATE CASCADE
);
*/
