package model;

import model.interfaces.Folha;
import java.time.LocalDate;

public class FolhadePagamento implements Folha {
    private int id;
    private Funcionario funcionario;
    private LocalDate dataEmissao;
    private String mesReferencia;

    private double salarioBruto;
    private int totalFaltas;
    private double totalHorasExtras;

    private double descontoInss;
    private double descontoIr;
    private double descontoFaltas;
    private double acrescimoHorasExtras;

    private double salarioLiquido;

    public FolhadePagamento() {
    }

    public FolhadePagamento(int id, Funcionario funcionario, String mesReferencia,
                             int totalFaltas, double totalHorasExtras) {
        this.id = id;
        this.funcionario = funcionario;
        this.mesReferencia = mesReferencia;
        this.dataEmissao = LocalDate.now();
        this.totalFaltas = totalFaltas;
        this.totalHorasExtras = totalHorasExtras;
        calcSalario();
    }

    @Override
    public void calcSalario() {
        if (funcionario == null) return;

        salarioBruto = funcionario.getSalarioBase();

        
        descontoInss = salarioBruto * 0.15;

        
        if (salarioBruto <= 900.00) {
            descontoIr = 0.0;
        } else if (salarioBruto <= 1500.00) {
            descontoIr = salarioBruto * 0.05;
        } else if (salarioBruto <= 2500.00) {
            descontoIr = salarioBruto * 0.10;
        } else {
            descontoIr = salarioBruto * 0.20;
        }

        
        double valorDiario = salarioBruto / 30.0;
        descontoFaltas = valorDiario * totalFaltas;

        
        double valorHora = salarioBruto / 220.0;
        acrescimoHorasExtras = valorHora * 1.5 * totalHorasExtras;

        salarioLiquido = salarioBruto - descontoInss - descontoIr - descontoFaltas + acrescimoHorasExtras;
    }

    
    public void exibirContracheque() {
        System.out.println("\n======== CONTRACHEQUE ========");
        System.out.println("Funcionario: " + funcionario.getNome());
        System.out.println("Cargo: " + (funcionario.getCargo() != null ? funcionario.getCargo().getNome() : "N/A"));
        System.out.println("Mes: " + mesReferencia);
        System.out.println("Data emissao: " + dataEmissao);
        System.out.println("------------------------------");
        System.out.println("Salario Bruto: R$" + String.format("%.2f", salarioBruto));
        System.out.println("INSS (15%): -R$" + String.format("%.2f", descontoInss));
        System.out.println("IR: -R$" + String.format("%.2f", descontoIr));
        System.out.println("Faltas (" + totalFaltas + "): -R$" + String.format("%.2f", descontoFaltas));
        System.out.println("Horas extras: +R$" + String.format("%.2f", acrescimoHorasExtras));
        System.out.println("------------------------------");
        System.out.println("SALARIO LIQUIDO: R$" + String.format("%.2f", salarioLiquido));
        System.out.println("==============================");
    }

    @Override
    public String toString() {
        return "Folha ID:" + id + " | " + funcionario.getNome() + " | " + mesReferencia
                + " | Liquido: R$" + String.format("%.2f", salarioLiquido);
    }

    
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public Funcionario getFuncionario() { return funcionario; }
    public void setFuncionario(Funcionario funcionario) { this.funcionario = funcionario; }

    public LocalDate getDataEmissao() { return dataEmissao; }
    public String getMesReferencia() { return mesReferencia; }
    public void setMesReferencia(String mesReferencia) { this.mesReferencia = mesReferencia; }

    public double getSalarioBruto() { return salarioBruto; }
    public int getTotalFaltas() { return totalFaltas; }
    public void setTotalFaltas(int totalFaltas) { this.totalFaltas = totalFaltas; }

    public double getTotalHorasExtras() { return totalHorasExtras; }
    public void setTotalHorasExtras(double totalHorasExtras) { this.totalHorasExtras = totalHorasExtras; }

    public double getDescontoInss() { return descontoInss; }
    public double getDescontoIr() { return descontoIr; }
    public double getDescontoFaltas() { return descontoFaltas; }
    public double getAcrescimoHorasExtras() { return acrescimoHorasExtras; }
    public double getSalarioLiquido() { return salarioLiquido; }
}
