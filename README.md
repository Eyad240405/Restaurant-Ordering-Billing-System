# Restaurant-Ordering-Billing-System
### How to Run
#### 1.	Requirements:
o	Java 17+
o	IDE (IntelliJ, Eclipse) or CLI (javac/java)
o	Optional: Maven for modular packaging
#### 2.	Compile & Run:
o	Place all .java files in appropriate folders (menu, factory, order, payment, pricing, facade, app)
o	Run Main.java from the app package
#### 3.	Execution Flow:
•	Choose menu type (Vegetarian, Non-Veg, Kids)
•	Select items (Pizza/Burger) and add-ons
•	Choose order type (Dine-in, Delivery, Takeaway)
•	System applies discounts and tax
•	Choose payment method (Cash, Card, Wallet)
•	Receipt is printed and observers are notified

### Example Test Cases
#### Case 1: Vegetarian Pizza with Extra Cheese
•	Menu: Vegetarian
•	Item: Italian Pizza
•	Add-on: Extra Cheese
•	Order Type: Dine-in
•	Payment: Cash
#### Expected Output:
•	Subtotal: 9.0 + 1.5 = 10.5
•	Discount: 0.5 (Pizza)
•	Tax: 14% on 10.0 = 1.4
•	Total: 11.4
#### Case 2: Non-Veg Burger with Sauce and Topping
•	Menu: Non-Vegetarian
•	Item: Non-Veg Burger
•	Add-ons: Sauce + Topping
•	Order Type: Takeaway
•	Payment: Mobile Wallet
#### Expected Output:
•	Subtotal: 7.0 + 0.75 + 1.0 = 8.75
•	Discount: 1.0 (Meat)
•	Tax: 14% on 7.75 = 1.09
•	Total: ~8.84
#### Case 3: Kids Combo (Pizza + Burger, no add-ons)
•	Menu: Kids
•	Items: Kids Italian Pizza + Kids Meat Burger
•	Order Type: Delivery
•	Payment: Credit Card
#### Expected Output:
•	Subtotal: 6.0 + 5.0 = 11.0
•	Discount: 0.5 (Pizza)
•	Tax: 14% on 10.5 = 1.47
•	Total: ~11.97
