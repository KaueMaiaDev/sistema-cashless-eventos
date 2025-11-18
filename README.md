# 🎫 Sistema Cashless para Eventos

> Simulador de alta fidelidade de um sistema de pagamentos digitais (*cashless*) para grandes eventos. Foca na lógica financeira de comandas eletrônicas, cashback dinâmico e processamento híbrido de saldo.

![Java](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![IntelliJ IDEA](https://img.shields.io/badge/IntelliJ_IDEA-000000.svg?style=for-the-badge&logo=intellij-idea&logoColor=white)

## 🎯 Objetivo do Projeto
Simular o *core business* de empresas de tecnologia para eventos (como a ZIG), criando um sistema robusto via console que gerencia o ciclo de vida financeiro de um cliente: **Ativação -> Recarga -> Consumo Inteligente -> Extrato**.

## 🔥 Diferenciais e Regras de Negócio

O sistema vai além de um CRUD simples, implementando lógicas financeiras complexas:

### 1. 💳 Smart Payment (Pagamento Híbrido)
Implementação de um algoritmo de prioridade de saldo para beneficiar o usuário:
* O sistema verifica se a **soma** dos saldos (Real + Bônus) é suficiente.
* Ao comprar, consome **prioritariamente** 100% do Saldo de Bônus (Cashback).
* Apenas o valor restante é debitado do Saldo Real (Dinheiro).

### 2. 🔄 Cashback Dinâmico (Strategy Pattern via Enum)
A bonificação é calculada automaticamente baseada na categoria do produto, garantindo escalabilidade:
* 🍻 **Bebidas:** 10% de Cashback.
* 🍔 **Comidas:** 5% de Cashback.
* 🧢 **Souvenirs:** 2% de Cashback.

### 3. 🛡️ Robustez e Segurança
* **Tratamento de Erros:** Uso de `try/catch` para blindar o sistema contra *inputs* inválidos do usuário, evitando o fechamento abrupto da aplicação.
* **Tipagem Forte:** Uso de `Enums` para categorias, eliminando "Magic Strings" e garantindo integridade dos dados.

### 4. 📜 Rastreabilidade
Geração automática de um **Extrato Detalhado** (`List<Transacao>`), registrando cada operação financeira com descrição e valor para auditoria.

---

## 🛠️ Tecnologias Aplicadas

* **Java (JDK 21)**
* **POO Avançada:** Encapsulamento, Polimorfismo e Composição.
* **Collections:** Manipulação de `ArrayList` para histórico de transações.
* **Clean Code:** Nomenclatura semântica e separação de responsabilidades (`Model` vs `Main`).

---

## 🖥️ Exemplo de Execução

```text
--- MENU PRINCIPAL ---
1. Consultar Saldo
2. Fazer Recarga
3. Loja do Evento
4. Ver Extrato
(...)
Escolha uma opção: 3

--- LOJA DO EVENTO ---
--- Bebidas (10% Cashback) ---
1. Cerveja IPA - R$ 18.0
2. Gin Tônica - R$ 35.0
(...)
Digite o número do item para comprar: 1

Compra realizada: Cerveja IPA
Novo Saldo Real: R$ 32.00
Novo Saldo Bônus: R$ 1.80
Cashback gerado: R$ 1.80
