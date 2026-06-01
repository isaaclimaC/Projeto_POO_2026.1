package repository;

import model.Presenca;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;


public class PresencaRepository {
    private List<Presenca> presencas = new ArrayList<>();
    private int proximoId = 1;

    
    public void adicionar(Presenca presenca) {
        presenca.setId(proximoId++);
        presencas.add(presenca);
    }

    
    public List<Presenca> listarTodos() {
        return presencas;
    }

    
    public List<Presenca> buscarPorFuncionario(int funcionarioId) {
        List<Presenca> resultado = new ArrayList<>();
        for (Presenca p : presencas) {
            if (p.getFuncionario().getId() == funcionarioId) {
                resultado.add(p);
            }
        }
        return resultado;
    }

    
    public List<Presenca> buscarPorFuncionarioEMes(int funcionarioId, int mes, int ano) {
        List<Presenca> resultado = new ArrayList<>();
        for (Presenca p : presencas) {
            if (p.getFuncionario().getId() == funcionarioId
                    && p.getData().getMonthValue() == mes
                    && p.getData().getYear() == ano) {
                resultado.add(p);
            }
        }
        return resultado;
    }

    
    public Presenca buscarPorFuncionarioEData(int funcionarioId, LocalDate data) {
        for (Presenca p : presencas) {
            if (p.getFuncionario().getId() == funcionarioId && p.getData().equals(data)) {
                return p;
            }
        }
        return null;
    }

    
    public boolean deletar(int id) {
        for (int i = 0; i < presencas.size(); i++) {
            if (presencas.get(i).getId() == id) {
                presencas.remove(i);
                return true;
            }
        }
        return false;
    }
}
