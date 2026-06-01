package model;

import enums.NivelAcesso;


public class Usuario {
    protected String nome;
    protected int idade;

    private String username;
    private String senha;
    private NivelAcesso nivelAcesso;

    
    public Usuario() {
    }

    
    public Usuario(String nome) {
        this.nome = nome;
    }

    
    public Usuario(String nome, int idade, String username, String senha, NivelAcesso nivelAcesso) {
        this.nome = nome;
        this.idade = idade;
        this.username = username;
        this.senha = senha;
        this.nivelAcesso = nivelAcesso;
    }

    
    @Override
    public String toString() {
        return "Nome: " + nome + ", Idade: " + idade + ", Username: " + username + ", Nível: " + nivelAcesso;
    }

    
    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public int getIdade() { return idade; }
    public void setIdade(int idade) { this.idade = idade; }

    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }

    public String getSenha() { return senha; }
    public void setSenha(String senha) { this.senha = senha; }

    public NivelAcesso getNivelAcesso() { return nivelAcesso; }
    public void setNivelAcesso(NivelAcesso nivelAcesso) { this.nivelAcesso = nivelAcesso; }
}