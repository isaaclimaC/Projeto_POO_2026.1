import controller.*;
import model.*;
import enums.NivelAcesso;

import java.time.LocalDate;
import java.util.List;
import java.util.Scanner;

public class Main {

        
        static UsuarioController usuarioController = new UsuarioController();
        static CargoController cargoController = new CargoController();
        static FuncionarioController funcController = new FuncionarioController();
        static PresencaController presencaController = new PresencaController();
        static FolhaPagamentoController folhaController = new FolhaPagamentoController(presencaController.getService());

        static Scanner sc = new Scanner(System.in);

        public static void main(String[] args) {

                
                carregarDadosIniciais();

                System.out.println("=========================================");
                System.out.println("          SISTEMA RH SOLUTION            ");
                System.out.println("=========================================");

                
                Usuario usuarioLogado = null;
                while (usuarioLogado == null) {
                        System.out.print("\nUsername: ");
                        String username = sc.next();
                        System.out.print("Senha   : ");
                        String senha = sc.next();

                        usuarioLogado = usuarioController.autenticar(username, senha);
                        if (usuarioLogado == null) {
                                System.out.println("Usuário ou senha inválidos. Tente novamente.");
                        }
                }

                System.out.println("\nBem-vindo(a), " + usuarioLogado.getNome() +
                                "! [" + usuarioLogado.getNivelAcesso() + "]");

                
                boolean executando = true;
                while (executando) {
                        System.out.println("\n========= MENU PRINCIPAL =========");

                        if (usuarioLogado.getNivelAcesso() == NivelAcesso.FUNCIONARIO) {
                                
                                System.out.println("1 - Registrar Entrada (Ponto)");
                                System.out.println("2 - Registrar Saída (Ponto)");
                                System.out.println("3 - Ver Meu Contracheque");
                                System.out.println("0 - Sair");
                                System.out.print("Opção: ");
                                int op = lerInt();
                                switch (op) {
                                        case 1:
                                                menuRegistrarEntrada(usuarioLogado);
                                                break;
                                        case 2:
                                                menuRegistrarSaida(usuarioLogado);
                                                break;
                                        case 3:
                                                menuMeuContracheque(usuarioLogado);
                                                break;
                                        case 0:
                                                executando = false;
                                                break;
                                        default:
                                                System.out.println("Opção inválida.");
                                }
                        } else {
                                
                                System.out.println("1 - Funcionários");
                                System.out.println("2 - Cargos");
                                System.out.println("3 - Presença / Ponto");
                                System.out.println("4 - Folha de Pagamento");
                                System.out.println("5 - Usuários");
                                System.out.println("6 - Relatórios");
                                System.out.println("0 - Sair");
                                System.out.print("Opção: ");
                                int op = lerInt();
                                switch (op) {
                                        case 1:
                                                menuFuncionarios();
                                                break;
                                        case 2:
                                                menuCargos();
                                                break;
                                        case 3:
                                                menuPresenca();
                                                break;
                                        case 4:
                                                menuFolha();
                                                break;
                                        case 5:
                                                menuUsuarios();
                                                break;
                                        case 6:
                                                menuRelatorios();
                                                break;
                                        case 0:
                                                executando = false;
                                                break;
                                        default:
                                                System.out.println("Opção inválida.");
                                }
                        }
                }

                System.out.println("\nSistema encerrado. Até logo!");
                sc.close();
        }

        
        
        
        static void menuFuncionarios() {
                System.out.println("\n--- FUNCIONÁRIOS ---");
                System.out.println("1 - Cadastrar");
                System.out.println("2 - Listar");
                System.out.println("3 - Atualizar");
                System.out.println("4 - Deletar");
                System.out.println("0 - Voltar");
                System.out.print("Opção: ");
                int op = lerInt();

                switch (op) {
                        case 1: {
                                sc.nextLine();
                                System.out.print("Nome: ");
                                String nome = sc.nextLine();
                                System.out.print("Idade: ");
                                int idade = lerInt();
                                sc.nextLine();
                                System.out.print("CPF (somente números): ");
                                String cpf = sc.nextLine();
                                System.out.print("Username: ");
                                String username = sc.nextLine();
                                System.out.print("Senha: ");
                                String senha = sc.nextLine();

                                System.out.println("Cargos disponíveis:");
                                listarCargos();
                                System.out.print("ID do Cargo: ");
                                int idCargo = lerInt();
                                Cargo cargo = cargoController.buscarPorId(idCargo);
                                if (cargo == null) {
                                        System.out.println("Cargo não encontrado.");
                                        break;
                                }

                                System.out.print("Data de admissão (DD/MM/AAAA): ");
                                sc.nextLine();
                                String dataStr = sc.nextLine();
                                LocalDate dataAdmissao = LocalDate.parse(dataStr,
                                                java.time.format.DateTimeFormatter.ofPattern("dd/MM/yyyy"));

                                Funcionario f = new Funcionario(0, nome, idade, cpf, cargo,
                                                dataAdmissao, username, senha, NivelAcesso.FUNCIONARIO);
                                funcController.cadastrarFuncionario(f);

                                
                                usuarioController.cadastrarUsuario(f);
                                break;
                        }
                        case 2: {
                                List<Funcionario> lista = funcController.listarFuncionarios();
                                if (lista.isEmpty()) {
                                        System.out.println("Nenhum funcionário cadastrado.");
                                        break;
                                }
                                System.out.println("=== FUNCIONÁRIOS ===");
                                for (Funcionario f : lista)
                                        System.out.println(f);
                                break;
                        }
                        case 3: {
                                System.out.print("ID do funcionário: ");
                                int id = lerInt();
                                sc.nextLine();
                                System.out.print("Novo nome: ");
                                String novoNome = sc.nextLine();
                                System.out.print("Nova idade: ");
                                int novaIdade = lerInt();
                                funcController.atualizarFuncionario(id, novoNome, novaIdade);
                                break;
                        }
                        case 4: {
                                System.out.print("ID do funcionário a deletar: ");
                                int id = lerInt();
                                funcController.deletarFuncionario(id);
                                break;
                        }
                        case 0:
                                break;
                        default:
                                System.out.println("Opção inválida.");
                }
        }

        
        
        
        static void menuCargos() {
                System.out.println("\n--- CARGOS ---");
                System.out.println("1 - Cadastrar");
                System.out.println("2 - Listar");
                System.out.println("3 - Atualizar");
                System.out.println("4 - Deletar");
                System.out.println("0 - Voltar");
                System.out.print("Opção: ");
                int op = lerInt();

                switch (op) {
                        case 1: {
                                sc.nextLine();
                                System.out.print("Nome do cargo: ");
                                String nome = sc.nextLine();
                                System.out.print("Salário base (R$): ");
                                double salario = lerDouble();
                                cargoController.cadastrarCargo(new Cargo(0, nome, salario));
                                break;
                        }
                        case 2: {
                                listarCargos();
                                break;
                        }
                        case 3: {
                                System.out.print("ID do cargo: ");
                                int id = lerInt();
                                sc.nextLine();
                                System.out.print("Novo nome: ");
                                String novoNome = sc.nextLine();
                                System.out.print("Novo salário base: ");
                                double novoSalario = lerDouble();
                                cargoController.atualizarCargo(id, novoNome, novoSalario);
                                break;
                        }
                        case 4: {
                                System.out.print("ID do cargo a deletar: ");
                                int id = lerInt();
                                cargoController.deletarCargo(id);
                                break;
                        }
                        case 0:
                                break;
                        default:
                                System.out.println("Opção inválida.");
                }
        }

        
        
        
        static void menuPresenca() {
                System.out.println("\n--- PRESENÇA / PONTO ---");
                System.out.println("1 - Registrar Entrada");
                System.out.println("2 - Registrar Saída (Timeout)");
                System.out.println("3 - Registrar Falta");
                System.out.println("4 - Listar Presenças");
                System.out.println("5 - Deletar Registro");
                System.out.println("0 - Voltar");
                System.out.print("Opção: ");
                int op = lerInt();

                switch (op) {
                        case 1: {
                                Funcionario f = buscarFuncionarioPorId();
                                if (f != null)
                                        presencaController.registrarEntrada(f);
                                break;
                        }
                        case 2: {
                                Funcionario f = buscarFuncionarioPorId();
                                if (f != null)
                                        presencaController.registrarSaida(f);
                                break;
                        }
                        case 3: {
                                Funcionario f = buscarFuncionarioPorId();
                                if (f == null)
                                        break;
                                sc.nextLine();
                                System.out.print("Data da falta (DD/MM/AAAA): ");
                                LocalDate data = LocalDate.parse(sc.nextLine(),
                                                java.time.format.DateTimeFormatter.ofPattern("dd/MM/yyyy"));
                                presencaController.registrarFalta(f, data);
                                break;
                        }
                        case 4: {
                                List<model.Presenca> lista = presencaController.listarPresencas();
                                if (lista.isEmpty()) {
                                        System.out.println("Nenhum registro encontrado.");
                                        break;
                                }
                                System.out.println("=== REGISTROS DE PONTO ===");
                                for (model.Presenca p : lista)
                                        System.out.println(p);
                                break;
                        }
                        case 5: {
                                System.out.print("ID do registro: ");
                                int id = lerInt();
                                presencaController.deletarPresenca(id);
                                break;
                        }
                        case 0:
                                break;
                        default:
                                System.out.println("Opção inválida.");
                }
        }

        
        
        
        static void menuFolha() {
                System.out.println("\n--- FOLHA DE PAGAMENTO ---");
                System.out.println("1 - Gerar Folha (automático)");
                System.out.println("2 - Listar Folhas");
                System.out.println("3 - Emitir Contracheque");
                System.out.println("4 - Deletar Folha");
                System.out.println("0 - Voltar");
                System.out.print("Opção: ");
                int op = lerInt();

                switch (op) {
                        case 1: {
                                Funcionario f = buscarFuncionarioPorId();
                                if (f == null)
                                        break;
                                System.out.print("Mês (1-12): ");
                                int mes = lerInt();
                                System.out.print("Ano (ex: 2026): ");
                                int ano = lerInt();
                                FolhadePagamento folha = folhaController.gerarFolha(f, mes, ano);
                                folha.exibirContracheque();
                                break;
                        }
                        case 2: {
                                List<FolhadePagamento> lista = folhaController.listarFolhas();
                                if (lista.isEmpty()) {
                                        System.out.println("Nenhuma folha gerada.");
                                        break;
                                }
                                System.out.println("=== FOLHAS DE PAGAMENTO ===");
                                for (FolhadePagamento fl : lista)
                                        System.out.println(fl);
                                break;
                        }
                        case 3: {
                                System.out.print("ID da folha: ");
                                int id = lerInt();
                                FolhadePagamento folha = folhaController.buscarPorId(id);
                                if (folha != null)
                                        folha.exibirContracheque();
                                else
                                        System.out.println("Folha não encontrada.");
                                break;
                        }
                        case 4: {
                                System.out.print("ID da folha a deletar: ");
                                int id = lerInt();
                                folhaController.deletarFolha(id);
                                break;
                        }
                        case 0:
                                break;
                        default:
                                System.out.println("Opção inválida.");
                }
        }

        
        
        
        static void menuUsuarios() {
                System.out.println("\n--- USUÁRIOS ---");
                System.out.println("1 - Listar");
                System.out.println("2 - Atualizar Senha");
                System.out.println("3 - Deletar");
                System.out.println("0 - Voltar");
                System.out.print("Opção: ");
                int op = lerInt();

                switch (op) {
                        case 1:
                                usuarioController.listarUsuarios();
                                break;
                        case 2: {
                                sc.nextLine();
                                System.out.print("Username: ");
                                String u = sc.nextLine();
                                System.out.print("Nova senha: ");
                                String s = sc.nextLine();
                                usuarioController.atualizarSenha(u, s);
                                break;
                        }
                        case 3: {
                                sc.nextLine();
                                System.out.print("Username a deletar: ");
                                String u = sc.nextLine();
                                usuarioController.deletarUsuario(u);
                                break;
                        }
                        case 0:
                                break;
                        default:
                                System.out.println("Opção inválida.");
                }
        }

        
        
        
        static void menuRelatorios() {
                System.out.println("\n--- RELATÓRIOS ---");
                System.out.println("1 - Relatório de Funcionários");
                System.out.println("2 - Relatório de Faltas");
                System.out.println("3 - Relatório de Horas Extras");
                System.out.println("4 - Folha Salarial (todos)");
                System.out.println("5 - Funcionários Mais Faltosos");
                System.out.println("0 - Voltar");
                System.out.print("Opção: ");
                int op = lerInt();

                switch (op) {
                        case 1:
                                relatorioFuncionarios();
                                break;
                        case 2:
                                relatorioFaltas();
                                break;
                        case 3:
                                relatorioHorasExtras();
                                break;
                        case 4:
                                relatorioFolhaSalarial();
                                break;
                        case 5:
                                relatorioMaisFaltosos();
                                break;
                        case 0:
                                break;
                        default:
                                System.out.println("Opção inválida.");
                }
        }

