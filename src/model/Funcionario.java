package model;

import java.time.LocalDate;

public class Funcionario extends Usuario {
    private int id;
    private String cpf;
    private Cargo cargo;
    private LocalDate dataAdmissao;

    public Funcionario() {
    }

    public Funcionario(int id, String nome, int idade, String cpf, Cargo cargo, LocalDate dataAdmissao,
                       String username, String senha, enums.NivelAcesso nivelAcesso) {
        super(nome, idade, username, senha, nivelAcesso);
        this.id = id;
        this.cpf = cpf;
        this.cargo = cargo;
        this.dataAdmissao = dataAdmissao;
    }

    @Override
    public String toString() {
        return "ID: " + id + " | " + getNome() + " | CPF: " + cpf
                + " | Cargo: " + (cargo != null ? cargo.getNome() : "N/A")
                + " | Salario: R$" + getSalarioBase()
                + " | Admissao: " + dataAdmissao;
    }

    public double getSalarioBase() {
        if (cargo != null) {
            return cargo.getSalarioBase();
        }
        return 0.0;
    }

    
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getCpf() { return cpf; }
    public void setCpf(String cpf) { this.cpf = cpf; }

    public Cargo getCargo() { return cargo; }
    public void setCargo(Cargo cargo) { this.cargo = cargo; }

    public LocalDate getDataAdmissao() { return dataAdmissao; }
    public void setDataAdmissao(LocalDate dataAdmissao) { this.dataAdmissao = dataAdmissao; }
}
