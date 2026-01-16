# 📡 Chat RMI – Java 17

## 👨‍💻 Autor

George Azevedo de Oliveira

---

## 📘 Descrição do Projeto

Este trabalho foi desenvolvido em **duas etapas principais**:

1. **HelloRMI**: implementação inicial para compreensão do funcionamento do Java RMI, validação da comunicação remota e configuração do ambiente.
2. **Chat RMI**: evolução do HelloRMI para um sistema de chat distribuído, atendendo a todos os requisitos do laboratório.

---

## 🔰 Etapa 1 — HelloRMI

O **HelloRMI** tem como objetivo demonstrar os conceitos básicos do Java RMI, incluindo:

* Criação de uma **interface remota**
* Implementação de um **servidor RMI**
* Criação de um **cliente RMI**
* Chamada de métodos remotos síncronos

### 📁 Estrutura do HelloRMI

```
hellormi/
 ├─ Cliente.java
 ├─ Servidor.java
 ├─ ServidorRemoto.java
 └─ bin/
```

### 🧪 Funcionamento

* O servidor disponibiliza métodos remotos simples, como:

  * envio de mensagem para o servidor
  * retorno da data/hora atual
* O cliente localiza o servidor via RMI Registry e executa chamadas remotas

### ▶️ Como executar o HelloRMI

Compilação:

```powershell
javac -d bin *.java
```

Execução do servidor:

```powershell
java -cp bin Servidor
```

Execução do cliente:

```powershell
java -cp bin Cliente
```

Saída esperada no servidor:

```
Servidor RMI rodando (Java 17)...
Mensagem recebida: Hello, fellows!!!!
```

### ☕ Observações sobre o Java 17

* Não é necessário utilizar o comando `rmic`
* Os stubs são gerados dinamicamente pela JVM
* Não é obrigatório o uso de `SecurityManager` ou `rmi.policy` para execução local

---

## 🚀 Etapa 2 — Chat RMI

Este projeto implementa um **chat simples utilizando Java RMI**, desenvolvido como parte de um laboratório da disciplina. O sistema segue uma **arquitetura híbrida**, combinando o modelo **Cliente/Servidor** para registro e descoberta de usuários e **P2P (Peer-to-Peer)** para comunicação direta entre clientes.

A aplicação funciona inteiramente via **terminal** e é **compatível com Java 17**, utilizando geração dinâmica de stubs (sem uso do `rmic`).

---

## 🎯 Objetivos do Laboratório

O chat atende aos seguintes requisitos:

* **(a)** Servidor central controla os clientes ativos
* **(b)** Cada cliente se registra com um `@` único
* **(c)** Servidor mantém registro dos clientes conectados
* **(d)** Clientes consultam o servidor para descobrir outros clientes
* **(e)** Comunicação direta entre clientes (P2P) de forma transparente
* **(f)** Troca de mensagens de texto entre clientes
* **(g)** Comunicação em sala com envio broadcast das mensagens

---

## 🧠 Arquitetura do Sistema

* **Servidor RMI**

  * Registra clientes ativos
  * Fornece lista e busca de clientes
  * Realiza broadcast de mensagens da sala

* **Clientes RMI**

  * Registram-se no servidor com um `@`
  * Comunicam-se diretamente entre si (P2P)
  * Recebem mensagens via callback RMI

> A comunicação é **síncrona e transiente**, conforme o modelo do Java RMI.

---

## 📁 Estrutura do Projeto

```
chat/
 ├─ ClienteImpl.java
 ├─ ClienteMain.java
 ├─ ClienteRemoto.java
 ├─ ServidorMain.java
 ├─ ServidorRemoto.java
 └─ bin/
     └─ chat/
         ├─ *.class
```

Todos os arquivos pertencem ao pacote:

```
package chat;
```

---

## ▶️ Como Compilar

No diretório do projeto:

```powershell
javac -d bin *.java
```

---

## ▶️ Como Executar

### 1️⃣ Iniciar o servidor

```powershell
java -cp bin chat.ServidorMain
```

Saída esperada:

```
Servidor de chat RMI ativo...
```

---

### 2️⃣ Iniciar clientes (em outros terminais)

```powershell
java -cp bin chat.ClienteMain
```

Digite um `@` único para cada cliente.

---

## 💬 Funcionalidades do Cliente

Menu disponível no terminal:

```
1 - Sala (mensagem broadcast)
2 - Mensagem privada (P2P)
3 - Listar clientes ativos
```

* **Sala:** mensagem enviada para todos os clientes
* **Privado:** comunicação direta entre dois clientes
* **Listagem:** consulta ao servidor RMI

---

## ☕ Versão do Java

* Java **17**
* Uso de **stubs gerados dinamicamente** (sem `rmic`)
* Não utiliza `SecurityManager` nem `rmi.policy`

---

## 🧪 Observações Importantes

* Caso dois clientes tentem usar o mesmo `@`, o servidor rejeita o cadastro
* Se um cliente não estiver ativo, não é possível iniciar comunicação direta
* O sistema não persiste mensagens (comunicação transiente)

---

## 📝 Considerações Finais

O projeto demonstra o uso prático do Java RMI, evidenciando:

* Comunicação distribuída
* Arquitetura híbrida Cliente/Servidor + P2P
* Uso de callbacks remotos

Atende integralmente aos requisitos propostos no laboratório.

---

## 🖼️ Evidências de Execução (Imagens)

Esta seção apresenta **capturas de tela** que comprovam a execução correta do projeto, tanto na etapa **HelloRMI** quanto no **Chat RMI**.

### 🔰 HelloRMI



#### - Execução do cliente RMI

![Servidor HelloRMI em execução](imagens/01.png)


#### - Execução do servidor RMI
#### - Mensagem recebida pelo servidor

![Servidor HelloRMI em execução](imagens/02.png)


### 🚀 Chat RMI

* Servidor de chat RMI em execução
* Conexão de múltiplos clientes
* Listagem de clientes ativos
* Envio de mensagem privada (P2P)
* Envio de mensagem na sala (broadcast)

![Servidor HelloRMI em execução](imagens/03.png)

![Servidor HelloRMI em execução](imagens/04.png)

![Servidor HelloRMI em execução](imagens/06.png)

![Servidor HelloRMI em execução](imagens/07.png)

> As imagens demonstram o funcionamento correto do sistema e validam os requisitos propostos no laboratório.

---
