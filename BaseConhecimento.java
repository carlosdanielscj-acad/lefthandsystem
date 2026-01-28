import java.util.HashMap;
import java.util.Map;

/**
 * Base de conhecimento jurídico do sistema
 */
public class BaseConhecimento {
    private Map<String, String> definicoes;
    private Map<String, String> procedimentos;
    private Map<String, String> prazos;
    private Map<String, String> modelos;
    
    public BaseConhecimento() {
        inicializarDefinicoes();
        inicializarProcedimentos();
        inicializarPrazos();
        inicializarModelos();
    }
    
    private void inicializarDefinicoes() {
        definicoes = new HashMap<>();
        
        definicoes.put("usucapião", 
            "USUCAPIÃO\n\n" +
            "Usucapião é uma forma originária de aquisição de propriedade pela posse prolongada " +
            "de um bem, com observância de determinados requisitos legais.\n\n" +
            "Requisitos principais:\n" +
            "• Posse mansa e pacífica (sem oposição)\n" +
            "• Posse contínua (ininterrupta)\n" +
            "• Posse com animus domini (intenção de ser dono)\n" +
            "• Decurso do prazo legal\n\n" +
            "Tipos principais:\n" +
            "• Extraordinário: 15 anos (10 se houver moradia ou obras produtivas)\n" +
            "• Ordinário: 10 anos (5 se houver justo título e boa-fé)\n" +
            "• Especial urbano: 5 anos (até 250m², para moradia)\n" +
            "• Especial rural: 5 anos (até 50 hectares, área produtiva)\n\n" +
            "Base legal: Arts. 1.238 a 1.244 do Código Civil");
        
        definicoes.put("despejo", 
            "AÇÃO DE DESPEJO\n\n" +
            "Ação de despejo é o procedimento judicial através do qual o locador retoma o imóvel " +
            "alugado das mãos do locatário.\n\n" +
            "Principais motivos:\n" +
            "• Falta de pagamento de aluguel\n" +
            "• Término do contrato\n" +
            "• Necessidade do imóvel para uso próprio\n" +
            "• Infração contratual\n\n" +
            "Procedimento:\n" +
            "1. Notificação extrajudicial do locatário\n" +
            "2. Ajuizamento da ação\n" +
            "3. Citação do réu\n" +
            "4. Contestação (15 dias)\n" +
            "5. Audiência de conciliação\n" +
            "6. Sentença\n\n" +
            "Base legal: Lei 8.245/91 (Lei do Inquilinato)");
        
        definicoes.put("dano moral", 
            "DANO MORAL\n\n" +
            "Dano moral é a lesão a direitos da personalidade, causando dor, sofrimento, " +
            "humilhação, angústia ou qualquer outro sentimento negativo à vítima.\n\n" +
            "Características:\n" +
            "• Não possui valor econômico direto\n" +
            "• Atinge direitos da personalidade\n" +
            "• Indenização tem caráter compensatório e punitivo\n\n" +
            "Requisitos para configuração:\n" +
            "• Conduta ilícita\n" +
            "• Dano efetivo\n" +
            "• Nexo causal entre conduta e dano\n\n" +
            "Exemplos comuns:\n" +
            "• Ofensas à honra\n" +
            "• Exposição vexatória\n" +
            "• Violação de privacidade\n" +
            "• Abalo psicológico\n\n" +
            "Base legal: Arts. 186 e 927 do Código Civil");
    }
    
