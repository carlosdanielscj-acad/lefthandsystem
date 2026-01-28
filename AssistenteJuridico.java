import java.util.HashMap;
import java.util.Map;
import java.util.Random;

/**
 * Núcleo do assistente jurídico com processamento de linguagem natural
 */
public class AssistenteJuridico {
    private BaseConhecimento baseConhecimento;
    private AnalisadorConsulta analisador;
    private Random random;
    
    public AssistenteJuridico() {
        this.baseConhecimento = new BaseConhecimento();
        this.analisador = new AnalisadorConsulta();
        this.random = new Random();
    }
    
    public String processarConsulta(String consulta, Usuario usuario) {
        // Identificar área do direito
        AreaDireito area = AreaDireito.identificarArea(consulta);
        
        // Analisar tipo de consulta
        TipoConsulta tipo = analisador.identificarTipo(consulta);
        
        // Gerar resposta baseada no tipo e área
        String resposta = gerarResposta(consulta, area, tipo, usuario);
        
        return resposta;
    }
    
    private String gerarResposta(String consulta, AreaDireito area, TipoConsulta tipo, Usuario usuario) {
        StringBuilder resposta = new StringBuilder();
        
        // Saudação personalizada ocasional
        if (random.nextInt(10) < 2) {
            resposta.append(obterSaudacao(usuario)).append("\n\n");
        }
        
        switch (tipo) {
            case DEFINICAO:
                resposta.append(baseConhecimento.buscarDefinicao(consulta, area));
                break;
                
            case PROCEDIMENTO:
                resposta.append(baseConhecimento.buscarProcedimento(consulta, area));
                break;
                
            case PRAZO:
                resposta.append(baseConhecimento.buscarPrazo(consulta, area));
                break;
                
            case MODELO:
                resposta.append(baseConhecimento.buscarModelo(consulta, area));
                break;
                
            case JURISPRUDENCIA:
                resposta.append(baseConhecimento.buscarJurisprudencia(consulta, area));
                break;
                
            case LEGISLACAO:
                resposta.append(baseConhecimento.buscarLegislacao(consulta, area));
                break;
                
            default:
                resposta.append(baseConhecimento.buscarRespstaGeral(consulta, area));
        }
        
        // Adicionar recomendações adicionais
        if (random.nextInt(5) < 2) {
            resposta.append("\n\n").append(gerarRecomendacao(area));
        }
        
        return resposta.toString();
    }
    
    private String obterSaudacao(Usuario usuario) {
        String[] saudacoes = {
            "Claro, " + usuario.getNome() + "!",
            "Com certeza!",
            "Vou ajudá-lo(a) com isso.",
            "Excelente pergunta!",
            "Ótima questão!"
        };
        return saudacoes[random.nextInt(saudacoes.length)];
    }
    
    private String gerarRecomendacao(AreaDireito area) {
        String[] recomendacoes = {
            "💡 Dica: Sempre consulte um advogado especializado para casos específicos.",
            "💡 Dica: Mantenha toda documentação organizada e digitalizada.",
            "💡 Dica: Verifique os prazos processuais com atenção para evitar preclusões.",
            "💡 Dica: A jurisprudência pode variar entre tribunais e ao longo do tempo.",
            "💡 Dica: Considere a mediação ou conciliação antes de processos judiciais."
        };
        return recomendacoes[random.nextInt(recomendacoes.length)];
    }
}