        static void relatorioFuncionarios() {
                System.out.println("\n===== RELATORIO DE FUNCIONARIOS =====");
                List<Funcionario> lista = funcController.listarFuncionarios();
                if (lista.isEmpty()) {
                        System.out.println("Nenhum funcionario cadastrado.");
                        return;
                }
                for (Funcionario f : lista) {
                        System.out.println(f);
                }
        }

        static void relatorioFaltas() {
                System.out.println("\n===== RELATORIO DE FALTAS =====");
                List<model.Presenca> lista = presencaController.listarPresencas();
                boolean achou = false;
                for (model.Presenca p : lista) {
                        if (p.isFalta()) {
                                System.out.println(p);
                                achou = true;
                        }
                }
                if (!achou) {
                        System.out.println("Nenhuma falta registrada.");
                }
        }

        static void relatorioHorasExtras() {
                System.out.println("\n===== RELATORIO DE HORAS EXTRAS =====");
                List<model.Presenca> lista = presencaController.listarPresencas();
                boolean achou = false;
                for (model.Presenca p : lista) {
                        if (!p.isFalta() && p.getHorasExtras() > 0) {
                                System.out.println(p + " | Extras: " + String.format("%.1f", p.getHorasExtras()) + "h");
                                achou = true;
                        }
                }
                if (!achou) {
                        System.out.println("Nenhuma hora extra registrada.");
                }
        }

