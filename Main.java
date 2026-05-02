import java.util.Scanner;

class Book {
    private int id;
    private String title;
    private boolean isIssued;

    public Book(int id, String title) {
        this.id = id;
        this.title = title;
        this.isIssued = false;
    }

    public int getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public boolean isIssued() {
        return isIssued;
    }

    public void issueBook() {
        isIssued = true;
    }

    public void returnBook() {
        isIssued = false;
    }
}

class User {
    protected String name;

    public User(String name) {
        this.name = name;
    }

    public void viewBooks(Library library) {
        library.showBooks();
    }
}

class Student extends User {
    public Student(String name) {
        super(name);
    }

    public void issueBook(Library library, int bookId) {
        library.issueBook(bookId);
    }

    public void returnBook(Library library, int bookId) {
        library.returnBook(bookId);
    }
}

class Admin extends User {
    public Admin(String name) {
        super(name);
    }

    public void addBook(Library library, Book book) {
        library.addBook(book);
    }

    public void removeBook(Library library, int bookId) {
        library.removeBook(bookId);
    }
}

class Library {
    private Book[] books = new Book[100];
    private int count = 0;

    public void addBook(Book book) {
        if (count < books.length) {
            books[count++] = book;
            System.out.println("Book added successfully!");
        } else {
            System.out.println("Library is full!");
        }
    }

    public void showBooks() {
        if (count == 0) {
            System.out.println("No books available.");
            return;
        }

        for (int i = 0; i < count; i++) {
            Book b = books[i];
            System.out.println("ID: " + b.getId() + " | Title: " + b.getTitle() + " | Issued: " + (b.isIssued() ? "Yes" : "No"));
        }
    }

    public void issueBook(int id) {
        for (int i = 0; i < count; i++) {
            if (books[i].getId() == id) {
                if (!books[i].isIssued()) {
                    books[i].issueBook();
                    System.out.println("Book issued successfully!");
                } else {
                    System.out.println("Book already issued!");
                }
                return;
            }
        }
        System.out.println("Book not found!");
    }

    public void returnBook(int id) {
        for (int i = 0; i < count; i++) {
            if (books[i].getId() == id) {
                if (books[i].isIssued()) {
                    books[i].returnBook();
                    System.out.println("Book returned successfully!");
                } else {
                    System.out.println("Book was not issued!");
                }
                return;
            }
        }
        System.out.println("Book not found!");
    }

    public void removeBook(int id) {
        for (int i = 0; i < count; i++) {
            if (books[i].getId() == id) {
                books[i] = books[count - 1];
                books[count - 1] = null;
                count--;
                System.out.println("Book removed successfully!");
                return;
            }
        }
        System.out.println("Book not found!");
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Library library = new Library();
        Admin admin = new Admin("Admin");
        Student student = new Student("Student");

        while (true) {
            System.out.println("\n===== Library Menu =====");
            System.out.println("1. Add Book");
            System.out.println("2. View Books");
            System.out.println("3. Issue Book");
            System.out.println("4. Return Book");
            System.out.println("5. Remove Book");
            System.out.println("6. Exit");

            System.out.print("Enter choice: ");
            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter Book ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter Book Title: ");
                    String title = sc.nextLine();
                    admin.addBook(library, new Book(id, title));
                    break;

                case 2:
                    student.viewBooks(library);
                    break;

                case 3:
                    System.out.print("Enter Book ID to issue: ");
                    int issueId = sc.nextInt();
                    student.issueBook(library, issueId);
                    break;

                case 4:
                    System.out.print("Enter Book ID to return: ");
                    int returnId = sc.nextInt();
                    student.returnBook(library, returnId);
                    break;

                case 5:
                    System.out.print("Enter Book ID to remove: ");
                    int removeId = sc.nextInt();
                    admin.removeBook(library, removeId);
                    break;

                case 6:
                    System.out.println("Exiting...");
                    return;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}
