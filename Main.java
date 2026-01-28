import java.util.Scanner;

/**
 * LeftHandSystem - Sistema de Assistência Jurídica com IA
 * Classe principal que inicializa e gerencia o sistema
 */
public class Main {
    public static void main(String[] args) {
        System.out.println("╔════════════════════════════════════════╗");
        System.out.println("║     LEFTHAND SYSTEM v1.0               ║");
        System.out.println("║  Assistente Jurídico Inteligente       ║");
        System.out.println("╚════════════════════════════════════════╝\n");
        
        Scanner scanner = new Scanner(System.in);
        UsuarioManager usuarioManager = new UsuarioManager();
        
        // Login ou registro
        Usuario usuarioAtual = realizarLogin(scanner, usuarioManager);
        
        if (usuarioAtual != null) {
            // Iniciar sessão do chat
            ChatSession chatSession = new ChatSession(usuarioAtual);
            chatSession.iniciar(scanner);
        }
        
        scanner.close();
        System.out.println("\nObrigado por usar o LeftHand System!");
    }
    
    private static Usuario realizarLogin(Scanner scanner, UsuarioManager usuarioManager) {
        System.out.println("1. Login");
        System.out.println("2. Registrar novo usuário");
        System.out.print("\nEscolha uma opção: ");
        
        int opcao = scanner.nextInt();
        scanner.nextLine(); // Limpar buffer
        
        if (opcao == 2) {
            System.out.print("Nome: ");
            String nome = scanner.nextLine();
            System.out.print("Email: ");
            String email = scanner.nextLine();
            System.out.print("OAB (opcional): ");
            String oab = scanner.nextLine();
            
            Usuario novoUsuario = usuarioManager.registrarUsuario(nome, email, oab);
            System.out.println("\n✓ Usuário registrado com sucesso!");
            return novoUsuario;
        } else {
            System.out.print("Email: ");
            String email = scanner.nextLine();
            Usuario usuario = usuarioManager.buscarUsuario(email);
            
            if (usuario != null) {
                System.out.println("\n✓ Login realizado com sucesso!");
                System.out.println("Bem-vindo(a), " + usuario.getNome() + "!\n");
                return usuario;
            } else {
                System.out.println("\n✗ Usuário não encontrado!");
                return null;
            }
        }
    }
}
