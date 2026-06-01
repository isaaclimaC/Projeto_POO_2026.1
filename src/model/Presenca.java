package model;

import java.time.LocalDate;
import java.time.LocalTime;

public class Presenca {
    private int id;
    private Funcionario funcionario;
    private LocalDate data;
    private LocalTime horaEntrada;
    private LocalTime horaSaida;
    private boolean falta;

    public Presenca() {
    }

    
    public Presenca(int id, Funcionario funcionario, LocalDate data, boolean falta) {
        this.id = id;
        this.funcionario = funcionario;
        this.data = data;
        this.falta = falta;
    }

    
    public Presenca(int id, Funcionario funcionario, LocalDate data, LocalTime horaEntrada, LocalTime horaSaida) {
        this.id = id;
        this.funcionario = funcionario;
        this.data = data;
        this.horaEntrada = horaEntrada;
        this.horaSaida = horaSaida;
        this.falta = false;
    }

    
    public double getHorasTrabalhadas() {
        if (horaEntrada == null || horaSaida == null) return 0;
        int minEntrada = horaEntrada.getHour() * 60 + horaEntrada.getMinute();
        int minSaida = horaSaida.getHour() * 60 + horaSaida.getMinute();
        return (minSaida - minEntrada) / 60.0;
    }

    
    public double getHorasExtras() {
        double trabalhadas = getHorasTrabalhadas();
        if (trabalhadas > 8.0) {
            return trabalhadas - 8.0;
        }
        return 0.0;
    }

    @Override
    public String toString() {
        if (falta) {
            return "ID: " + id + " | " + funcionario.getNome() + " | " + data + " | FALTA";
        }
        return "ID: " + id + " | " + funcionario.getNome() + " | " + data
                + " | Entrada: " + horaEntrada
                + " | Saida: " + (horaSaida != null ? horaSaida : "---")
                + " | Horas: " + String.format("%.1f", getHorasTrabalhadas());
    }

    
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public Funcionario getFuncionario() { return funcionario; }
    public void setFuncionario(Funcionario funcionario) { this.funcionario = funcionario; }

    public LocalDate getData() { return data; }
    public void setData(LocalDate data) { this.data = data; }

    public LocalTime getHoraEntrada() { return horaEntrada; }
    public void setHoraEntrada(LocalTime horaEntrada) { this.horaEntrada = horaEntrada; }

    public LocalTime getHoraSaida() { return horaSaida; }
    public void setHoraSaida(LocalTime horaSaida) { this.horaSaida = horaSaida; }

    public boolean isFalta() { return falta; }
    public void setFalta(boolean falta) { this.falta = falta; }
}