# Sistema de Chamados de Suporte 

Este projeto em Java era para ter sido públicado bem antes, porém eu estava fazendo algunas atualizações nele. É de nível básico, para praticar lógica de programação e listas. Tem tambem um CRUD completo (Create, Read, Update, Delete), com os dados guardados na memória enquanto o programa está rodando.

## Funcionalidades


Create: abrir chamado (título, descrição, prioridade)
Read: listar todos os chamados / buscar por título
Update: atualizar status do chamado (Aberto / Em andamento / Fechado)
Delete: remover chamado
Relatório de chamados: total por status e por prioridade


## Tecnologias


Java (sem dependências externas — roda só com o JDK)


## Pré-requisitos


Java JDK instalado (adoptium.net)


## Como rodar (IntelliJ IDEA)


Abra o IntelliJ e clique em New Project
Escolha Java como linguagem e selecione um JDK instalado (se não tiver nenhum, o IntelliJ oferece a opção de baixar um)
Copie o arquivo para dentro da pasta src do projeto criado. Abra o arquivo e clique na seta verde ao lado de public class App (ou pressione Shift + F10) para rodar o menu do programa aparece no painel Run, na parte de baixo do IntelliJ — é só clicar dentro dele e digitar as respostas normalmente


## Exemplo de uso

===== SISTEMA DE CHAMADOS DE SUPORTE =====
1 - Abrir chamado
2 - Listar chamados
3 - Buscar chamado por titulo
4 - Atualizar status do chamado
5 - Remover chamado
6 - Relatorio de chamados
7 - Sair
Escolha uma opcao:

## Como os dados são guardados

Cada informação do chamado fica numa lista separada (titulos, descricoes, prioridades, status), todas na mesma posição (índice). Ou seja, o chamado na posição 0 de titulos é o mesmo da posição 0 de descricoes, prioridades e status.

## O que o projeto pratica


Estruturas condicionais (switch)
Loop (do...while, for)
Métodos
Listas (ArrayList)
Tratamento simples de entrada inválida

Desenvolvi esse projeto como parte dos estudos de lógica de programação.
