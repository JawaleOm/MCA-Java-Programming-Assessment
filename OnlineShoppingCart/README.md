# Online Shopping Cart System (Core Java & Web Interface)

## Project Overview

The **Online Shopping Cart System** is an MCA Java programming practical project implemented in Core Java (JDK 17+) with a companion web interface. It provides two user interfaces sharing the same object-oriented domain model:

1. **Console-based Java Application** (`Main.java`) — Interactive menu-driven CLI shopping cart system.
2. **Web-based Shopping Cart Application** (`WebServer.java` + `web/`) — Lightweight browser interface powered by Java's built-in HTTP Server API and Vanilla HTML5/CSS3/JavaScript.

The project is designed to demonstrate Java Object-Oriented Programming (OOP) concepts, defensive input validation, exception handling, and practical e-commerce workflows without external third-party frameworks.

---

## Features

- **Product Catalog**: Preloaded catalog with product IDs, names, prices in Indian Rupees (₹), and real-time inventory stock counts.
- **Add Products to Cart**: Add items with quantity validation, stock availability checks, and automatic merging of duplicate cart items.
- **Remove Products from Cart**: Remove line items by product ID.
- **Update Product Quantities**: Modify quantities of items already in the cart with stock enforcement.
- **Cart Subtotal Calculation**: Real-time line-item subtotals and overall cart subtotal calculation.
- **Percentage Discount**: Apply configurable percentage discounts (`0%` to `100%`) via `PercentageDiscount`.
- **Flat Discount**: Apply fixed rupee discounts capped at the cart subtotal via `FlatDiscount`.
- **GST Calculation**: Automatic 18% GST calculation on the post-discount taxable amount.
- **Card Payment Simulation**: Validates 16-digit numeric card numbers and non-empty cardholder names while masking digits (`XXXX-XXXX-XXXX-1234`).
- **UPI Payment Simulation**: Validates UPI IDs containing `@` in `username@bank` format.
- **Cash Payment Simulation**: Validates cash tendered against the payable total and calculates change returned.
- **Checkout Functionality**: Atomic checkout workflow that verifies stock, processes payment first, deducts product inventory only upon payment success, and clears the cart.
- **Order Summary**: Generates an itemized order invoice/summary with order ID, status, customer details, payment method, discount, taxable amount, GST, and final amount paid.
- **Inventory Management**: Prevents overselling, restores cart-level flexibility before checkout, and deducts stock only on confirmed orders.
- **Web-Based Shopping Cart Interface**: Responsive single-page web UI backed by Java REST endpoints (`/api/products`, `/api/cart`, `/api/discount`, `/api/checkout`, `/api/order`).

---

## OOP Concepts Demonstrated

| OOP Concept | File(s) Where It Appears | How It Is Implemented |
|---|---|---|
| **Encapsulation** | `Product.java`, `Customer.java`, `CartItem.java`, `Cart.java`, `Order.java` | Class fields are declared `private` and accessed or modified through validated public getters, setters, and domain methods. |
| **Abstraction** | `Discount.java`, `Payment.java` | Interfaces define abstract contracts (`calculateDiscount(double subtotal)` and `pay(double amount)`) without exposing concrete implementation details. |
| **Interface Implementation** | `PercentageDiscount.java`, `FlatDiscount.java`, `CardPayment.java`, `UPIPayment.java`, `CashPayment.java` | Concrete strategy classes implement `Discount` and `Payment` interfaces (`implements Discount`, `implements Payment`). |
| **Runtime Polymorphism** | `Order.java`, `Main.java`, `WebServer.java` | `discount.calculateDiscount(subtotal)` and `payment.pay(finalAmount)` dynamically dispatch to the chosen concrete strategy at runtime. |
| **Method Overloading** | `Cart.java` | `addItem(Product, int)` and `addItem(Product)` (which defaults quantity to `1`) share the same method name with different parameter lists. |
| **Method Overriding** | `PercentageDiscount.java`, `FlatDiscount.java`, `CardPayment.java`, `UPIPayment.java`, `CashPayment.java`, `Product.java`, `Customer.java`, `CartItem.java`, `WebServer.java` | Concrete classes override `@Override` interface methods (`calculateDiscount()`, `pay()`, `HttpHandler.handle()`) and `Object.toString()`. |
| **Constructors** | All model, discount, and payment classes | Parameterized constructors initialize object state and enforce validation invariants upon creation. |
| **Composition** | `Cart.java`, `CartItem.java`, `Order.java` | `Cart` has-a `Customer` and a list of `CartItem` objects; `CartItem` has-a `Product`; `Order` has-a `Customer`, `Cart`, `Discount`, and a snapshot list of `CartItem` objects. |
| **Exception Handling** | `Product.java`, `Customer.java`, `CartItem.java`, `Cart.java`, `Order.java`, `Main.java`, `WebServer.java` | Throws `IllegalArgumentException` and `IllegalStateException` for invalid inputs or states; catches and handles `NumberFormatException`, `IOException`, and domain exceptions in `Main.java` and `WebServer.java`. |
| **Collections** | `Cart.java`, `Order.java`, `Main.java`, `WebServer.java` | Uses `ArrayList<Product>` and `ArrayList<CartItem>` for catalog, cart, and order items, and `HashMap<String, String>` (`Map`) in `WebServer.java` for form parameter parsing. |
| **Enums** | `PaymentType.java`, `OrderStatus.java` | Strongly typed constants for payment channels (`CARD`, `UPI`, `CASH`) and order states (`PENDING`, `CONFIRMED`, `FAILED`, `CANCELLED`). |

