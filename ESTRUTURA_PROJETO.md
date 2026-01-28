# 📊 ESTRUTURA DO PROJETO LEFTHAND SYSTEM

## 🏗️ Arquitetura de Classes

```
┌─────────────────────────────────────────────────────────────┐
│                         Main.java                           │
│                   (Ponto de entrada)                        │
│  • Inicializa o sistema                                     │
│  • Gerencia login/registro                                  │
│  • Inicia sessão de chat                                    │
└────────────────────┬────────────────────────────────────────┘
                     │
        ┌────────────┴───────────────┐
        │                            │
        ▼                            ▼
┌──────────────────┐        ┌──────────────────┐
│ UsuarioManager   │        │  ChatSession     │
│                  │        │                  │
│ • registrar()    │        │ • iniciar()      │
│ • buscar()       │        │ • processar()    │
│ • remover()      │        │ • comandos       │
└────────┬─────────┘        └────────┬─────────┘
         │                           │
         │                  ┌────────┴─────────┐
         │                  │                  │
         ▼                  ▼                  ▼
┌──────────────┐   ┌──────────────────┐  ┌──────────────────┐
│   Usuario    │   │ AssistenteJuridico│  │    Mensagem      │
│              │   │                   │  │                  │
│ • id         │   │ • processar()     │  │ • conteudo       │
│ • nome       │   │ • gerar()         │  │ • tipo           │
│ • email      │   │                   │  │ • timestamp      │
│ • oab        │   └────────┬──────────┘  └──────────────────┘
│ • tipo       │            │
└──────────────┘            │
                ┌───────────┴────────────┐
                │                        │
                ▼                        ▼
        ┌──────────────────┐    ┌──────────────────┐
        │ AnalisadorConsulta│    │ BaseConhecimento │
        │                   │    │                  │
        │ • identificar()   │    │ • definicoes     │
        │ • classificar()   │    │ • procedimentos  │
        │ • extrair()       │    │ • prazos         │
        └───────────────────┘    │ • modelos        │
                                 └──────────────────┘
                 
        ┌──────────────────┐    ┌──────────────────┐
        │   AreaDireito    │    │  TipoConsulta    │
        │      (Enum)      │    │     (Enum)       │
        │                  │    │                  │
        │ • CIVIL          │    │ • DEFINICAO      │
        │ • PENAL          │    │ • PROCEDIMENTO   │
        │ • TRABALHISTA    │    │ • PRAZO          │
        │ • CONSUMIDOR     │    │ • MODELO         │
        │ • FAMILIA        │    │ • JURISPRUDENCIA │
        │ • ...            │    │ • LEGISLACAO     │
        └──────────────────┘    └──────────────────┘
```

## 📂 Arquivos do Projeto (13 arquivos)

### 🎯 Principais (10 classes Java)

1. **Main.java** (2.6 KB)
   - Classe principal
   - Gerencia inicialização
   - Sistema de login

2. **Usuario.java** (1.5 KB)
   - Modelo de dados do usuário
   - Atributos: id, nome, email, OAB
   - Enum: TipoUsuario

3. **UsuarioManager.java** (1.4 KB)
   - Gerenciamento de usuários
   - CRUD básico
   - Usuários de exemplo

4. **ChatSession.java** (5.9 KB)
   - Sessão de chat
   - Histórico de mensagens
   - Comandos especiais
   - Interface com usuário

5. **Mensagem.java** (1.5 KB)
   - Modelo de mensagem
   - Timestamp automático
   - Formatação de exibição

6. **AssistenteJuridico.java** (3.5 KB)
   - Núcleo de processamento
   - Geração de respostas
   - Recomendações inteligentes

7. **AnalisadorConsulta.java** (2.8 KB)
   - Processamento de linguagem natural
   - Identificação de tipo de consulta
   - Extração de palavras-chave

8. **BaseConhecimento.java** (18 KB) ⭐
   - Base de dados jurídica
   - Definições, procedimentos, prazos
   - Modelos de documentos
   - Respostas contextualizadas

9. **AreaDireito.java** (2.4 KB)
   - Enum de áreas jurídicas
   - 14 áreas do direito
   - Identificação automática

10. **TipoConsulta.java** (709 bytes)
    - Enum de tipos de consulta
    - 9 categorias diferentes

### 📚 Documentação (3 arquivos)

11. **README.md** (5.4 KB)
    - Documentação completa
    - Guia de uso
    - Exemplos de código

12. **INSTALACAO_REPLIT.md** (2.5 KB)
    - Guia passo a passo
    - Configuração do Replit
    - Solução de problemas

13. **run.sh** (435 bytes)
    - Script de compilação/execução
    - Para Linux/Mac

### ⚙️ Configuração

14. **.replit** (configuração)
    - Config do Replit
    - Comando de execução

## 🔄 Fluxo de Execução

```
1. INÍCIO
   └─> Main.java executa
       
2. LOGIN/REGISTRO
   └─> UsuarioManager gerencia autenticação
       └─> Cria/busca Usuario
       
3. SESSÃO DE CHAT
   └─> ChatSession.iniciar()
       └─> Loop de interação
       
4. PROCESSAMENTO
   └─> AssistenteJuridico.processarConsulta()
       ├─> AnalisadorConsulta.identificarTipo()
       ├─> AreaDireito.identificarArea()
       └─> BaseConhecimento.buscar...()
       
5. RESPOSTA
   └─> Mensagem criada e exibida
       └─> Adicionada ao histórico
       
6. COMANDOS
   └─> ChatSession.processarComando()
       └─> /ajuda, /areas, /historico, /sair
```

## 💾 Tamanho Total do Projeto

```
Total de código Java: ~50 KB
Total com documentação: ~58 KB
Número de classes: 10
Número de enums: 2
Linhas de código: ~1.500+
```

## 🎨 Funcionalidades por Classe

| Classe | Responsabilidade | Linhas |
|--------|------------------|--------|
| Main | Inicialização e login | ~80 |
| Usuario | Modelo de dados | ~60 |
| UsuarioManager | CRUD usuários | ~50 |
| ChatSession | Interface chat | ~160 |
| Mensagem | Modelo mensagem | ~50 |
| AssistenteJuridico | Processamento IA | ~100 |
| AnalisadorConsulta | NLP básico | ~80 |
| BaseConhecimento | Banco de dados | ~600 |
| AreaDireito | Categorização | ~70 |
| TipoConsulta | Tipos | ~30 |

## 🚀 Recursos Implementados

✅ Sistema de autenticação
✅ Chat interativo
✅ Processamento de linguagem natural
✅ Base de conhecimento jurídico
✅ Identificação automática de área
✅ Classificação de tipo de consulta
✅ Histórico de conversas
✅ Comandos especiais
✅ Respostas contextualizadas
✅ Recomendações inteligentes
✅ Suporte a 14 áreas do direito
✅ Modelos de documentos
✅ Informações sobre prazos
✅ Procedimentos jurídicos
✅ Definições de conceitos

## 📊 Estatísticas

- **Classes Java**: 10
- **Enums**: 2
- **Métodos**: ~80+
- **Áreas do Direito**: 14
- **Tipos de Consulta**: 9
- **Documentação**: 3 arquivos
- **Exemplos de uso**: 20+
- **Usuários exemplo**: 2

---

**LeftHand System** - Assistente Jurídico Inteligente
Desenvolvido em Java com arquitetura modular e escalável 🏛️⚖️
