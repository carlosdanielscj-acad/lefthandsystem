import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/**
 * Gerencia uma sessão de chat com o assistente jurídico
 */
public class ChatSession {
    private Usuario usuario;
    private List<Mensagem> historico;
    private AssistenteJuridico assistente;
    private boolean ativa;
    
    public ChatSession(Usuario usuario) {
        this.usuario = usuario;
        this.historico = new ArrayList<>();
        this.assistente = new AssistenteJuridico();
        this.ativa = true;
    }
    
    public void iniciar(Scanner scanner) {
        exibirBoasVindas();
        
        while (ativa) {
            System.out.print("\n> ");
            String entrada = scanner.nextLine().trim();
            
            if (entrada.isEmpty()) {
                continue;
            }
            
            // Verificar comandos especiais
            if (processarComando(entrada)) {
                continue;
            }
            
            // Adicionar mensagem do usuário
            Mensagem mensagemUsuario = new Mensagem(entrada, Mensagem.TipoMensagem.USUARIO);
            historico.add(mensagemUsuario);
            
            // Gerar resposta do assistente
            String resposta = assistente.processarConsulta(entrada, usuario);
            Mensagem mensagemAssistente = new Mensagem(resposta, Mensagem.TipoMensagem.ASSISTENTE);
            historico.add(mensagemAssistente);
            
            // Exibir resposta
            System.out.println("\n" + mensagemAssistente.exibir());
        }
    }
    
    private void exibirBoasVindas() {
        System.out.println("\n" + "=".repeat(60));
        System.out.println("Olá, " + usuario.getNome() + "! Sou o LeftHand System.");
        System.out.println("Seu assistente jurídico inteligente.");
        System.out.println("\nComo posso ajudá-lo(a) hoje?");
        System.out.println("\nComandos disponíveis:");
        System.out.println("  /ajuda    - Mostra ajuda");
        System.out.println("  /areas    - Lista áreas do direito");
        System.out.println("  /historico - Mostra histórico da conversa");
        System.out.println("  /limpar   - Limpa o histórico");
        System.out.println("  /sair     - Encerra a sessão");
        System.out.println("=".repeat(60));
    }
    
    private boolean processarComando(String comando) {
        switch (comando.toLowerCase()) {
            case "/sair":
            case "/exit":
                encerrarSessao();
                return true;
                
            case "/ajuda":
            case "/help":
                exibirAjuda();
                return true;
                
            case "/areas":
                exibirAreas();
                return true;
                
            case "/historico":
            case "/history":
                exibirHistorico();
                return true;
                
            case "/limpar":
            case "/clear":
                limparHistorico();
                return true;
                
            default:
                return false;
        }
    }
    
    private void exibirAjuda() {
        System.out.println("\n╔════════════════════════════════════════════════════════╗");
        System.out.println("║              GUIA DE USO - LEFTHAND SYSTEM             ║");
        System.out.println("╚════════════════════════════════════════════════════════╝");
        System.out.println("\nExemplos de perguntas:");
        System.out.println("• 'Como funciona a ação de despejo?'");
        System.out.println("• 'Quais são os prazos para recurso?'");
        System.out.println("• 'Explique sobre usucapião'");
        System.out.println("• 'Modelos de petição para ação trabalhista'");
        System.out.println("• 'Jurisprudência sobre danos morais'");
    }
    
    private void exibirAreas() {
        System.out.println("\n╔════════════════════════════════════════════════════════╗");
        System.out.println("║           ÁREAS DO DIREITO - LEFTHAND SYSTEM           ║");
        System.out.println("╚════════════════════════════════════════════════════════╝");
        for (AreaDireito area : AreaDireito.values()) {
            System.out.println("• " + area.getNome());
        }
    }
    
    private void exibirHistorico() {
        System.out.println("\n╔════════════════════════════════════════════════════════╗");
        System.out.println("║                  HISTÓRICO DA CONVERSA                 ║");
        System.out.println("╚════════════════════════════════════════════════════════╝");
        
        if (historico.isEmpty()) {
            System.out.println("Nenhuma mensagem no histórico.");
        } else {
            for (Mensagem msg : historico) {
                System.out.println(msg.exibir());
                System.out.println();
            }
        }
    }
    
    private void limparHistorico() {
        historico.clear();
        System.out.println("\n✓ Histórico limpo com sucesso!");
    }
    
    private void encerrarSessao() {
        ativa = false;
        System.out.println("\n✓ Sessão encerrada. Total de mensagens: " + historico.size());
    }
    
    public List<Mensagem> getHistorico() {
        return new ArrayList<>(historico);
    }
}
