package repository;

import model.Usuario;
import java.util.ArrayList;
import java.util.List;

public class UsuarioRepository {
    private List<Usuario> usuarios = new ArrayList<>();

    
    public void adicionar(Usuario usuario) {
        usuarios.add(usuario);
    }

    
    public List<Usuario> listarTodos() {
        return usuarios;
    }

    
    public Usuario buscarPorUsername(String username) {
        for (Usuario u : usuarios) {
            if (u.getUsername().equalsIgnoreCase(username)) return u;
        }
        return null;
    }

    
    public boolean atualizarSenha(String username, String novaSenha) {
        for (Usuario u : usuarios) {
            if (u.getUsername().equalsIgnoreCase(username)) {
                u.setSenha(novaSenha);
                return true;
            }
        }
        return false;
    }

    
    public boolean deletar(String username) {
        for (int i = 0; i < usuarios.size(); i++) {
            if (usuarios.get(i).getUsername().equalsIgnoreCase(username)) {
                usuarios.remove(i);
                return true;
            }
        }
        return false;
    }
}
