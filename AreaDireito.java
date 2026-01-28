/**
 * Enum que representa as principais áreas do Direito
 */
public enum AreaDireito {
    CIVIL("Direito Civil"),
    PENAL("Direito Penal"),
    TRABALHISTA("Direito Trabalhista"),
    TRIBUTARIO("Direito Tributário"),
    CONSTITUCIONAL("Direito Constitucional"),
    ADMINISTRATIVO("Direito Administrativo"),
    EMPRESARIAL("Direito Empresarial"),
    CONSUMIDOR("Direito do Consumidor"),
    FAMILIA("Direito de Família"),
    AMBIENTAL("Direito Ambiental"),
    PREVIDENCIARIO("Direito Previdenciário"),
    ELEITORAL("Direito Eleitoral"),
    DIGITAL("Direito Digital"),
    IMOBILIARIO("Direito Imobiliário");
    
    private final String nome;
    
    AreaDireito(String nome) {
        this.nome = nome;
    }
    
    public String getNome() {
        return nome;
    }
    
    public static AreaDireito identificarArea(String texto) {
        texto = texto.toLowerCase();
        
        if (texto.contains("civil") || texto.contains("contrato") || texto.contains("obrigação")) {
            return CIVIL;
        } else if (texto.contains("penal") || texto.contains("crime") || texto.contains("delito")) {
            return PENAL;
        } else if (texto.contains("trabalh") || texto.contains("clt") || texto.contains("emprego")) {
            return TRABALHISTA;
        } else if (texto.contains("tribut") || texto.contains("imposto") || texto.contains("fiscal")) {
            return TRIBUTARIO;
        } else if (texto.contains("constitucional") || texto.contains("constituição")) {
            return CONSTITUCIONAL;
        } else if (texto.contains("consumidor") || texto.contains("cdc")) {
            return CONSUMIDOR;
        } else if (texto.contains("família") || texto.contains("divórcio") || texto.contains("pensão")) {
            return FAMILIA;
        } else if (texto.contains("ambiental") || texto.contains("meio ambiente")) {
            return AMBIENTAL;
        } else if (texto.contains("previdenc") || texto.contains("inss") || texto.contains("aposentadoria")) {
            return PREVIDENCIARIO;
        } else if (texto.contains("digital") || texto.contains("internet") || texto.contains("lgpd")) {
            return DIGITAL;
        } else if (texto.contains("imóvel") || texto.contains("imobiliário") || texto.contains("propriedade")) {
            return IMOBILIARIO;
        }
        
        return CIVIL; // Padrão
    }
}
