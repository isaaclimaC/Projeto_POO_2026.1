package controller;

import model.Usuario;
import service.UsuarioService;


public class UsuarioController {
    private UsuarioService usuarioService = new UsuarioService();

    
    public void cadastrarUsuario(Usuario usuario) {
        usuarioService.cadastrarUsuario(usuario);
    }

    
    public Usuario autenticar(String username, String senha) {
        return usuarioService.autenticar(username, senha);
    }

    
    public void listarUsuarios() {
        usuarioService.listarUsuarios();
    }

    
    public void atualizarSenha(String username, String novaSenha) {
        usuarioService.atualizarSenha(username, novaSenha);
    }

    
    public void deletarUsuario(String username) {
        usuarioService.deletarUsuario(username);
    }

    public UsuarioService getService() {
        return usuarioService;
    }
}
