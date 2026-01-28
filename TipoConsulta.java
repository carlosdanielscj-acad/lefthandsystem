/**
 * Enum que representa os tipos de consulta jurídica
 */
public enum TipoConsulta {
    DEFINICAO("Definição de conceitos jurídicos"),
    PROCEDIMENTO("Como fazer/proceder em situações jurídicas"),
    PRAZO("Prazos processuais e legais"),
    MODELO("Modelos de petições e documentos"),
    JURISPRUDENCIA("Jurisprudência e decisões judiciais"),
    LEGISLACAO("Leis, códigos e normas"),
    CALCULO("Cálculos jurídicos"),
    ORIENTACAO("Orientação geral"),
    GERAL("Consulta geral");
    
    private final String descricao;
    
    TipoConsulta(String descricao) {
        this.descricao = descricao;
    }
    
    public String getDescricao() {
        return descricao;
    }
}
