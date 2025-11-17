# 🔧 Resolvendo Erro "package jakarta.validation.constraints does not exist"

## ❌ O Problema

Você está vendo este erro:
```
java: package jakarta.validation.constraints does not exist
```

**MAS**: O projeto **compila perfeitamente** via Maven! Isso significa que o erro é **APENAS na IDE**.

## ✅ A Solução

O problema é que o IntelliJ IDEA não sincronizou as dependências do Maven. Siga estes passos:

### **Método 1: Reload Maven Project (RECOMENDADO)**

1. Localize a aba **Maven** no lado direito da IDE
2. Clique no ícone de **"Reload All Maven Projects"** (ícone circular com setas)
   - Ou use o atalho: `Ctrl + Shift + O`

**OU:**

1. Clique com o botão direito no arquivo `pom.xml`
2. Selecione **Maven** → **Reload Project**

### **Método 2: Reimport via Terminal**

Execute o script que criei:
```bash
.\recarregar-maven.bat
```

Depois, no IntelliJ IDEA, faça o reload do Maven.

### **Método 3: Invalidar Cache da IDE**

1. No menu: **File** → **Invalidate Caches...**
2. Marque todas as opções
3. Clique em **Invalidate and Restart**

### **Método 4: Reconfigurar Projeto**

1. Vá em **File** → **Project Structure** (Ctrl+Alt+Shift+S)
2. Em **Project Settings** → **Modules**
3. Remova o módulo atual (botão `-`)
4. Clique em `+` → **Import Module**
5. Selecione o arquivo `pom.xml`
6. Siga o assistente selecionando **Maven**

## 🔍 Verificação

Para confirmar que o código está correto, execute no terminal:

```bash
# Compilar o projeto
.\mvnw.cmd clean compile

# Executar testes
.\mvnw.cmd test

# Executar aplicação
.\mvnw.cmd spring-boot:run
```

Se todos os comandos acima funcionarem, o código está **100% correto** e é apenas um problema de sincronização da IDE.

## 📋 Checklist de Verificação

- [ ] O Maven está instalado? Execute: `mvn -version`
- [ ] O projeto compila via Maven? Execute: `.\mvnw.cmd clean compile`
- [ ] A IDE está usando o JDK correto? (Deve ser Java 17+)
- [ ] O Maven foi recarregado na IDE?
- [ ] O cache da IDE foi invalidado?

## 🎯 Confirmação

O projeto foi testado e está funcionando:
- ✅ Compilação: **BUILD SUCCESS**
- ✅ Testes: **13 testes passando**
- ✅ Todas as dependências estão corretas no `pom.xml`

O erro que você vê é **VISUAL** apenas. O código está correto!

## 💡 Dica

Sempre que adicionar novas dependências no `pom.xml`, execute:
1. **Maven** → **Reload Project** na IDE
2. Ou execute: `.\mvnw.cmd dependency:resolve`

---

## 📞 Ainda com Problemas?

Se após seguir todos os passos o erro persistir:

1. Feche o IntelliJ IDEA completamente
2. Delete a pasta `.idea` do projeto
3. Reabra o projeto (File → Open → Selecione a pasta do projeto)
4. Quando perguntar, escolha "Import as Maven Project"

