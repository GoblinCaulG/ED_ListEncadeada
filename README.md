![Java](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=java&logoColor=white)
![GitHub](https://img.shields.io/badge/GitHub-Repository-black?style=for-the-badge&logo=github)
![Status](https://img.shields.io/badge/status-Completo-brightgreen?style=for-the-badge)
![Estrutura de Dados](https://img.shields.io/badge/Estrutura%20de%20Dados-Lista%20Encadeada-blue?style=for-the-badge)

# 🔗 ED — Implementação de Lista Encadeada em Java

Este projeto apresenta a implementação de uma **Lista Encadeada (Linked List)** em Java.

A estrutura foi desenvolvida manualmente, sem o uso de coleções prontas como `LinkedList`, com o objetivo de aplicar conceitos fundamentais de **Estrutura de Dados**.

---

# 🧠 Estrutura do Projeto

## 📌 Interface (TAD)
Arquivo: `LinkedListTAD.java`

Define o contrato da estrutura:

- Inserção
- Remoção
- Busca
- Atualização
- Percurso da lista
- Operações extras (merge, ordenação)

---

## ⚙️ Implementação
Arquivo: `MyLinkedList.java`

Responsável pela implementação da lista encadeada.

### 🔹 Estrutura Interna:
- `Node<T> head`
- `Node<T> tail`
- `int size`

### 🔹 Classe Interna:
```java
private static class Node<T> {
    T element;
    Node<T> next;
}
```

---

## 🖥️ Aplicação (Menu)
Arquivo: `main.java`

Permite interação via terminal e contém testes:

- Criação de listas
- Inserções
- Remoções
- Intercalação de listas
- Execução de testes automáticos

---

# 🚀 Funcionalidades

## ➕ Inserção
- `addFirst(T element)`
- `addLast(T element)`
- `insertAt(int pos, T element)`
- `addSorted(T element)`

## ➖ Remoção
- `removeFirst()`
- `removeLast()`
- `removeAt(int pos)`
- `remove(T element)`

## 🔍 Busca
- `find(T element)`
- `get(int pos)`
- `size()`

## 🔄 Atualização
- `set(int pos, T element)`

## 🔀 Operações Especiais
- `mergeSorted(MyLinkedList<T> other)`

## 🧹 Controle
- `isEmpty()`
- `clear()`
- `display()`

---

# 🧠 Conceitos Aplicados

- Lista Encadeada (Linked List)
- Tipo Abstrato de Dados (TAD)
- Ponteiros (referências)
- Alocação dinâmica
- Encapsulamento
- Manipulação de nós

---

# ⚙️ Tecnologias

- Java (JDK 17+)
- IntelliJ IDEA
- Git
- GitHub

---

# ▶️ Como Executar

1. Clonar o repositório:

```
git clone https://github.com/SEU-USUARIO/LinkedListJava.git
```

2. Entrar na pasta:

```
cd LinkedListJava
```

3. Compilar:

```
javac *.java
```

4. Executar:

```
java main
```

---

# 🎯 Objetivo

Projeto acadêmico com foco em:

- Estruturas de dados dinâmicas
- Manipulação de ponteiros
- Lógica de programação
- Implementação manual

---

# 💡 Diferenciais

- Implementação manual (sem LinkedList pronta)
- Uso de TAD (interface + implementação)
- Lista genérica (`<T>`)
- Operação de merge entre listas
- Menu interativo
- Tratamento de erros

---

# 👨‍💻 Autor

Carlos Sales
