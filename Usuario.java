import java.time.LocalDateTime;
import java.util.UUID;

/**
 * Classe que representa um usuário do sistema
 */
public class Usuario {
    private String id;
    private String nome;
    private String email;
    private String oab;
    private LocalDateTime dataCadastro;
    private TipoUsuario tipo;
    
    public enum TipoUsuario {
        ADVOGADO,
        ESTUDANTE,
        CONSULENTE
    }
    
    public Usuario(String nome, String email, String oab) {
        this.id = UUID.randomUUID().toString();
        this.nome = nome;
        this.email = email;
        this.oab = oab;
        this.dataCadastro = LocalDateTime.now();
        this.tipo = (oab != null && !oab.isEmpty()) ? TipoUsuario.ADVOGADO : TipoUsuario.CONSULENTE;
    }
    
    // Getters
    public String getId() { return id; }
    public String getNome() { return nome; }
    public String getEmail() { return email; }
    public String getOab() { return oab; }
    public LocalDateTime getDataCadastro() { return dataCadastro; }
    public TipoUsuario getTipo() { return tipo; }
    
    // Setters
    public void setNome(String nome) { this.nome = nome; }
    public void setEmail(String email) { this.email = email; }
    public void setOab(String oab) { 
        this.oab = oab;
        this.tipo = (oab != null && !oab.isEmpty()) ? TipoUsuario.ADVOGADO : TipoUsuario.CONSULENTE;
    }
    
    @Override
    public String toString() {
        return String.format("Usuário: %s (%s) - %s", nome, email, tipo);
    }
}
