package models;

import java.math.BigDecimal;
import java.sql.Date;

public class Usuario {
    private BigDecimal cpf;
    private String nome;
    private Date data_nascimento;
    private String[] email;
    private String[] telefone;
    private String login;
    private String senha;

    public Usuario() {
    }

    public Usuario(BigDecimal cpf, String nome, Date data_nascimento, String[] email,
            String[] telefone, String login, String senha) {
        this.cpf = cpf;
        this.nome = nome;
        this.data_nascimento = data_nascimento;
        this.email = email;
        this.telefone = telefone;
        this.login = login;
        this.senha = senha;
    }

    public BigDecimal getCpf() {
        return cpf;
    }

    public void setCpf(BigDecimal cpf) {
        this.cpf = cpf;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public Date getData_nascimento() {
        return data_nascimento;
    }

    public void setData_nascimento(Date data_nascimento) {
        this.data_nascimento = data_nascimento;
    }

    public String[] getEmail() {
        return email;
    }

    public void setEmail(String[] email) {
        this.email = email;
    }

    public String[] getTelefone() {
        return telefone;
    }

    public void setTelefone(String[] telefone) {
        this.telefone = telefone;
    }

    public String getLogin() {
        return login;
    }

    public void setLogin(String login) {
        this.login = login;
    }

    public String getSenha() {
        return senha;
    }

    public void setSenha(String senha) {
        this.senha = senha;
    }
}

/*CREATE TABLE universidade.usuario(
	cpf universidade.tipo_cpf,
	nome	VARCHAR(100) NOT NULL,
	data_nascimento DATE,
	email VARCHAR[],
	telefone VARCHAR[],
	login VARCHAR(45) UNIQUE,
	senha VARCHAR(32),
	CONSTRAINT pk_usuario PRIMARY KEY (cpf)
); */