        static void relatorioFolhaSalarial() {
                System.out.println("\n===== FOLHA SALARIAL =====");
                List<FolhadePagamento> lista = folhaController.listarFolhas();
                if (lista.isEmpty()) {
                        System.out.println("Nenhuma folha gerada.");
                        return;
                }
                for (FolhadePagamento fl : lista) {
                        System.out.println(fl);
                }
        }

        static void relatorioMaisFaltosos() {
                System.out.println("\n===== FUNCIONARIOS MAIS FALTOSOS =====");
                List<Funcionario> funcionarios = funcController.listarFuncionarios();
                if (funcionarios.isEmpty()) {
                        System.out.println("Nenhum funcionario cadastrado.");
                        return;
                }

                for (int i = 0; i < funcionarios.size(); i++) {
                        int totalFaltas = 0;
                        List<model.Presenca> presencas = presencaController
                                        .listarPorFuncionario(funcionarios.get(i).getId());
                        for (model.Presenca p : presencas) {
                                if (p.isFalta()) {
                                        totalFaltas++;
                                }
                        }
                        System.out.println(funcionarios.get(i).getNome() + " - Faltas: " + totalFaltas);
                }
        }

        
        
        
        static void menuRegistrarEntrada(Usuario u) {
                Funcionario f = funcController.buscarPorUsername(u.getUsername());
                if (f != null)
                        presencaController.registrarEntrada(f);
                else
                        System.out.println("Funcionário não encontrado.");
        }

