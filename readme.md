LibraTrack: Simple Java Library Management System
LibraTrack is a basic command-line application designed to simulate a simple library's book management operations. This system allows users to search for, borrow, return, and display a predefined set of books.

🚀 Features
Search Books: Find books by entering a keyword that matches any part of the book's title.

Borrow Books: Issue a book, which updates its status and reduces the available quantity.

Return Books: Return an issued book, which updates its status and increases the available quantity.

Display All Books: View the current status (Title, Author, Status, Quantity) of all books in the system.

🛠️ Prerequisites
To run this application, you need:

Java Development Kit (JDK): Version 8 or newer.

💻 How to Run
Save the file: Ensure the file is saved as LibraryCaseStudy.java.

Compile: Open your terminal or command prompt, navigate to the directory where you saved the file, and compile it:

Bash

javac LibraryCaseStudy.java
Run: Execute the compiled class file:

Bash

java LibraryCaseStudy
Interact: The application will display a menu, and you can interact with it by entering the corresponding numbers (1 through 5).

📚 Initial Library Collection
The system starts with the following two books:

Title	Author	Initial Quantity
Java Programming	James Gosling	10
Effective Java	Joshua Bloch	10
📐 Project Structure
The project is contained within a single file, LibraryCaseStudy.java.

Book Class:

Manages the state of a single book (title, author, quantity, issued status).

Methods: issueBook(), returnBook(), displayDetails(), etc.

LibraryCaseStudy Class:

Contains the main method, which serves as the entry point for the application.

Handles the user interface, menu display, user input, and calls the appropriate methods on the Book objects.

✨ Future Enhancements
The current implementation is limited to two hardcoded books. Potential improvements could include:

Book Inventory: Use an ArrayList or array of Book objects to manage a dynamic and larger collection of books.

User Class: Implement a User or Patron class to track which specific user borrowed a book.

Persistent Storage: Save the book data to a file (like a CSV or text file) so the changes persist after the program exits.

Error Handling: More robust input validation (e.g., handling non-integer inputs for the menu choice).



![alt text](<Screenshot 2025-10-15 213744.png>)