import java.util.Arrays;
import java.util.List;

/**
 * Analisador de linguagem natural para consultas jurídicas
 */
public class AnalisadorConsulta {
    
    public TipoConsulta identificarTipo(String consulta) {
        String consultaLower = consulta.toLowerCase();
        
        // Palavras-chave para cada tipo de consulta
        if (contemPalavras(consultaLower, Arrays.asList("o que é", "o que são", "defina", "definição", "conceito", "significa"))) {
            return TipoConsulta.DEFINICAO;
        }
        
        if (contemPalavras(consultaLower, Arrays.asList("como", "procedimento", "passo a passo", "fazer", "proceder"))) {
            return TipoConsulta.PROCEDIMENTO;
        }
        
        if (contemPalavras(consultaLower, Arrays.asList("prazo", "quando", "tempo", "dias", "meses", "prescrição", "decadência"))) {
            return TipoConsulta.PRAZO;
        }
        
        if (contemPalavras(consultaLower, Arrays.asList("modelo", "petição", "exemplo", "minuta", "documento"))) {
            return TipoConsulta.MODELO;
        }
        
        if (contemPalavras(consultaLower, Arrays.asList("jurisprudência", "decisão", "acórdão", "súmula", "stj", "stf", "tribunal"))) {
            return TipoConsulta.JURISPRUDENCIA;
        }
        
        if (contemPalavras(consultaLower, Arrays.asList("lei", "código", "artigo", "legislação", "norma", "cf", "cc", "cpc", "clt"))) {
            return TipoConsulta.LEGISLACAO;
        }
        
        if (contemPalavras(consultaLower, Arrays.asList("calcular", "cálculo", "quanto", "valor"))) {
            return TipoConsulta.CALCULO;
        }
        
        return TipoConsulta.GERAL;
    }
    
    private boolean contemPalavras(String texto, List<String> palavrasChave) {
        for (String palavra : palavrasChave) {
            if (texto.contains(palavra)) {
                return true;
            }
        }
        return false;
    }
    
    public String[] extrairPalavrasChave(String consulta) {
        // Remove palavras comuns (stopwords)
        String[] stopwords = {"o", "a", "de", "do", "da", "em", "um", "uma", "para", "com", "por", "como", "que", "é"};
        
        String[] palavras = consulta.toLowerCase().split("\\s+");
        StringBuilder resultado = new StringBuilder();
        
        for (String palavra : palavras) {
            boolean isStopword = false;
            for (String stopword : stopwords) {
                if (palavra.equals(stopword)) {
                    isStopword = true;
                    break;
                }
            }
            
            if (!isStopword && palavra.length() > 3) {
                resultado.append(palavra).append(" ");
            }
        }
        
        return resultado.toString().trim().split("\\s+");
    }
}
