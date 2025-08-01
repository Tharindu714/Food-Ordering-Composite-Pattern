# 🍽️ Fresh Dine Ordering System

A modern Java Swing application demonstrating the **Composite Design Pattern** by building a flexible restaurant menu and order system. Customers can browse nested menus, add individual items or entire sub-menus to their orders, and see real-time total price calculations—all with a fresh forest‑cream UI.

---

## 🌟 Key Features

* 🏗️ **Composite Pattern**: Treat individual `MenuItem` and group `Menu` uniformly
* 🌳 **Nested Menus**: Create sub-menus (Lunch, Dessert, Drinks) or any hierarchy
* 🛒 **Intuitive GUI**: Left pane menu tree, right pane order list, add/remove buttons
* 💰 **Real‑time Totals**: Dynamically updates order sum in Sri Lankan Rupees
* 🎨 **Themed Colors**: Cream background with forest‑green accents and emojis
* ⚡ **Extensible**: Add new menu items or composite menus without touching core logic

---

## 📸 Screenshot Gallery

| Menu Browser                                       | Add to Order                                      |
| -------------------------------------------------- | ------------------------------------------------- |
| <img width="600" alt="image" src="https://github.com/user-attachments/assets/c7aa7eb8-0c84-43e1-bea1-b09de288c749" /> | <img width="600" alt="image" src="https://github.com/user-attachments/assets/f4575523-8116-4221-8e1b-ff2a3a75d462" /> |

---

## 🧩 Composite Pattern Overview

Define a `MenuComponent` interface for both `MenuItem` (leaf) and `Menu` (composite). The GUI simply invokes `getPrice()` and `getName()` without caring if it’s an item or a nested menu:

```java
Menu allMenus = new Menu("All Menus");
Menu lunch = new Menu("Lunch");
lunch.add(new MenuItem("Pizza", 1500));
lunch.add(new MenuItem("Burger", 600));
allMenus.add(lunch);
// ... build tree, add to order list ...
```

### UML Diagram

> Paste PlantUML diagram here:
<p align="center">
<img width="714" height="637" alt="UML" src="https://github.com/user-attachments/assets/0836fb36-1927-4c58-815b-6830e174ad3e" />
</p>

---

## 📂 Project Structure

```
Food-Ordering-Composite-Pattern/
├── src/main/java/com/tharindu/restaurant/   # (or com.tharindu.restaurant)
│   └── RestaurantOrderingSystem.java
├── Resources/
│   └── UML.png
└── README.md
```

---

## 🚀 How to Run

1. **Clone the repo**:

```bash
git clone [https://github.com/Tharindu714/Food-Ordering-Composite-Pattern.git](https://github.com/Tharindu714/Food-Ordering-Composite-Pattern.git)
cd Food-Ordering-Composite-Pattern
```
````
2. **Compile & run**:
```bash
javac -d out src/main/java/com/tharindu/restaurant/*.java
java -cp out com.tharindu.rpg.RestaurantOrderingSystem
````

> Requires Java 11 or later.

---

## ⚙️ Extending the System

1. **New MenuItem**: implement `MenuComponent` and override `getName()`/`getPrice()`.
2. **New Sub-Menu**: instantiate `Menu` and add any combination of items or other menus.

---

## 📝 License

MIT License. Contributions welcome!
