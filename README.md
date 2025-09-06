# 🛒 Order Management System

Este projeto é um sistema simples de gerenciamento de pedidos em **Java**, implementando conceitos de **POO (Programação Orientada a Objetos)** como:
- Classes e Objetos
- Enumerações
- Associação entre classes
- Listas e composição
- Sobrescrita de métodos (`toString`, `subTotal`, etc.)
- Utilização da classe Stringbuilder

O programa permite cadastrar clientes, criar pedidos com múltiplos itens e exibir um **resumo detalhado do pedido**.

---

## Diagrama de classes
![Order_DiagramClass.png](diagrams/Order_DiagramClass.png)

## Diagrama de Objetos
![Order_DiagramObjects.png](diagrams/Order_DiagramObjects.png)

## Input
```
Enter client Data:
name: Samuel Monteiro
Email: samuel@gmail.com
Birth Date (DD/MM/YYYY): 19/01/2005

Enter order data:
Status: PROCESSING
How many items to this order? 2

Enter #1 item data:
Product name: TV
Product price: 1000.00
Quantity: 1

Enter #2 item data:
Product name: Mouse
Product price: 40.00
Quantity: 2
```

## Output
```
ORDER SUMMARY: 
Order moment: Sat Sep 06 02:15:00 BRT 2025
Order Status: PROCESSING
Client: Samuel Monteiro (19/01/2005) - samuel@gmail.com
Order items: 
TV, $1000.00, quantity: 1, subtotal: $1000.00
Mouse, $40.00, quantity: 2, subtotal: $80.00
Total price: $1080.00
```