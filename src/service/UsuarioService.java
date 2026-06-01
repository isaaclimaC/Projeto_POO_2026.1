package service;

import model.Usuario;
import repository.UsuarioRepository;


public class UsuarioService {
    private UsuarioRepository usuarioRepository = new UsuarioRepository();

    
    public void cadastrarUsuario(Usuario usuario) {
        if (usuarioRepository.buscarPorUsername(usuario.getUsername()) != null) {
            System.out.println("Erro: Username '" + usuario.getUsername() + "' já está em uso.");
            return;
        }
        usuarioRepository.adicionar(usuario);
        System.out.println("Usuário cadastrado: " + usuario.getUsername());
    }

    
    public Usuario autenticar(String username, String senha) {
        Usuario u = usuarioRepository.buscarPorUsername(username);
        if (u != null && u.getSenha().equals(senha)) {
            return u;
        }
        return null;
    }

    
    public void listarUsuarios() {
        java.util.List<Usuario> lista = usuarioRepository.listarTodos();
        if (lista.isEmpty()) {
            System.out.println("Nenhum usuário cadastrado.");
            return;
        }
        System.out.println("=== USUÁRIOS CADASTRADOS ===");
        for (Usuario u : lista) {
            System.out.println(u);
        }
    }

    
    public void atualizarSenha(String username, String novaSenha) {
        if (usuarioRepository.atualizarSenha(username, novaSenha)) {
            System.out.println("Senha atualizada com sucesso!");
        } else {
            System.out.println("Usuário não encontrado.");
        }
    }

    
    public void deletarUsuario(String username) {
        if (usuarioRepository.deletar(username)) {
            System.out.println("Usuário removido com sucesso.");
        } else {
            System.out.println("Usuário não encontrado.");
        }
    }

    public UsuarioRepository getRepository() {
        return usuarioRepository;
    }
}
