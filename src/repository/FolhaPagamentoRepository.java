package repository;

import model.FolhadePagamento;
import java.util.ArrayList;
import java.util.List;


public class FolhaPagamentoRepository {
    private List<FolhadePagamento> folhas = new ArrayList<>();
    private int proximoId = 1;

    
    public void adicionar(FolhadePagamento folha) {
        folha.setId(proximoId++);
        folhas.add(folha);
    }

    
    public List<FolhadePagamento> listarTodos() {
        return folhas;
    }

    
    public List<FolhadePagamento> buscarPorFuncionario(int funcionarioId) {
        List<FolhadePagamento> resultado = new ArrayList<>();
        for (FolhadePagamento f : folhas) {
            if (f.getFuncionario().getId() == funcionarioId) {
                resultado.add(f);
            }
        }
        return resultado;
    }

    
    public FolhadePagamento buscarPorFuncionarioEMes(int funcionarioId, String mesReferencia) {
        for (FolhadePagamento f : folhas) {
            if (f.getFuncionario().getId() == funcionarioId
                    && f.getMesReferencia().equals(mesReferencia)) {
                return f;
            }
        }
        return null;
    }

    
    public FolhadePagamento buscarPorId(int id) {
        for (FolhadePagamento f : folhas) {
            if (f.getId() == id) return f;
        }
        return null;
    }

    
    public boolean deletar(int id) {
        for (int i = 0; i < folhas.size(); i++) {
            if (folhas.get(i).getId() == id) {
                folhas.remove(i);
                return true;
            }
        }
        return false;
    }
}
