<div align="center">

# RMG Management System

**Stock and orders for a garments business, in the terminal**

A Java console program for a ready-made garments (RMG) seller. Add garments, take an order with a discount, and the stock goes down by itself.

<a href="https://nijul.vercel.app"><img src="https://img.shields.io/badge/Portfolio-16181B?style=for-the-badge&logo=vercel&logoColor=white" alt="Portfolio"></a>

<img src="https://img.shields.io/badge/Java-22-B45309?style=for-the-badge&logo=openjdk&logoColor=white" alt="Java">
<img src="https://img.shields.io/badge/Maven-A21C4B?style=for-the-badge&logo=apachemaven&logoColor=white" alt="Maven">
<img src="https://img.shields.io/badge/OOP-7%20classes-334155?style=for-the-badge" alt="Object-oriented programming">

</div>

---

<p align="center"><img src="docs/order.png" width="85%" alt="An order for three polo shirts with a 10% discount, then the list of orders"></p>

## About

I wrote this to practise object-oriented programming. Each part of the business is a class with one job, and the menu brings them together.

## Features

| | |
|---|---|
| **Stock** | Add a garment with its size, colour, price and quantity, and see what is left |
| **Orders** | Put several garments in one order. More than the stock is refused |
| **Discount** | One percentage for the whole order, shown for each item |
| **Confirm** | See the total before saying yes. Say no, and the items go back into stock |
| **Input check** | A letter in place of a number, a minus amount or a used ID is refused, and the program asks again |
| **Order list** | Every order with its date, items and total |

## Classes

| Class | What it does |
|---|---|
| `Garment` | An item for sale. Works out its price after a discount |
| `Inventory` | Holds the garments and finds one by its ID |
| `Order` | The items, the discount and the total |
| `Customer` | A buyer and their orders |
| `Fabric` | A fabric and its price per metre |
| `Supplier` | A supplier and the fabrics they sell |
| `Rmg` | The menu. The program starts here |

All of them are in [`Rmg.java`](src/main/java/me/nijul/rmg/Rmg.java).

## Run locally

With JDK 22 or newer and Maven:

```bash
git clone https://github.com/mortaja-nijul/rmg-management-system.git
cd rmg-management-system
mvn compile exec:java
```

Without Maven:

```bash
javac -d out src/main/java/me/nijul/rmg/Rmg.java
java -cp out me.nijul.rmg.Rmg
```

## Known limits

- Everything is in memory, so closing the program clears it.
- There is one sample customer. `Fabric` and `Supplier` are written but not in the menu yet.

## Author

**Khandokar Mortaja Nijul**, Computer Science and Engineering, Daffodil International University

[Portfolio](https://nijul.vercel.app) · [GitHub](https://github.com/mortaja-nijul) · [LinkedIn](https://www.linkedin.com/in/mortaja-nijul-9a5a9b1ba)

## License

[MIT](LICENSE) © 2024–2026 Khandokar Mortaja Nijul
