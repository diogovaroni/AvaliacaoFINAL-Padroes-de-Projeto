# 📘 PADRÕES DE PROJETOS — AVALIAÇÃO SEMESTRAL  
**Valor:** 5 pontos  
**Entrega:** 19/11/2025, até 21h50 pelo Blackboard (impreterivelmente)

---

## 📌 Instruções
Responda às questões abaixo implementando as soluções solicitadas em **Java**.  
Armazene suas implementações em um **repositório de código** e envie o **link para o repositório** no Blackboard.

---

## 📝 Questão 1 — (2,5 pontos)

Uma empresa de logística está desenvolvendo um sistema para criar diferentes tipos de relatórios operacionais (**relatório diário**, **relatório semanal**, **relatório emergencial**).  
Cada tipo de relatório possui regras específicas de preparação, como:

- fontes de dados distintas,  
- priorização de métricas,  
- formatos diferentes.

O time deseja projetar o sistema de forma que a criação dos relatórios possa ser **estendida com novos tipos no futuro**, **sem alterar o núcleo do sistema**.

Implemente uma solução em Java que permita ao sistema delegar a criação dos relatórios a uma estrutura **flexível**, **extensível** e **isolada por tipo de relatório**.

📌 **Sua solução deve conter apenas dois tipos de relatórios**,  
mas **deve permitir adicionar novos relatórios sem modificar os existentes**.

---

## 📝 Questão 2 — (2,5 pontos)

Uma plataforma de análise de investimentos precisa calcular o **perfil de risco de clientes** utilizando diferentes abordagens:

- modelo agressivo  
- modelo moderado  
- modelo conservador  

Cada abordagem utiliza:

- fórmulas diferentes,  
- pesos distintos,  
- critérios próprios.

O software deve permitir que o método de cálculo seja escolhido **dinamicamente em tempo de execução**, de acordo com o cliente ou conforme configurado por um consultor.

Implemente uma solução em Java que permita **alternar entre diferentes lógicas de cálculo sem alterar o fluxo principal de análise**, garantindo **flexibilidade** para adicionar novos modelos **sem modificar os existentes**.

---
