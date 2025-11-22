# Agenda Eletrônica - Trabalho de Programação Orientada a Objetos

**Disciplina:** Programação II  
**Professor:** Augusto César Ferreira de Miranda Oliveira    
**Data de entrega:** 22/11/2025  

## Integrantes da Equipe
1. AMANDA SILVINO DE MOURA SILVA   
2. CLEYTON ESLEY GOMES FERREIRA   
3. DÉBORA POLIANA DA SILVA
4. KEYLLA PRISCILA  
5. MIRELLA RABELLO BEZERRA

## Descrição do Projeto
Agenda eletrônica completa desenvolvida em Java com os seguintes requisitos atendidos:

- Classes com encapsulamento total  
- Uso eficiente de coleções (`HashMap` + `ArrayList`)  
- Exceções personalizadas (`ContatoExistenteException`, `ContatoNaoEncontradoException`)  
- Persistência de dados em arquivo CSV (leitura e escrita automática)  
- Interface de console interativa com menu completo  
- Ordenação alfabética automática dos contatos  
- Busca por domínio de e-mail  
- Tratamento completo de erros e validações

## Estrutura do Projeto
src/
└── agenda/
├── Contato.java
├── Agenda.java                  (interface)
├── AgendaManager.java            (lógica principal)
├── AgendaCSV.java                (persistência em CSV)
├── AgendaApplication.java        (classe main com menu)
└── exceptions/
├── ContatoExistenteException.java
└── ContatoNaoEncontradoException.java

## Como Compilar e Executar

### Opção 1 - Pelo terminal (recomendado)
```bash
# Na pasta raiz do projeto
javac -d . src/agenda/*.java src/agenda/exceptions/*.java
java agenda.AgendaApplication