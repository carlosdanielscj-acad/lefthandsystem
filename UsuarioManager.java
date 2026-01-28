import java.util.HashMap;
import java.util.Map;

/**
 * Gerenciador de usuários do sistema
 */
public class UsuarioManager {
    private Map<String, Usuario> usuarios;
    
    public UsuarioManager() {
        this.usuarios = new HashMap<>();
        // Adicionar alguns usuários de exemplo
        inicializarUsuariosExemplo();
    }
    
    private void inicializarUsuariosExemplo() {
        Usuario exemplo1 = new Usuario("Dr. Carlos Silva", "carlos.silva@adv.com", "OAB/SP 123456");
        Usuario exemplo2 = new Usuario("Ana Santos", "ana.santos@email.com", "");
        
        usuarios.put(exemplo1.getEmail(), exemplo1);
        usuarios.put(exemplo2.getEmail(), exemplo2);
    }
    
    public Usuario registrarUsuario(String nome, String email, String oab) {
        if (usuarios.containsKey(email)) {
            System.out.println("✗ Email já cadastrado!");
            return null;
        }
        
        Usuario novoUsuario = new Usuario(nome, email, oab);
        usuarios.put(email, novoUsuario);
        return novoUsuario;
    }
    
    public Usuario buscarUsuario(String email) {
        return usuarios.get(email);
    }
    
    public boolean removerUsuario(String email) {
        return usuarios.remove(email) != null;
    }
    
    public int getTotalUsuarios() {
        return usuarios.size();
    }
}
