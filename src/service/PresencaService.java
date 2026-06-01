package service;

import model.Funcionario;
import model.Presenca;
import repository.PresencaRepository;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

public class PresencaService {
    private PresencaRepository presencaRepository = new PresencaRepository();

    
    public void registrarEntrada(Funcionario funcionario) {
        LocalDate hoje = LocalDate.now();
        Presenca presenca = new Presenca();
        presenca.setFuncionario(funcionario);
        presenca.setData(hoje);
        presenca.setHoraEntrada(LocalTime.now());
        presenca.setFalta(false);
        presencaRepository.adicionar(presenca);
        System.out.println("Entrada registrada: " + funcionario.getNome() + " as " + presenca.getHoraEntrada());
    }

    
    public void registrarSaida(Funcionario funcionario) {
        LocalDate hoje = LocalDate.now();
        Presenca presenca = presencaRepository.buscarPorFuncionarioEData(funcionario.getId(), hoje);
        if (presenca == null) {
            System.out.println("Nenhuma entrada registrada hoje para " + funcionario.getNome());
            return;
        }
        presenca.setHoraSaida(LocalTime.now());
        System.out.println("Saida registrada: " + funcionario.getNome() + " as " + presenca.getHoraSaida());
        System.out.println("Horas trabalhadas: " + String.format("%.1f", presenca.getHorasTrabalhadas()));
    }

    
    public void registrarFalta(Funcionario funcionario, LocalDate data) {
        Presenca falta = new Presenca(0, funcionario, data, true);
        presencaRepository.adicionar(falta);
        System.out.println("Falta registrada: " + funcionario.getNome() + " em " + data);
    }

    public List<Presenca> listarPresencas() {
        return presencaRepository.listarTodos();
    }

    public List<Presenca> listarPorFuncionario(int funcionarioId) {
        return presencaRepository.buscarPorFuncionario(funcionarioId);
    }

    public List<Presenca> buscarPorFuncionarioEMes(int funcionarioId, int mes, int ano) {
        return presencaRepository.buscarPorFuncionarioEMes(funcionarioId, mes, ano);
    }

    
    public int contarFaltas(int funcionarioId, int mes, int ano) {
        List<Presenca> lista = presencaRepository.buscarPorFuncionarioEMes(funcionarioId, mes, ano);
        int faltas = 0;
        for (Presenca p : lista) {
            if (p.isFalta()) faltas++;
        }
        return faltas;
    }

    
    public double contarHorasExtras(int funcionarioId, int mes, int ano) {
        List<Presenca> lista = presencaRepository.buscarPorFuncionarioEMes(funcionarioId, mes, ano);
        double total = 0;
        for (Presenca p : lista) {
            total += p.getHorasExtras();
        }
        return total;
    }

    public void deletarPresenca(int id) {
        if (presencaRepository.deletar(id)) {
            System.out.println("Registro removido.");
        } else {
            System.out.println("Registro nao encontrado.");
        }
    }

    public PresencaRepository getRepository() {
        return presencaRepository;
    }
}