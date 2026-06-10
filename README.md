# 🎨 Art Gallery Management System

A Java-based **Art Gallery Management System** developed using Object-Oriented Programming (OOP) principles. This console application helps manage artists, artworks, and exhibitions while supporting CRUD operations and file-based data storage.

## 📌 Project Overview

The Art Gallery Management System is designed to simplify the management of art galleries by allowing users to:

* Manage artist information
* Manage artwork records
* Manage exhibitions
* Store data in text files
* Perform Create, Read, Update, and Delete (CRUD) operations

The project demonstrates core Java concepts including inheritance, abstraction, interfaces, collections, and file handling.

---

## ✨ Features

### 👨‍🎨 Artist Management

* Add new artists
* View artist details
* Update artist information
* Delete artists
* Save artist data to file

### 🖼 Artwork Management

* Add artworks
* View artwork records
* Update artwork details
* Delete artworks
* Associate artworks with artists
* Save artwork data to file

### 🏛 Exhibition Management

* Add exhibitions
* View exhibition details
* Update exhibition information
* Delete exhibitions
* Track artwork exhibition status
* Save exhibition data to file

---

## 🛠 Technologies Used

* Java
* Object-Oriented Programming (OOP)
* ArrayList
* File Handling
* Exception Handling
* Interfaces
* Inheritance
* Abstraction

---

## 📂 Project Structure

```text
Art Gallery Management System
│
├── Person (Abstract Class)
│
├── Artist
│   └── ArtistManager
│
├── ArtWork
│   └── ArtWorkManager
│
├── Exhibition
│   └── ExhibitionManager
│
├── Manageable (Interface)
│
└── Main
```

---

## 🏗 OOP Concepts Implemented

### Abstraction

The abstract class `Person` defines common attributes and methods for artists.

### Inheritance

The `Artist` class inherits from the `Person` class.

### Polymorphism

The `Manageable` interface is implemented by multiple manager classes.

### Encapsulation

Private attributes are accessed through getters and setters.

### Interface Implementation

The `Manageable` interface provides a common structure for CRUD operations.

---

## 📁 Data Storage

The system stores data using text files:

* `artist.txt`
* `artworks.txt`
* `exhibition.txt`

Data is automatically saved when the application exits.

---

## 🚀 Functionalities

### Artist Module

* Add Artist
* View Artists
* Update Artist Details
* Delete Artist

### Artwork Module

* Add Artwork
* View Artworks
* Update Artwork Information
* Delete Artwork

### Exhibition Module

* Add Exhibition
* View Exhibitions
* Update Exhibition Status
* Delete Exhibition

---

## 📋 Main Menu

```text
1. Artists
2. ArtWorks
3. Exhibition
4. Exit
```

Each module provides:

```text
1. Add
2. View
3. Update
4. Delete
```

---

## 🎯 Learning Outcomes

This project helped in understanding:

* Java OOP Principles
* Abstract Classes
* Interfaces
* File Handling
* Collections Framework
* CRUD Operations
* Data Management Systems
* Menu-Driven Console Applications

---

## 🔮 Future Enhancements

* Graphical User Interface (Java Swing)
* Database Integration (MySQL)
* Search Functionality
* Artwork Categories
* User Authentication
* Report Generation
* Advanced Filtering and Sorting

---

## 👨‍💻 Author

**Sohaib Abbas**
Software Engineering Student

Passionate about Java Development, Data Structures & Algorithms, Software Engineering, and Artificial Intelligence.

---

⭐ If you found this project useful, don't forget to star the repository.