    private void inicializarProcedimentos() {
        procedimentos = new HashMap<>();
        
        procedimentos.put("divórcio", 
            "PROCEDIMENTO DE DIVÓRCIO\n\n" +
            "DIVÓRCIO CONSENSUAL (Extrajudicial):\n\n" +
            "Requisitos:\n" +
            "• Não ter filhos menores ou incapazes\n" +
            "• Assistência de advogado\n" +
            "• Acordo sobre partilha de bens\n\n" +
            "Passos:\n" +
            "1. Elaborar escritura pública\n" +
            "2. Comparecer ao cartório com:\n" +
            "   - RG e CPF de ambos\n" +
            "   - Certidão de casamento atualizada\n" +
            "   - Certidão de nascimento dos filhos (se houver)\n" +
            "   - Documentos dos bens (se houver partilha)\n" +
            "3. Assinar a escritura\n" +
            "4. Registrar em cartório\n\n" +
            "DIVÓRCIO LITIGIOSO (Judicial):\n\n" +
            "Quando necessário:\n" +
            "• Presença de filhos menores\n" +
            "• Desacordo sobre guarda, alimentos ou partilha\n\n" +
            "Passos:\n" +
            "1. Contratar advogado\n" +
            "2. Petição inicial\n" +
            "3. Citação do outro cônjuge\n" +
            "4. Contestação (15 dias)\n" +
            "5. Audiência de conciliação\n" +
            "6. Fase probatória (se necessário)\n" +
            "7. Sentença");
        
        procedimentos.put("reclamatória trabalhista", 
            "RECLAMATÓRIA TRABALHISTA\n\n" +
            "Passo a passo:\n\n" +
            "1. DOCUMENTAÇÃO:\n" +
            "   • CTPS\n" +
            "   • Comprovantes de pagamento\n" +
            "   • Documentos pessoais\n" +
            "   • Provas do vínculo empregatício\n\n" +
            "2. TENTATIVA DE CONCILIAÇÃO (opcional):\n" +
            "   • Comissão de Conciliação Prévia\n" +
            "   • CEJUSC\n\n" +
            "3. PETIÇÃO INICIAL:\n" +
            "   • Pode ser escrita ou oral\n" +
            "   • Distribuída no Vara do Trabalho\n" +
            "   • Não há custas iniciais para empregado\n\n" +
            "4. AUDIÊNCIA:\n" +
            "   • Tentativa de conciliação obrigatória\n" +
            "   • Defesa do reclamado\n" +
            "   • Instrução processual\n\n" +
            "5. SENTENÇA:\n" +
            "   • Decisão do juiz\n" +
            "   • Prazo: até 30 dias\n\n" +
            "6. RECURSOS (se necessário):\n" +
            "   • TRT, TST\n\n" +
            "IMPORTANTE: O trabalhador não precisa de advogado obrigatoriamente, " +
            "mas é altamente recomendável.");
    }
    
    private void inicializarPrazos() {
        prazos = new HashMap<>();
        
        prazos.put("recurso", 
            "PRINCIPAIS PRAZOS RECURSAIS\n\n" +
            "PROCESSO CIVIL (CPC/2015):\n" +
            "• Apelação: 15 dias\n" +
            "• Agravo de Instrumento: 15 dias\n" +
            "• Embargos de Declaração: 5 dias\n" +
            "• Recurso Especial (STJ): 15 dias\n" +
            "• Recurso Extraordinário (STF): 15 dias\n\n" +
            "PROCESSO PENAL (CPP):\n" +
            "• Apelação: 5 dias (réu solto) ou 8 dias (réu preso)\n" +
            "• Recurso em Sentido Estrito: 5 dias\n" +
            "• Embargos de Declaração: 2 dias\n" +
            "• Recurso Especial: 15 dias\n" +
            "• Recurso Extraordinário: 15 dias\n\n" +
            "PROCESSO TRABALHISTA (CLT):\n" +
            "• Recurso Ordinário: 8 dias\n" +
            "• Recurso de Revista: 8 dias\n" +
            "• Embargos: 8 dias\n\n" +
            "⚠️ ATENÇÃO: Os prazos são contados em dias úteis no processo civil e trabalhista, " +
            "e em dias corridos no processo penal.\n\n" +
            "💡 Sempre verifique se há suspensão de prazos (férias forenses, recessos, etc.)");
        
        prazos.put("prescrição", 
            "PRINCIPAIS PRAZOS PRESCRICIONAIS\n\n" +
            "CÓDIGO CIVIL:\n" +
            "• Pretensão geral: 10 anos (art. 205)\n" +
            "• Reparação civil: 3 anos (art. 206, §3º, V)\n" +
            "• Cobrança de dívidas: 5 anos (art. 206, §5º, I)\n" +
            "• Prestação alimentar: 2 anos (art. 206, §2º)\n" +
            "• Aluguel: 3 anos (art. 206, §3º, I)\n\n" +
            "DIREITO TRABALHISTA:\n" +
            "• Créditos trabalhistas: 5 anos (até o limite de 2 anos após extinção do contrato)\n" +
            "• FGTS: 30 anos\n\n" +
            "DIREITO TRIBUTÁRIO:\n" +
            "• Constituição do crédito: 5 anos (decadência)\n" +
            "• Cobrança do crédito: 5 anos (prescrição)\n\n" +
            "DIREITO PENAL:\n" +
            "Varia conforme a pena máxima do crime:\n" +
            "• Até 1 ano: 3 anos\n" +
            "• Até 4 anos: 8 anos\n" +
            "• Até 8 anos: 12 anos\n" +
            "• Até 12 anos: 16 anos\n" +
            "• Superior a 12 anos: 20 anos");
    }
    