---

## Technology Stack

### Backend
- **Java 17+** (Core Java)
- **Java OOP** (Interfaces, Polymorphism, Composition, Enums, Exception Handling)
- **Java Collections Framework** (`ArrayList`, `HashMap`, `Map`)
- **Java HTTP Server API** (`com.sun.net.httpserver.HttpServer`, `HttpHandler`, `HttpExchange`)

### Frontend
- **HTML5** (`web/index.html`)
- **CSS3** (`web/style.css` — Grid, Flexbox, responsive layout)
- **JavaScript** (`web/app.js` — Vanilla JS using `fetch()` API)

---

## Project Structure

```text
OnlineShoppingCart/
├── .gitignore
├── README.md
├── src/
│   └── com/
│       └── shoppingcart/
│           ├── CardPayment.java         # 16-digit card payment simulation
│           ├── Cart.java                # Shopping cart operations & item merging
│           ├── CartItem.java            # Individual cart line item & subtotal
│           ├── CashPayment.java         # Cash tendered & change calculation
│           ├── Customer.java            # Customer entity & validation
│           ├── Discount.java            # Discount strategy interface
│           ├── FlatDiscount.java        # Flat rupee discount implementation
│           ├── Main.java                # Console-based interactive application
│           ├── Order.java               # Order lifecycle, GST, checkout & invoice
│           ├── OrderStatus.java         # Order status enum
│           ├── Payment.java             # Payment strategy interface
│           ├── PaymentType.java         # Payment method enum
│           ├── PercentageDiscount.java  # Percentage discount implementation
│           ├── Product.java             # Product entity & stock management
│           ├── UPIPayment.java          # UPI ID payment simulation
│           └── WebServer.java           # Built-in HTTP server & JSON REST API
└── web/
    ├── index.html                       # Web UI markup
    ├── style.css                        # Responsive UI styling
    └── app.js                           # Client-side API calls & DOM rendering
```

---

## Installation and Execution

Navigate into the `OnlineShoppingCart` directory before running the commands below:

```bash
cd OnlineShoppingCart
```

### 1. Running the Console Application

Compile all Java source files into the `out` directory and run `com.shoppingcart.Main`:

```bash
javac -d out src/com/shoppingcart/*.java
java -cp out com.shoppingcart.Main
```

### 2. Running the Web Application

Compile with the `jdk.httpserver` module and start `com.shoppingcart.WebServer`:

```bash
javac --add-modules jdk.httpserver -d out src/com/shoppingcart/*.java
java --add-modules jdk.httpserver -cp out com.shoppingcart.WebServer
```

- **Default Port:** `8080` — Open `http://localhost:8080` in your browser.
- **Fallback Port:** `8081` — If port `8080` is already in use, `WebServer` automatically falls back to `http://localhost:8081`.

---

## REST API Endpoints (Web Application)

All API endpoints are served by `WebServer.java` and return JSON responses (`{"success": true/false, ...}`):

| Method | Endpoint | Description |
|---|---|---|
| `GET` | `/api/products` | Returns the preloaded product catalog with current stock levels. |
| `GET` | `/api/cart` | Returns cart items and price breakdown (subtotal, discount, taxable amount, 18% GST, final total). |
| `POST` | `/api/cart/add` | Adds a product (`productId`, `quantity`) to the cart. |
| `POST` | `/api/cart/remove` | Removes a product (`productId`) from the cart. |
| `POST` | `/api/cart/update` | Updates the quantity (`productId`, `quantity`) of an item in the cart. |
| `POST` | `/api/discount` | Applies or clears a discount (`type`: `percent`, `flat`, or `none`, and `value`). |
| `POST` | `/api/checkout` | Processes payment (`paymentType`: `CARD`, `UPI`, or `CASH` with corresponding fields) and confirms the order. |
| `GET` | `/api/order` | Returns the invoice summary for the most recently confirmed order. |

---

## Calculation Example (18% GST)

- **Selected Items**:
  - 1 × Laptop @ ₹50,000.00 = ₹50,000.00
  - 2 × Headphones @ ₹2,000.00 = ₹4,000.00
- **Cart Subtotal**: ₹54,000.00
- **10% Percentage Discount**: ₹5,400.00
- **Taxable Amount**: ₹54,000.00 - ₹5,400.00 = ₹48,600.00
- **GST (18%)**: ₹48,600.00 × 0.18 = ₹8,748.00
- **Final Payable Amount**: ₹48,600.00 + ₹8,748.00 = **₹57,348.00**

---

## Author

- **GitHub:** [https://github.com/JawaleOm](https://github.com/JawaleOm)
