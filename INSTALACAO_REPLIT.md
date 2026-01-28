# 🚀 GUIA DE INSTALAÇÃO - REPLIT

## Passo 1: Criar Novo Repl

1. Acesse [Replit.com](https://replit.com)
2. Clique em "+ Create Repl"
3. Selecione **Java** como template
4. Nomeie seu projeto como "LeftHandSystem"
5. Clique em "Create Repl"

## Passo 2: Fazer Upload dos Arquivos

Faça upload de todos os arquivos `.java`:

- ✅ Main.java
- ✅ Usuario.java
- ✅ UsuarioManager.java
- ✅ ChatSession.java
- ✅ Mensagem.java
- ✅ AssistenteJuridico.java
- ✅ AnalisadorConsulta.java
- ✅ BaseConhecimento.java
- ✅ AreaDireito.java
- ✅ TipoConsulta.java

**Como fazer upload:**
- Clique nos três pontos ao lado de "Files"
- Selecione "Upload file"
- Escolha todos os arquivos `.java`

## Passo 3: Configurar o Arquivo .replit

Crie ou edite o arquivo `.replit` com o seguinte conteúdo:

```toml
run = "javac *.java && java Main"
language = "java"
```

## Passo 4: Executar

Clique no botão **"Run"** ▶️ no topo da tela

O sistema irá:
1. Compilar todos os arquivos Java
2. Executar a classe Main
3. Exibir o menu de login

## 🎯 Primeiro Uso

### Login com usuário de exemplo:

**Opção 1 - Fazer login:**
```
Email: carlos.silva@adv.com
```
ou
```
Email: ana.santos@email.com
```

**Opção 2 - Registrar novo usuário:**
```
Nome: Seu Nome
Email: seu@email.com
OAB: Seu número (opcional)
```

## 💬 Testando o Sistema

Após o login, experimente estas consultas:

```
> O que é usucapião?
> Como fazer um divórcio?
> Quais são os prazos para recurso?
> Modelo de petição inicial
> /ajuda
> /areas
```

## 🐛 Solução de Problemas

### Erro de compilação?
- Verifique se todos os arquivos `.java` foram enviados
- Certifique-se que não há arquivos duplicados
- Verifique se os nomes dos arquivos estão corretos

### Programa não inicia?
- Verifique o arquivo `.replit`
- Tente executar manualmente: `javac *.java && java Main`

### Console não aceita entrada?
- Use a aba "Console" no Replit
- Certifique-se que o programa está aguardando entrada

## 📱 Alternativa: Executar Localmente

Se preferir rodar no seu computador:

### Windows:
```cmd
javac *.java
java Main
```

### Linux/Mac:
```bash
chmod +x run.sh
./run.sh
```
ou
```bash
javac *.java
java Main
```

## 🎓 Recursos Adicionais

- **Documentação completa**: Veja README.md
- **Comandos disponíveis**: Digite `/ajuda` no chat
- **Áreas cobertas**: Digite `/areas` no chat

---

**LeftHand System** - Assistente Jurídico Inteligente 🏛️⚖️

Desenvolvido com ♥️ em Java
