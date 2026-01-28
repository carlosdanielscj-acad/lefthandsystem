# LeftHand System 🏛️⚖️

Sistema de Assistência Jurídica Inteligente desenvolvido em Java

## 📋 Descrição

O **LeftHand System** é um assistente jurídico virtual projetado para auxiliar advogados, estudantes de direito e cidadãos com informações jurídicas. O sistema utiliza processamento de linguagem natural para interpretar consultas e fornecer respostas relevantes sobre diversas áreas do direito brasileiro.

## 🎯 Funcionalidades

- ✅ Sistema de login e registro de usuários
- ✅ Chat interativo com assistente jurídico
- ✅ Identificação automática de área do direito
- ✅ Análise de tipo de consulta (definição, procedimento, prazo, etc.)
- ✅ Base de conhecimento jurídico extensiva
- ✅ Histórico de conversas
- ✅ Comandos especiais do sistema
- ✅ Suporte para múltiplas áreas do direito

## 📚 Áreas do Direito Cobertas

- Direito Civil
- Direito Penal
- Direito Trabalhista
- Direito Tributário
- Direito Constitucional
- Direito do Consumidor
- Direito de Família
- Direito Digital
- Direito Previdenciário
- E mais...

## 🏗️ Arquitetura

O projeto é organizado em múltiplas classes para facilitar manutenção e escalabilidade:

```
LeftHandSystem/
├── Main.java                    # Classe principal
├── Usuario.java                 # Modelo de usuário
├── UsuarioManager.java          # Gerenciamento de usuários
├── ChatSession.java             # Sessão de chat
├── Mensagem.java                # Modelo de mensagem
├── AssistenteJuridico.java      # Núcleo do assistente
├── AnalisadorConsulta.java      # Análise de linguagem natural
├── BaseConhecimento.java        # Base de dados jurídica
├── AreaDireito.java            # Enum de áreas jurídicas
└── TipoConsulta.java           # Enum de tipos de consulta
```

## 🚀 Como Executar

### No Replit:

1. Crie um novo Repl e selecione **Java** como linguagem
2. Faça upload de todos os arquivos `.java`
3. Configure o arquivo `.replit` (veja abaixo)
4. Clique em "Run"

### Configuração do .replit:

```toml
run = "javac *.java && java Main"
language = "java"
```

### Localmente:

```bash
# Compilar
javac *.java

# Executar
java Main
```

## 💡 Como Usar

### Login:
Ao iniciar, você pode:
- **Opção 1**: Fazer login com email existente
- **Opção 2**: Registrar novo usuário

**Usuários de exemplo:**
- Email: `carlos.silva@adv.com` (Advogado)
- Email: `ana.santos@email.com` (Usuário comum)

### Comandos Disponíveis:
- `/ajuda` ou `/help` - Mostra ajuda
- `/areas` - Lista áreas do direito
- `/historico` - Mostra histórico da conversa
- `/limpar` - Limpa o histórico
- `/sair` - Encerra a sessão

### Exemplos de Consultas:

```
> O que é usucapião?
> Como fazer um divórcio?
> Quais são os prazos para recurso?
> Modelo de petição inicial
> Explique sobre danos morais
> Como proceder em uma reclamatória trabalhista?
```

## 🎨 Recursos do Sistema

### Tipos de Consulta Suportados:
1. **Definições** - Conceitos jurídicos
2. **Procedimentos** - Como fazer/proceder
3. **Prazos** - Prazos processuais e legais
4. **Modelos** - Petições e documentos
5. **Jurisprudência** - Decisões judiciais
6. **Legislação** - Leis e códigos

### Processamento Inteligente:
- Análise de linguagem natural
- Identificação automática de área jurídica
- Classificação do tipo de consulta
- Respostas contextualizadas
- Recomendações personalizadas

## 🔧 Tecnologias

- **Java SE** (Standard Edition)
- **Scanner** para entrada de dados
- **Collections Framework** (HashMap, ArrayList)
- **LocalDateTime** para timestamps
- **UUID** para IDs únicos

## 📝 Estrutura de Dados

### Usuario
```java
- id: String
- nome: String
- email: String
- oab: String
- dataCadastro: LocalDateTime
- tipo: TipoUsuario (ADVOGADO, ESTUDANTE, CONSULENTE)
```

### Mensagem
```java
- id: String
- conteudo: String
- tipo: TipoMensagem (USUARIO, ASSISTENTE, SISTEMA)
- timestamp: LocalDateTime
```

## 🎓 Casos de Uso

1. **Estudantes de Direito**: Consultar definições e conceitos
2. **Advogados**: Verificar prazos e procedimentos
3. **Cidadãos**: Orientação jurídica básica
4. **Pesquisadores**: Acesso rápido a legislação

## ⚠️ Avisos Importantes

- Este sistema fornece **informações gerais** sobre direito
- **NÃO substitui** consulta com advogado
- Sempre busque orientação profissional para casos específicos
- As informações são baseadas na legislação brasileira vigente

## 🔮 Possíveis Expansões Futuras

- [ ] Integração com APIs jurídicas
- [ ] Sistema de busca em jurisprudência real
- [ ] Geração automática de documentos
- [ ] Cálculos jurídicos (alimentos, trabalhistas, etc.)
- [ ] Interface gráfica (GUI)
- [ ] Banco de dados persistente
- [ ] Sistema de chat com múltiplos usuários
- [ ] Exportação de conversas em PDF
- [ ] Integração com IA generativa (Claude API, GPT, etc.)

## 👨‍💻 Desenvolvimento

Projeto desenvolvido com foco em:
- **Modularidade**: Código organizado em classes especializadas
- **Escalabilidade**: Fácil adição de novas funcionalidades
- **Manutenibilidade**: Código limpo e documentado
- **Usabilidade**: Interface intuitiva via linha de comando

## 📄 Licença

Projeto educacional - Livre para uso e modificação

## 🤝 Contribuições

Sugestões e melhorias são bem-vindas!

---

**LeftHand System** - Seu assistente jurídico inteligente 🏛️⚖️