        static void menuRegistrarSaida(Usuario u) {
                Funcionario f = funcController.buscarPorUsername(u.getUsername());
                if (f != null)
                        presencaController.registrarSaida(f);
                else
                        System.out.println("Funcionário não encontrado.");
        }

        static void menuMeuContracheque(Usuario u) {
                Funcionario f = funcController.buscarPorUsername(u.getUsername());
                if (f == null) {
                        System.out.println("Funcionário não encontrado.");
                        return;
                }
                System.out.print("Mês (1-12): ");
                int mes = lerInt();
                System.out.print("Ano (ex: 2026): ");
                int ano = lerInt();
                FolhadePagamento folha = folhaController.gerarFolha(f, mes, ano);
                folha.exibirContracheque();
        }

        
        
        
        static void listarCargos() {
                List<Cargo> cargos = cargoController.listarCargos();
                if (cargos.isEmpty()) {
                        System.out.println("Nenhum cargo cadastrado.");
                        return;
                }
                for (Cargo c : cargos)
                        System.out.println(c);
        }

        static Funcionario buscarFuncionarioPorId() {
                System.out.print("ID do funcionário: ");
                int id = lerInt();
                Funcionario f = funcController.buscarPorId(id);
                if (f == null)
                        System.out.println("Funcionário não encontrado.");
                return f;
        }

