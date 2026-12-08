# Controle de Entregas — Java

Sistema simples em Java para a rotina de operações e logística: cadastrar entregas, atualizar o status e gerar um resumo do dia.

## O que o projeto mostra

- Java puro, sem frameworks
- Listas (`ArrayList`), enum, classes e métodos
- Menu interativo no terminal
- Validação de entrada do usuário
- Resumo com contagem por status (pendente, em rota, entregue)

## Como rodar

```bash
javac src/Main.java -d out
java -cp out Main
```

## Funcionalidades

1. Listar entregas
2. Cadastrar entrega (código, destinatário, cidade)
3. Atualizar status (pendente → em rota → entregue)
4. Resumo do dia (total, entregues, em rota, pendentes)

## Próximos passos

- Salvar as entregas em arquivo
- Adicionar busca por código ou cidade
- Criar versão com interface web ou banco de dados

---

Projeto de portfólio de Rhalldney Santos — Assistente de Operações e Logística, estudante de ADS no SENAC Porto Digital.
