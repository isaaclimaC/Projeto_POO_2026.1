package service;

import model.Cargo;
import repository.CargoRepository;
import java.util.List;


public class CargoService {
    private CargoRepository cargoRepository = new CargoRepository();

    
    public void cadastrarCargo(Cargo cargo) {
        if (cargoRepository.buscarPorNome(cargo.getNome()) != null) {
            System.out.println("Erro: Cargo '" + cargo.getNome() + "' já cadastrado.");
            return;
        }
        cargoRepository.adicionar(cargo);
        System.out.println("Cargo cadastrado: " + cargo.getNome());
    }

    
    public List<Cargo> listarCargos() {
        return cargoRepository.listarTodos();
    }

    
    public Cargo buscarPorId(int id) {
        return cargoRepository.buscarPorId(id);
    }

    
    public void atualizarCargo(int id, String novoNome, double novoSalario) {
        if (cargoRepository.atualizar(id, novoNome, novoSalario)) {
            System.out.println("Cargo atualizado com sucesso!");
        } else {
            System.out.println("Cargo não encontrado.");
        }
    }

    
    public void deletarCargo(int id) {
        if (cargoRepository.deletar(id)) {
            System.out.println("Cargo removido com sucesso.");
        } else {
            System.out.println("Cargo não encontrado.");
        }
    }

    public CargoRepository getRepository() {
        return cargoRepository;
    }
}
