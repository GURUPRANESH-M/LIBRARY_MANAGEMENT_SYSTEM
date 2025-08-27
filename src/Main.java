import java.util.*;

class Book {
    int id;
    String name;
    boolean isAvailable;

    public Book(int id, String name) {
        this.id = id;
        this.name = name;
        this.isAvailable = true;
    }

    @Override
    public String toString() {
        return "BOOK{" +
                "ID=" + id +
                ", NAME='" + name + '\'' +
                ", AVAILABLE=" + isAvailable +
                '}';
    }
}

class User {
    int id;
    String name;
    List<Book> borrowedBooks;

    public User(int id, String name) {
        this.id = id;
        this.name = name;
        this.borrowedBooks = new ArrayList<>();
    }

    public void borrowBook(Book book) {
        if (book.isAvailable) {
            borrowedBooks.add(book);
            book.isAvailable = false;
            System.out.println("BOOK BORROWED SUCCESSFULLY: " + book.name);
        } else {
            System.out.println("BOOK IS NOT AVAILABLE.");
        }
    }

    public void returnBook(Book book) {
        if (borrowedBooks.contains(book)) {
            borrowedBooks.remove(book);
            book.isAvailable = true;
            System.out.println("BOOK RETURNED SUCCESSFULLY: " + book.name);
        } else {
            System.out.println("YOU DID NOT BORROW THIS BOOK.");
        }
    }

    @Override
    public String toString() {
        return "USER{" +
                "ID=" + id +
                ", NAME='" + name + '\'' +
                ", BORROWED BOOKS=" + borrowedBooks +
                '}';
    }
}

public class Main {
    static List<Book> books = new ArrayList<>();
    static List<User> users = new ArrayList<>();

    public static void addBook(Scanner sc) {
        System.out.println("ENTER BOOK ID:");
        int id = sc.nextInt();
        sc.nextLine();
        System.out.println("ENTER BOOK NAME:");
        String name = sc.nextLine();
        books.add(new Book(id, name));
        System.out.println("BOOK ADDED SUCCESSFULLY.");
    }

    public static void addUser(Scanner sc) {
        System.out.println("ENTER USER ID:");
        int id = sc.nextInt();
        sc.nextLine();
        System.out.println("ENTER USER NAME:");
        String name = sc.nextLine();
        users.add(new User(id, name));
        System.out.println("USER ADDED SUCCESSFULLY.");
    }

    public static void viewBooks() {
        if (books.isEmpty()) {
            System.out.println("NO BOOKS AVAILABLE.");
        } else {
            for (Book b : books) {
                System.out.println(b.toString());
            }
        }
    }

    public static void viewUsers() {
        if (users.isEmpty()) {
            System.out.println("NO USERS AVAILABLE.");
        } else {
            for (User u : users) {
                System.out.println(u.toString());
            }
        }
    }

    public static void borrowBook(Scanner sc) {
        System.out.println("ENTER USER ID:");
        int userId = sc.nextInt();
        System.out.println("ENTER BOOK ID:");
        int bookId = sc.nextInt();

        User user = null;
        Book book = null;

        for (User u : users) {
            if (u.id == userId) {
                user = u;
                break;
            }
        }

        for (Book b : books) {
            if (b.id == bookId) {
                book = b;
                break;
            }
        }

        if (user != null && book != null) {
            user.borrowBook(book);
        } else {
            System.out.println("USER OR BOOK NOT FOUND.");
        }
    }

    public static void returnBook(Scanner sc) {
        System.out.println("ENTER USER ID:");
        int userId = sc.nextInt();
        System.out.println("ENTER BOOK ID:");
        int bookId = sc.nextInt();

        User user = null;
        Book book = null;

        for (User u : users) {
            if (u.id == userId) {
                user = u;
                break;
            }
        }

        for (Book b : books) {
            if (b.id == bookId) {
                book = b;
                break;
            }
        }

        if (user != null && book != null) {
            user.returnBook(book);
        } else {
            System.out.println("USER OR BOOK NOT FOUND.");
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("=========== LIBRARY MANAGEMENT SYSTEM ===========");
            System.out.println("1. ADD BOOK");
            System.out.println("2. ADD USER");
            System.out.println("3. VIEW BOOKS");
            System.out.println("4. VIEW USERS");
            System.out.println("5. BORROW BOOK");
            System.out.println("6. RETURN BOOK");
            System.out.println("7. EXIT");

            System.out.println("ENTER YOUR CHOICE:");
            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    addBook(sc);
                    break;
                case 2:
                    addUser(sc);
                    break;
                case 3:
                    viewBooks();
                    break;
                case 4:
                    viewUsers();
                    break;
                case 5:
                    borrowBook(sc);
                    break;
                case 6:
                    returnBook(sc);
                    break;
                case 7:
                    System.out.println("EXIT SUCCESSFUL.");
                    return;
                default:
                    System.out.println("INVALID CHOICE. TRY AGAIN.");
            }
        }
    }
}
