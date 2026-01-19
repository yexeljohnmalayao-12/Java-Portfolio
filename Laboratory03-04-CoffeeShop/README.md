# Laboratory 3 & 4 – Coffee Shop Rewards System

## About This Lab

In these labs, we are making a **coffee shop rewards program** in Java.  
The program keeps track of customers and the points they earn when they buy drinks or snacks.  
Once a customer reaches 100 points, they can redeem a free drink.

---

## What I Learned

- How to use **constructors** (default and parameterized)
- How to use **static variables** to track total customers
- How to write **methods** to add points, redeem rewards, and display info
- How to update object properties dynamically
- How to apply **OOP concepts** in a small real-world scenario

---

## How the Program Works

1. Create a `Customer` class with:
   - Name
   - Points
   - Static variable for total customers
   - Methods: `addPoints()`, `redeemReward()`, `displayCustomerInfo()`, `displayTotalCustomers()`
2. In the main program (`CoffeeShop.java`):
   - Create at least 3 customer objects
   - Update points for purchases
   - Redeem rewards if points >= 100
   - Show each customer’s info
   - Display total number of customers

---

## Files in the Project

Laboratory03-04-CoffeeShop/
├── src/
│ ├── Customer.java
│ └── CoffeeShop.java
└── README.md

---

- **Customer.java** – Defines the customer class with attributes, static variable, and methods
- **CoffeeShop.java** – Main program that creates customers, adds points, redeems rewards, and shows info

---

## How to Run

1. Open both `Customer.java` and `CoffeeShop.java` in a Java IDE.
2. Run `CoffeeShop.java`.
3. Observe points being added, rewards being redeemed, and customer info displayed.

---

## Notes

- Static variable keeps track of total customers no matter how many objects we make
- Methods like `redeemReward()` and `addPoints()` are used to change data safely
- This lab shows how constructors, static members, and OOP principles work together
- Adding new customers or transactions is easy with this setup
