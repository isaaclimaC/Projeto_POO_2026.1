package controller;

import model.Funcionario;
import model.FolhadePagamento;
import service.FolhaPagamentoService;
import service.PresencaService;
import java.util.List;


public class FolhaPagamentoController {
    private FolhaPagamentoService folhaPagamentoService;

    public FolhaPagamentoController(PresencaService presencaService) {
        this.folhaPagamentoService = new FolhaPagamentoService(presencaService);
    }

    
    public FolhadePagamento gerarFolha(Funcionario funcionario, int mes, int ano) {
        return folhaPagamentoService.gerarFolha(funcionario, mes, ano);
    }

    
    public List<FolhadePagamento> listarFolhas() {
        return folhaPagamentoService.listarFolhas();
    }

    
    public List<FolhadePagamento> listarPorFuncionario(int funcionarioId) {
        return folhaPagamentoService.listarPorFuncionario(funcionarioId);
    }

    
    public FolhadePagamento buscarPorId(int id) {
        return folhaPagamentoService.buscarPorId(id);
    }

    
    public void deletarFolha(int id) {
        folhaPagamentoService.deletarFolha(id);
    }

    public FolhaPagamentoService getService() {
        return folhaPagamentoService;
    }
}
