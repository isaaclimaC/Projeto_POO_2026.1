package repository;

import model.Cargo;
import java.util.ArrayList;
import java.util.List;


public class CargoRepository {
    private List<Cargo> cargos = new ArrayList<>();
    private int proximoId = 1;

    
    public void adicionar(Cargo cargo) {
        cargo.setId(proximoId++);
        cargos.add(cargo);
    }

    
    public List<Cargo> listarTodos() {
        return cargos;
    }

    
    public Cargo buscarPorId(int id) {
        for (Cargo c : cargos) {
            if (c.getId() == id) return c;
        }
        return null;
    }

    
    public Cargo buscarPorNome(String nome) {
        for (Cargo c : cargos) {
            if (c.getNome().equalsIgnoreCase(nome)) return c;
        }
        return null;
    }

    
    public boolean atualizar(int id, String novoNome, double novoSalario) {
        for (Cargo c : cargos) {
            if (c.getId() == id) {
                c.setNome(novoNome);
                c.setSalarioBase(novoSalario);
                return true;
            }
        }
        return false;
    }

    
    public boolean deletar(int id) {
        for (int i = 0; i < cargos.size(); i++) {
            if (cargos.get(i).getId() == id) {
                cargos.remove(i);
                return true;
            }
        }
        return false;
    }
}
