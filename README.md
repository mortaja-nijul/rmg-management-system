# RMG Management System

A Java console application for a ready-made garments (RMG) business. It keeps track of garments in stock, customers and their orders, applies discounts and updates stock when an order is placed.

## Features

- Add garments to the inventory and list what is in stock
- Place customer orders with automatic discount calculation
- Update garment stock after each order
- Show a detailed order summary and confirmation
- Validate user input in every menu

## Design

The program is built with object-oriented programming. Each part of the business is its own class:

| Class | Role |
|---|---|
| `Garment` | An item for sale, with price and stock |
| `Fabric` | Fabric used in production |
| `Supplier` | Who supplies fabrics |
| `Customer` | A buyer and their orders |
| `Order` | Items ordered, totals and discount |
| `Inventory` | Stores and updates the garment stock |
| `Rmg` | Main menu and program entry point |

## Menu

```
1. Add Garment to Inventory
2. View Garments in Inventory
3. Add Order
4. View Customer Orders
5. Exit
```

## Run

Requires JDK 22 and Maven.

```bash
mvn compile exec:java
```

## Tech

Java · Maven · Object-oriented programming

## Author

[Khandokar Mortaja Nijul](https://github.com/mortaja-nijul) · Daffodil International University
