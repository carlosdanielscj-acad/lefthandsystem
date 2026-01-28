import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * Classe que representa uma mensagem no chat
 */
public class Mensagem {
    private String id;
    private String conteudo;
    private TipoMensagem tipo;
    private LocalDateTime timestamp;
    
    public enum TipoMensagem {
        USUARIO,
        ASSISTENTE,
        SISTEMA
    }
    
    public Mensagem(String conteudo, TipoMensagem tipo) {
        this.id = java.util.UUID.randomUUID().toString();
        this.conteudo = conteudo;
        this.tipo = tipo;
        this.timestamp = LocalDateTime.now();
    }
    
    public String getId() { return id; }
    public String getConteudo() { return conteudo; }
    public TipoMensagem getTipo() { return tipo; }
    public LocalDateTime getTimestamp() { return timestamp; }
    
    public String exibir() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("HH:mm:ss");
        String hora = timestamp.format(formatter);
        
        switch (tipo) {
            case USUARIO:
                return String.format("[%s] VOCÊ: %s", hora, conteudo);
            case ASSISTENTE:
                return String.format("[%s] LeftHand: %s", hora, conteudo);
            case SISTEMA:
                return String.format("[%s] SISTEMA: %s", hora, conteudo);
            default:
                return conteudo;
        }
    }
    
    @Override
    public String toString() {
        return exibir();
    }
}
