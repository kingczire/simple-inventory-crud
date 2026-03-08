# Backend Integration Practice – Simple Inventory App

This project is a **practice exercise for Android backend and data integration**.

The goal is to help teammates practice **connecting UI screens to a data layer**, handling CRUD operations, and understanding how data flows from the interface to the database.

The project currently uses:

- **RecyclerView**
- **Adapter**
- **Room Database**
- **Repository pattern**

> Before starting, **delete the existing activities, adapters, and layouts** so you can rebuild them while practicing how to integrate the UI with the backend methods.

---

# Learning Objectives

By completing this exercise, students should understand:

- How **RecyclerView displays database data**
- How **Adapters bind data to layouts**
- How **Activities call Repository methods**
- How **Room Database stores and retrieves data**

---

# Features

The application should support the following functionalities:

## 1. Add Product
- Users can **add a new product** to the inventory
- The product should contain:
  - Product Name
  - Quantity
  - Price
  - Category

## 2. Display Products
- Retrieve all products from the database
- Display them using a **RecyclerView**

## 3. Update Product
- Users should be able to **edit existing product information**

## 4. Delete Product
- Users should be able to **remove a product from the inventory**

---

# Application Flow

Main Screen → Add Product → Save Product → Display in List → Edit / Delete Product

---

# Screens

## Main Activity (Product List)
<img width="250" alt="image" src="https://github.com/user-attachments/assets/18f57b94-7a9a-4020-94c8-e2f54d2fac91" />

Description:

- Displays the **list of all products**
- Uses **RecyclerView**
- Each item should show:
  - Product name
  - Quantity
  - Price
  - Category
- Each item should have options to:
  - Edit
  - Delete

---

## Add / Edit Product Activity

| Add Product | Edit Product |
|-------------|--------------|
| <img width="250" alt="Add Product" src="https://github.com/user-attachments/assets/2ebad80d-3a37-4436-b13e-f608b289ceb9" /> | <img width="250" alt="Edit Product" src="https://github.com/user-attachments/assets/8994a682-5254-49ba-a1e3-4435ba014b10" /> | 



Description:

- Form where users can input:
  - Product Name
  - Quantity
  - Price
  - Category
- A **Save button** should:
  - Insert a new product
  - Or update an existing product

---

# Development Goal

This project focuses on understanding **how UI components interact with the data layer**.

Students should practice:

- Connecting **Activities → Repository**
- Using **RecyclerView + Adapter**
- Calling backend methods such as:
  - `insertItem(Item item)`
  - `updateItem(Item item)`
  - `deleteItem(Item item)`
  - `getAllItems()`
  - `getItemById(int id)`

---

# Important Practice Instruction

To properly practice integration:

1. **Delete the existing:**
   - Activities
   - Adapters
   - Layout files

2. **Recreate them from scratch**

3. Connect your UI to the existing **backend/data layer**.

---

# Suggested Application Structure

```
app/
 ├── activities/
 │     MainActivity.java
 │     AddProductActivity.java
 │
 ├── adapters/
 │     ProductAdapter.java
 │
 ├── data/
 │     ├── entities/
 │     │     Product.java
 │     │
 │     ├── dao/
 │     │     ProductDao.java
 │     │
 │     ├── database/
 │     │     AppDatabase.java
 │     │
 │     └── repository/
 │           ProductRepository.java
 │
 └── layouts/
       activity_main.xml
       activity_add_product.xml
       layout_product_item.xml
```

---

# Author

Czire The Great  
BS Computer Science – STI Caloocan