        static int lerInt() {
                while (!sc.hasNextInt()) {
                        sc.next();
                        System.out.print("Digite um número: ");
                }
                return sc.nextInt();
        }

        static double lerDouble() {
                while (!sc.hasNextDouble()) {
                        sc.next();
                        System.out.print("Digite um valor: ");
                }
                return sc.nextDouble();
        }

        
        
        
        static void carregarDadosIniciais() {
                
                Usuario admin = new Usuario("Administrador", 30, "admin", "admin123", NivelAcesso.ADMIN);
                usuarioController.cadastrarUsuario(admin);

                
                Usuario rh = new Usuario("Gestor RH", 28, "rh", "rh123", NivelAcesso.RH);
                usuarioController.cadastrarUsuario(rh);

                
                Cargo cAnalista = new Cargo(0, "Analista", 3500.00);
                Cargo cSuporte = new Cargo(0, "Suporte TI", 2200.00);
                Cargo cVendedor = new Cargo(0, "Vendedor", 1800.00);
                cargoController.cadastrarCargo(cAnalista);
                cargoController.cadastrarCargo(cSuporte);
                cargoController.cadastrarCargo(cVendedor);

                
                Cargo analista = cargoController.buscarPorId(1);
                Cargo suporte = cargoController.buscarPorId(2);

                Funcionario f1 = new Funcionario(0, "Isaac Lima", 30, "11122233344",
                                analista, LocalDate.of(2023, 1, 15), "isaac", "123", NivelAcesso.FUNCIONARIO);
                Funcionario f2 = new Funcionario(0, "Fernanda", 25, "55566677788",
                                suporte, LocalDate.of(2024, 3, 10), "fernanda", "123", NivelAcesso.FUNCIONARIO);
                funcController.cadastrarFuncionario(f1);
                funcController.cadastrarFuncionario(f2);
                usuarioController.cadastrarUsuario(f1);
                usuarioController.cadastrarUsuario(f2);

                
                int mesAtual = LocalDate.now().getMonthValue();
                int anoAtual = LocalDate.now().getYear();
                LocalDate inicioMes = LocalDate.of(anoAtual, mesAtual, 1);

                presencaController.registrarFalta(f1, inicioMes);
                presencaController.registrarFalta(f1, inicioMes.plusDays(5));
                presencaController.registrarFalta(f2, inicioMes.plusDays(2));
        }
}