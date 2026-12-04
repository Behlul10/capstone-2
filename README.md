# Deli POS System
This is a Deli Point Of Sale System application where you the user can select items from a Deli and make "purchases".

## Instructions
1. Open the project folder in IntelliJ
2. Run [MainApplication.java](src/main/java/MainApplication.java) in `src/main/java/`

## Requirements
- Java 17

## Features
- Build custom sandwiches: pick bread type, size (4", 8", 12"), and toasting
- Add unlimited toppings: meats, cheeses, regular toppings, and sauces
- Topping prices scale with sandwich size
- Add drinks (small, medium, large) and chips
- Order screen shows your current cart and running total, newest item last
- Checkout shows every item, including all sandwich toppings, with prices and a total
- Empty orders can't be checked out
- Confirming checkout saves a receipt to `src/receipts/` named `yyyyMMdd-HHmmss.txt`
- Canceling at checkout deletes the order and returns to the home screen
- Input validation on every menu, so bad input asks again instead of crashing

## Repo Layout
```text
────capstone-2
    ├───.idea
    ├───src
    │   ├───main
    │   │   ├───java
    │   │   │   ├───models
    │   │   │   │   └───enums
    │   │   │   ├───ui
    │   │   │   └───util
    │   │   └───resources
    │   └───receipts
```
## Digram
![Class Diagram](src/main/resources/Capstone-2-UML.png)
