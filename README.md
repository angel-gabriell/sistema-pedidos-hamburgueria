# Sistema de Pedidos de Hamburgueria

Sistema simples de pedidos para hamburgueria desenvolvido em Java, usando Programação Orientada a Objetos, arquitetura MVC e persistência em arquivos.

## Estrutura

```text
src/
├── controller/
│   └── PedidoController.java
├── model/
│   ├── Cliente.java
│   ├── Produto.java
│   ├── ItemPedido.java
│   └── Pedido.java
├── repository/
│   ├── ProdutoRepository.java
│   └── PedidoRepository.java
└── view/
    └── Main.java
```

## Como executar

No terminal, dentro da pasta do projeto:

```bash
mkdir bin
javac -d bin src/model/*.java src/repository/*.java src/controller/*.java src/view/*.java
java -cp bin view.Main
```

## Funcionalidades

- Cadastrar produto
- Listar produtos
- Criar pedido
- Adicionar produto ao pedido
- Listar pedidos
- Alterar status do pedido
- Salvar e carregar dados em arquivos
