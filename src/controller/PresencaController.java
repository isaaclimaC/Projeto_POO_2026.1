package controller;

import model.Funcionario;
import model.Presenca;
import service.PresencaService;
import java.time.LocalDate;
import java.util.List;


public class PresencaController {
    private PresencaService presencaService = new PresencaService();

    
    public void registrarEntrada(Funcionario funcionario) {
        presencaService.registrarEntrada(funcionario);
    }

    
    public void registrarSaida(Funcionario funcionario) {
        presencaService.registrarSaida(funcionario);
    }

    
    public void registrarFalta(Funcionario funcionario, LocalDate data) {
        presencaService.registrarFalta(funcionario, data);
    }

    
    public List<Presenca> listarPresencas() {
        return presencaService.listarPresencas();
    }

    
    public List<Presenca> listarPorFuncionario(int funcionarioId) {
        return presencaService.listarPorFuncionario(funcionarioId);
    }

    
    public void deletarPresenca(int id) {
        presencaService.deletarPresenca(id);
    }

    public PresencaService getService() {
        return presencaService;
    }
}
