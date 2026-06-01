package controller;

import model.Funcionario;
import service.FuncionarioService;
import java.util.List;


public class FuncionarioController {
    private FuncionarioService funcionarioService = new FuncionarioService();

    
    public void cadastrarFuncionario(Funcionario funcionario) {
        funcionarioService.cadastrarFuncionario(funcionario);
    }

    
    public List<Funcionario> listarFuncionarios() {
        return funcionarioService.listarFuncionarios();
    }

    
    public Funcionario buscarPorId(int id) {
        return funcionarioService.buscarPorId(id);
    }

    
    public Funcionario buscarPorNome(String nome) {
        return funcionarioService.buscarPorNome(nome);
    }

    
    public Funcionario buscarPorUsername(String username) {
        return funcionarioService.buscarPorUsername(username);
    }

    
    public void atualizarFuncionario(int id, String novoNome, int novaIdade) {
        funcionarioService.atualizarFuncionario(id, novoNome, novaIdade);
    }

    
    public void deletarFuncionario(int id) {
        funcionarioService.deletarFuncionario(id);
    }

    public FuncionarioService getService() {
        return funcionarioService;
    }
}