    private void inicializarModelos() {
        modelos = new HashMap<>();
        
        modelos.put("petição inicial", 
            "MODELO BÁSICO DE PETIÇÃO INICIAL\n\n" +
            "═══════════════════════════════════════\n\n" +
            "EXCELENTÍSSIMO(A) SENHOR(A) DOUTOR(A) JUIZ(A) DE DIREITO DA ___ª VARA " +
            "CÍVEL DA COMARCA DE [CIDADE/ESTADO]\n\n" +
            "[NOME DO AUTOR], [nacionalidade], [estado civil], [profissão], portador(a) " +
            "do RG nº ________ e CPF nº ________, residente e domiciliado(a) à " +
            "[endereço completo], por seu advogado que esta subscreve (doc. anexo), " +
            "vem, respeitosamente, perante Vossa Excelência, com fundamento nos artigos " +
            "[citar artigos pertinentes], propor:\n\n" +
            "AÇÃO [TIPO DE AÇÃO]\n\n" +
            "em face de [NOME DO RÉU], [qualificação], pelos fatos e fundamentos " +
            "jurídicos a seguir expostos:\n\n" +
            "I - DOS FATOS\n\n" +
            "[Narrar os fatos de forma clara, cronológica e objetiva]\n\n" +
            "II - DO DIREITO\n\n" +
            "[Fundamentação jurídica: leis, jurisprudência, doutrina]\n\n" +
            "III - DO PEDIDO\n\n" +
            "Diante do exposto, requer:\n\n" +
            "a) A citação do(a) requerido(a) para, querendo, contestar a presente ação " +
            "no prazo legal;\n\n" +
            "b) [Pedido principal];\n\n" +
            "c) A condenação do(a) réu ao pagamento de custas processuais e honorários " +
            "advocatícios;\n\n" +
            "d) A produção de todos os meios de prova em direito admitidos.\n\n" +
            "Dá-se à causa o valor de R$ _________ (_____________).\n\n" +
            "Termos em que,\n" +
            "Pede deferimento.\n\n" +
            "[Cidade], [data].\n\n" +
            "____________________\n" +
            "[Nome do Advogado]\n" +
            "OAB/[UF] nº ______\n\n" +
            "═══════════════════════════════════════");
        
        modelos.put("contestação", 
            "MODELO BÁSICO DE CONTESTAÇÃO\n\n" +
            "═══════════════════════════════════════\n\n" +
            "EXCELENTÍSSIMO(A) SENHOR(A) DOUTOR(A) JUIZ(A) DE DIREITO DA ___ª VARA " +
            "CÍVEL DA COMARCA DE [CIDADE/ESTADO]\n\n" +
            "Processo nº __________\n\n" +
            "[NOME DO RÉU], já devidamente qualificado(a) nos autos da AÇÃO [tipo] " +
            "que lhe move [NOME DO AUTOR], vem, respeitosamente, à presença de Vossa " +
            "Excelência, por seu advogado que esta subscreve, apresentar sua\n\n" +
            "CONTESTAÇÃO\n\n" +
            "nos seguintes termos:\n\n" +
            "I - PRELIMINARES\n\n" +
            "[Se houver: ilegitimidade, incompetência, etc.]\n\n" +
            "II - DO MÉRITO\n\n" +
            "[Refutação dos fatos alegados pelo autor]\n" +
            "[Apresentação da versão dos fatos]\n" +
            "[Argumentação jurídica]\n\n" +
            "III - DAS PROVAS\n\n" +
            "Protesta pela produção de todos os meios de prova em direito admitidos, " +
            "especialmente:\n" +
            "a) Prova documental (anexa);\n" +
            "b) Prova testemunhal;\n" +
            "c) Depoimento pessoal do(a) autor(a).\n\n" +
            "IV - DO PEDIDO\n\n" +
            "Diante do exposto, requer:\n\n" +
            "a) O acolhimento das preliminares arguidas, com a extinção do processo " +
            "sem resolução do mérito;\n\n" +
            "b) Subsidiariamente, a total improcedência dos pedidos formulados na inicial;\n\n" +
            "c) A condenação do(a) autor(a) ao pagamento de custas processuais e " +
            "honorários advocatícios.\n\n" +
            "Termos em que,\n" +
            "Pede deferimento.\n\n" +
            "[Cidade], [data].\n\n" +
            "____________________\n" +
            "[Nome do Advogado]\n" +
            "OAB/[UF] nº ______\n\n" +
            "═══════════════════════════════════════");
    }
    
    public String buscarDefinicao(String consulta, AreaDireito area) {
        String consultaLower = consulta.toLowerCase();
        
        for (Map.Entry<String, String> entry : definicoes.entrySet()) {
            if (consultaLower.contains(entry.getKey())) {
                return entry.getValue();
            }
        }
        
        return gerarRespostaGenerica("definição", consulta, area);
    }
    
    public String buscarProcedimento(String consulta, AreaDireito area) {
        String consultaLower = consulta.toLowerCase();
        
        for (Map.Entry<String, String> entry : procedimentos.entrySet()) {
            if (consultaLower.contains(entry.getKey())) {
                return entry.getValue();
            }
        }
        
        return gerarRespostaGenerica("procedimento", consulta, area);
    }
    
