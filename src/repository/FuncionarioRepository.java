package repository;

import model.Funcionario;
import java.util.ArrayList;
import java.util.List;


public class FuncionarioRepository {
    private List<Funcionario> funcionarios = new ArrayList<>();
    private int proximoId = 1;

    
    public void adicionar(Funcionario funcionario) {
        funcionario.setId(proximoId++);
        funcionarios.add(funcionario);
    }

    
    public List<Funcionario> listarTodos() {
        return funcionarios;
    }

    
    public Funcionario buscarPorId(int id) {
        for (Funcionario f : funcionarios) {
            if (f.getId() == id) return f;
        }
        return null;
    }

    
    public Funcionario buscarPorNome(String nome) {
        for (Funcionario f : funcionarios) {
            if (f.getNome().equalsIgnoreCase(nome)) return f;
        }
        return null;
    }

    
    public Funcionario buscarPorCpf(String cpf) {
        for (Funcionario f : funcionarios) {
            if (f.getCpf().equals(cpf)) return f;
        }
        return null;
    }

    
    public Funcionario buscarPorUsername(String username) {
        for (Funcionario f : funcionarios) {
            if (f.getUsername() != null && f.getUsername().equalsIgnoreCase(username)) return f;
        }
        return null;
    }

    
    public boolean atualizar(int id, String novoNome, int novaIdade) {
        for (Funcionario f : funcionarios) {
            if (f.getId() == id) {
                f.setNome(novoNome);
                f.setIdade(novaIdade);
                return true;
            }
        }
        return false;
    }

    
    public boolean deletar(int id) {
        for (int i = 0; i < funcionarios.size(); i++) {
            if (funcionarios.get(i).getId() == id) {
                funcionarios.remove(i);
                return true;
            }
        }
        return false;
    }
}
