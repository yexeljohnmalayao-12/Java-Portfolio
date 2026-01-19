# Laboratory 7 – Order Management System

## About This Lab

In this lab, we are making a simple **order management system** in Java for an online store.  
The program creates different types of orders, lets you pay for them, and keeps track of their status.  
It focuses on **abstraction, encapsulation, and using collections safely**.

---

## What I Learned

- How to use **abstract classes** and **interfaces**
- How to use **encapsulation** to protect order data
- How to use **enums** for fixed order statuses (PENDING, PAID, SHIPPED, CANCELLED)
- How to organize code into **packages**
- How to use **ArrayList** and **Iterator** to manage multiple orders

---

## How the Program Works

1. Create an `Order` abstract class with:
   - Private fields: `orderId`, `amount`, `status`
   - Abstract method: `processOrder()`
   - Concrete method: `getOrderSummary()`
2. Create an interface `Payable` with a method `pay()`.
3. Create `OnlineOrder` class that extends `Order` and implements `Payable`:
   - Implements `processOrder()` and `pay()`
   - Keeps fields private and uses getters/setters
4. In the main program (`OrderApp.java`):
   - Create multiple orders using `OnlineOrder`
   - Store orders in an `ArrayList<Order>`
   - Display summaries of orders using an `Iterator`
   - Remove cancelled orders safely without using indexes

---

## Files in the Project

Laboratory07-OrderManagement/
├── src/
│ ├── com/store/order/
│ │ ├── Order.java
│ │ ├── OnlineOrder.java
│ │ └── OrderStatus.java
│ ├── com/store/payment/
│ │ └── Payable.java
│ └── com/store/main/
│ └── OrderApp.java
└── README.md

---

- **OrderStatus.java** – Enum for order states
- **Order.java** – Abstract class with basic order info and abstract method
- **OnlineOrder.java** – Concrete class for online orders implementing `Payable`
- **Payable.java** – Interface for payment behavior
- **OrderApp.java** – Main program creating orders, paying for them, and managing the list

---

## How to Run

1. Save all files in their proper packages under `src`.
2. Open the project in a Java IDE.
3. Run `OrderApp.java`.
4. Watch the orders being processed, paid, and see cancelled orders removed safely.

---

## Notes

- Abstract classes and interfaces make the system flexible for future types of orders
- Encapsulation ensures that data is safe and controlled
- Using ArrayList with an Iterator avoids messing with indexes
- Packages help organize the code so it’s easier to understand and maintain