    public String buscarPrazo(String consulta, AreaDireito area) {
        String consultaLower = consulta.toLowerCase();
        
        for (Map.Entry<String, String> entry : prazos.entrySet()) {
            if (consultaLower.contains(entry.getKey())) {
                return entry.getValue();
            }
        }
        
        return gerarRespostaGenerica("prazo", consulta, area);
    }
    
    public String buscarModelo(String consulta, AreaDireito area) {
        String consultaLower = consulta.toLowerCase();
        
        for (Map.Entry<String, String> entry : modelos.entrySet()) {
            if (consultaLower.contains(entry.getKey())) {
                return entry.getValue();
            }
        }
        
        return gerarRespostaGenerica("modelo", consulta, area);
    }
    
    public String buscarJurisprudencia(String consulta, AreaDireito area) {
        return "JURISPRUDÊNCIA - " + area.getNome() + "\n\n" +
               "Para consultar jurisprudência atualizada sobre o tema, recomendo:\n\n" +
               "• STF: www.stf.jus.br/portal/jurisprudencia\n" +
               "• STJ: www.stj.jus.br/sites/portalp/Jurisprudencia\n" +
               "• TJs: Acessar o site do Tribunal de Justiça do seu estado\n\n" +
               "Você também pode utilizar:\n" +
               "• JusBrasil: www.jusbrasil.com.br\n" +
               "• Google Scholar (filtro para decisões judiciais)\n\n" +
               "💡 Dica: Use palavras-chave específicas e aplique filtros por tribunal, " +
               "data e tipo de decisão para melhores resultados.";
    }
    
    public String buscarLegislacao(String consulta, AreaDireito area) {
        return "LEGISLAÇÃO - " + area.getNome() + "\n\n" +
               "Principais fontes para consulta legislativa:\n\n" +
               "• Planalto (legislação federal): www.planalto.gov.br/ccivil_03\n" +
               "• Senado Federal: www.senado.leg.br/atividade/legislacao\n" +
               "• Portal da Legislação: www4.planalto.gov.br/legislacao\n\n" +
               "Legislação fundamental em " + area.getNome() + ":\n" +
               gerarLegislacaoEspecifica(area) + "\n\n" +
               "💡 Sempre verifique se há atualizações ou revogações da legislação consultada.";
    }
    
    public String buscarRespstaGeral(String consulta, AreaDireito area) {
        return gerarRespostaGenerica("geral", consulta, area);
    }
    
    private String gerarRespostaGenerica(String tipo, String consulta, AreaDireito area) {
        return String.format(
            "Sua consulta sobre \"%s\" se relaciona com %s.\n\n" +
            "Esta é uma área complexa do direito brasileiro que requer análise " +
            "cuidadosa do caso concreto.\n\n" +
            "Recomendações:\n\n" +
            "1. Consulte um advogado especializado em %s para orientação específica " +
            "sobre seu caso.\n\n" +
            "2. Reúna toda documentação relevante (contratos, comprovantes, " +
            "comunicações, etc.).\n\n" +
            "3. Anote datas importantes e prazos que possam estar correndo.\n\n" +
            "4. Considere buscar orientação em instituições como:\n" +
            "   • Defensoria Pública (para casos que atendam aos requisitos)\n" +
            "   • Núcleos de Prática Jurídica de universidades\n" +
            "   • OAB (ordem dos Advogados - serviços gratuitos disponíveis)\n\n" +
            "Posso ajudá-lo(a) com informações mais específicas se você detalhar " +
            "melhor sua dúvida ou situação.",
            consulta, area.getNome(), area.getNome()
        );
    }
    
    private String gerarLegislacaoEspecifica(AreaDireito area) {
        switch (area) {
            case CIVIL:
                return "• Código Civil (Lei 10.406/2002)\n• CPC (Lei 13.105/2015)";
            case PENAL:
                return "• Código Penal (Decreto-Lei 2.848/1940)\n• CPP (Decreto-Lei 3.689/1941)";
            case TRABALHISTA:
                return "• CLT (Decreto-Lei 5.452/1943)\n• Reforma Trabalhista (Lei 13.467/2017)";
            case CONSUMIDOR:
                return "• CDC (Lei 8.078/1990)";
            case TRIBUTARIO:
                return "• CTN (Lei 5.172/1966)\n• Constituição Federal (arts. 145 a 162)";
            case FAMILIA:
                return "• Código Civil (Livro IV)\n• Lei de Alimentos (Lei 5.478/1968)";
            case DIGITAL:
                return "• LGPD (Lei 13.709/2018)\n• Marco Civil da Internet (Lei 12.965/2014)";
            default:
                return "• Consultar legislação específica da área";
        }
    }
}
