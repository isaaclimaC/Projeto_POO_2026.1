package service;

import model.Funcionario;
import repository.FuncionarioRepository;
import java.util.List;

public class FuncionarioService {
    private FuncionarioRepository funcionarioRepository = new FuncionarioRepository();

    public void cadastrarFuncionario(Funcionario funcionario) {
        if (funcionarioRepository.buscarPorCpf(funcionario.getCpf()) != null) {
            System.out.println("Erro: CPF '" + funcionario.getCpf() + "' já cadastrado.");
            return;
        }
        funcionarioRepository.adicionar(funcionario);
        System.out.println("Funcionário cadastrado: " + funcionario.getNome());
    }

    public List<Funcionario> listarFuncionarios() {
        return funcionarioRepository.listarTodos();
    }

    public Funcionario buscarPorId(int id) {
        return funcionarioRepository.buscarPorId(id);
    }

    public Funcionario buscarPorNome(String nome) {
        return funcionarioRepository.buscarPorNome(nome);
    }

    public Funcionario buscarPorUsername(String username) {
        return funcionarioRepository.buscarPorUsername(username);
    }

    public void atualizarFuncionario(int id, String novoNome, int novaIdade) {
        if (funcionarioRepository.atualizar(id, novoNome, novaIdade)) {
            System.out.println("Atualizado com sucesso!");
        } else {
            System.out.println("Funcionário não encontrado.");
        }
    }

    public void deletarFuncionario(int id) {
        if (funcionarioRepository.deletar(id)) {
            System.out.println("Deletado com sucesso!");
        } else {
            System.out.println("Funcionário não encontrado.");
        }
    }

    public FuncionarioRepository getRepository() {
        return funcionarioRepository;
    }
}