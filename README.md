# 📚 Library Management System

A simple Java-based Library Management System to manage books via a clean command-line interface, showcasing object-oriented design and robust edge-case handling.

## Overview

This project implements core operations for a small library: adding books, preventing duplicates, removing books safely, and searching by title in a case-insensitive manner. It’s built as a single-file Java program to keep setup minimal and learning focused.

## Features

- **Add books:** Store ISBN, title, and author.
- **Duplicate protection:** Rejects repeated ISBNs.
- **Safe removal:** Clear messages when a book is not found.
- **Case-insensitive search:** Find books by title regardless of letter case.
- **CLI flow:** Simple prompts and responses for quick testing.

## Project structure

- **LibraryManagementSystem.java:** Contains `Book`, `Library`, and the main CLI.
- **README.md:** Documentation and usage guide.

## Example interaction

## Edge cases verified

- **Duplicate ISBN rejection:** Prevents data inconsistency.
- **Empty library handling:** Graceful “Book not found!” messaging.
- **Case-insensitive search:** Improves usability for CLI inputs.

## How to run

1. **Clone the repository:**
2. **Navigate into the folder:**
3. **Compile and run:**

## Requirements

- **Java:** JDK 8+ (recommended JDK 17).
- **Terminal:** Any shell (PowerShell, bash, or CMD).
- **Git (optional):** For cloning and contributions.

## Future improvements

- **Modularization:** Split classes into separate files.
- **Persistence:** Integrate MySQL/NoSQL for data storage.
- **GUI:** Build a basic Swing/JavaFX or web UI for ease of use.
- **Analytics:** Add simple usage metrics and dashboards.

## Author

**Srinidhi Reddymula** — 2nd-year B.Tech Computer Science student, focused on Java, databases, and practical applications.