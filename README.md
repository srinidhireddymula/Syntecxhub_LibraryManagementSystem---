# Library Management System

A CLI-based Java application to manage books in a library. It supports adding, removing, searching, and listing books with validation and clean prompts.

## Features
- Add a book with title, author, and ISBN (prevents duplicate ISBNs)
- Remove a book by ISBN
- Search for a book by title (case-insensitive)
- Display all books (graceful empty state)

## Requirements
- Java 8 or higher
- Terminal/Command Prompt

## How to run
1. Compile:
   javac LibraryManagementSystem.java
2. Run:
   java LibraryManagementSystem

## Example interaction
--- Library Menu ---
1. Add Book
2. Remove Book
3. Search Book
4. Display All Books
5. Exit
Enter choice: 1
Enter title: Java Basics
Enter author: Nidhi
Enter ISBN: 12323
Book added successfully!

## Edge cases verified
- Duplicate ISBN is rejected
- Removing from empty library prints "Book not found!"
- Case-insensitive title search works

## Project structure
- LibraryManagementSystem.java — Book, Library, and main CLI classes in one file