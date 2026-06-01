package model;


public class Cargo {
    private int id;
    private String nome;
    private double salarioBase;

    
    public Cargo() {
    }

    
    public Cargo(int id, String nome, double salarioBase) {
        this.id = id;
        this.nome = nome;
        this.salarioBase = salarioBase;
    }

    
    @Override
    public String toString() {
        return "Cargo{id=" + id + ", nome='" + nome + "', salarioBase=R$ " + String.format("%.2f", salarioBase) + "}";
    }

    
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public double getSalarioBase() { return salarioBase; }
    public void setSalarioBase(double salarioBase) { this.salarioBase = salarioBase; }
}
