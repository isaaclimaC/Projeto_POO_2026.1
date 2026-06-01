package controller;

import model.Cargo;
import service.CargoService;
import java.util.List;


public class CargoController {
    private CargoService cargoService = new CargoService();

    
    public void cadastrarCargo(Cargo cargo) {
        cargoService.cadastrarCargo(cargo);
    }

    
    public List<Cargo> listarCargos() {
        return cargoService.listarCargos();
    }

    
    public Cargo buscarPorId(int id) {
        return cargoService.buscarPorId(id);
    }

    
    public void atualizarCargo(int id, String novoNome, double novoSalario) {
        cargoService.atualizarCargo(id, novoNome, novoSalario);
    }

    
    public void deletarCargo(int id) {
        cargoService.deletarCargo(id);
    }

    public CargoService getService() {
        return cargoService;
    }
}
