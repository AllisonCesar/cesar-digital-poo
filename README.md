# César Digital (Java)

Este projeto é uma aplicação simples em Java criada **com o intuito de praticar e consolidar conhecimentos em Programação Orientada a Objetos (POO)**.  
Ele simula o funcionamento básico de um banco, com diferentes tipos de contas, clientes e operações.

## 🚀 Funcionalidades
- Criar clientes
- Criar contas correntes e poupanças
- Depositar e sacar valores
- Aplicar rendimento em contas poupança
- Usar limite em contas correntes
- Gerenciar contas em um banco (listar e buscar)

## 🛠 Estrutura do projeto
- `Cliente` → Representa o titular da conta
- `ContaBancaria` (abstrata) → Classe base para todas as contas
- `ContaCorrente` → Conta com limite de crédito
- `ContaPoupanca` → Conta com rendimento
- `Banco` → Armazena e gerencia várias contas
- `Main` → Classe principal para executar testes e operações
