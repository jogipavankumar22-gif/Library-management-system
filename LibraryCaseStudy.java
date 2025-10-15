import java.util.Scanner;

class Book {
    private String title;
    private String author;
    private short book_qty=10;
    private boolean isIssued;

    
    Book(String t, String a) {
        title = t;
        author = a;
        isIssued = false;
    }

    // Getters
    String getTitle() {
        return title;
    }

    boolean isIssued() {
        return isIssued;
    }

    void issueBook() {
        if (!isIssued) {
            isIssued = true;
            book_qty--;
            if (book_qty < 0) {
                book_qty = 0;
                System.out.println("No copies left to issue.");
                return;
            }
            System.out.println(title + " book issued successfully.");
        } else {
            System.out.println(title + " book is already issued.");
        }
    }

    
    void returnBook() {
        if (isIssued) {
            isIssued = false;
            book_qty++;
            if (book_qty > 10) {
                book_qty = 10; 
            }
            System.out.println(title + " book is returned successfully.");
        } else {
            System.out.println(title + " book was not issued.");
        }
    }

    
    void displayDetails() {
        System.out.println("Title: " + title + 
                           ", Author: " + author + 
                           ", Status: " + (isIssued ? "Issued" : "Available")+
                           ", Quantity: " + book_qty);
    }
}

public class LibraryCaseStudy {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        
        Book b1 = new Book("Java Programming", "James Gosling");
        Book b2 = new Book("Effective Java", "Joshua Bloch");

        int choice;

        do {
            System.out.println("\nLibrary Menu:");
            System.out.println("1. Search Book");
            System.out.println("2. Borrow Book");
            System.out.println("3. Return Book");
            System.out.println("4. Display All Books");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (choice) {
                case 1:
                    System.out.print("Enter keyword to search: ");
                    String keyword = sc.nextLine();
                    if (b1.getTitle().toLowerCase().contains(keyword.toLowerCase())) {
                        b1.displayDetails();
                    }
                    if (b2.getTitle().toLowerCase().contains(keyword.toLowerCase())) {
                        b2.displayDetails();
                    }
                    break;

                case 2:
                    System.out.print("Enter book title to borrow: ");
                    String title = sc.nextLine();
                    if (b1.getTitle().equalsIgnoreCase(title)) {
                        b1.issueBook();
                    } else if (b2.getTitle().equalsIgnoreCase(title)) {
                        b2.issueBook();
                    } else {
                        System.out.println("Book not found.");
                    }
                    break;

                case 3:
                    System.out.print("Return which book? ");
                    String rTitle = sc.nextLine();
                    if (b1.getTitle().equalsIgnoreCase(rTitle)) {
                        b1.returnBook();
                    } else if (b2.getTitle().equalsIgnoreCase(rTitle)) {
                        b2.returnBook();
                    } else {
                        System.out.println("Book not found.");
                    }
                    break;

                case 4:
                    b1.displayDetails();
                    b2.displayDetails();
                    break;

                case 5:
                    System.out.println("Exiting... Thank you for using LibraTrack!");
                    break;

                default:
                    System.out.println("Invalid choice, try again.");
                   
            }

        } while (choice != 5);

        
    }
}
