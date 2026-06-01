package service;

import model.Funcionario;
import model.FolhadePagamento;
import repository.FolhaPagamentoRepository;
import java.util.List;


public class FolhaPagamentoService {
    private FolhaPagamentoRepository folhaRepository = new FolhaPagamentoRepository();
    private PresencaService presencaService;

    public FolhaPagamentoService(PresencaService presencaService) {
        this.presencaService = presencaService;
    }

    
    public FolhadePagamento gerarFolha(Funcionario funcionario, int mes, int ano) {
        String mesReferencia = String.format("%02d/%04d", mes, ano);

        
        if (folhaRepository.buscarPorFuncionarioEMes(funcionario.getId(), mesReferencia) != null) {
            System.out.println("Aviso: Folha já gerada para " + funcionario.getNome() + " em " + mesReferencia);
            return folhaRepository.buscarPorFuncionarioEMes(funcionario.getId(), mesReferencia);
        }

        
        int totalFaltas = presencaService.contarFaltas(funcionario.getId(), mes, ano);
        double totalHorasExtras = presencaService.contarHorasExtras(funcionario.getId(), mes, ano);

        
        FolhadePagamento folha = new FolhadePagamento(0, funcionario, mesReferencia, totalFaltas, totalHorasExtras);
        folhaRepository.adicionar(folha);
        System.out.println("Folha gerada: " + funcionario.getNome() + " — " + mesReferencia);
        return folha;
    }

    
    public List<FolhadePagamento> listarFolhas() {
        return folhaRepository.listarTodos();
    }

    
    public List<FolhadePagamento> listarPorFuncionario(int funcionarioId) {
        return folhaRepository.buscarPorFuncionario(funcionarioId);
    }

    
    public FolhadePagamento buscarPorId(int id) {
        return folhaRepository.buscarPorId(id);
    }

    
    public void deletarFolha(int id) {
        if (folhaRepository.deletar(id)) {
            System.out.println("Folha removida com sucesso.");
        } else {
            System.out.println("Folha não encontrada.");
        }
    }

    public FolhaPagamentoRepository getRepository() {
        return folhaRepository;
    }
}
