import java.util.*;

class Book {
    int id;
    String name;
    String author;
    boolean available;

    public Book(int id, String name, String author, boolean available_count) {
        this.id = id;
        this.name = name;
        this.author = author;
        this.available = available_count;
    }

    @Override
    public String toString() {
        return "Book{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", author='" + author + '\'' +
                ", available=" + available +
                '}';
    }
}

class User {
    int user_id;
    String User_name;
    ArrayList<String> borrowedBooks;

    public User(int user_id, String user_name) {
        this.user_id = user_id;
        this.User_name = user_name;
        this.borrowedBooks = new ArrayList<>();
    }

    @Override
    public String toString() {
        return "User{" +
                "user_id=" + user_id +
                ", User_name='" + User_name + '\'' +
                ", borrowedBooks=" + borrowedBooks +
                '}';
    }
}

public class Main {

    static ArrayList<Book> book = new ArrayList<>();
    static ArrayList<User> user = new ArrayList<>();

    public static void addBook(Scanner sc) {
        System.out.println("ENTER BOOK ID:");
        int id = sc.nextInt();
        sc.nextLine();
        System.out.println("ENTER BOOK NAME:");
        String name = sc.nextLine();
        System.out.println("ENTER AUTHOR NAME:");
        String authorname = sc.nextLine();
        book.add(new Book(id, name, authorname, true));
        System.out.println("BOOK ADDED SUCCESSFULLY.");
    }

    public static void deleteBook(Scanner sc) {
        System.out.println("ENTER ID TO DELETE:");
        int id = sc.nextInt();
        Iterator<Book> itr = book.iterator();
        while (itr.hasNext()) {
            Book b = itr.next();
            if (b.id == id) {
                itr.remove();
                System.out.println("DELETED SUCCESSFULLY.");
                return;
            }
        }
        System.out.println("BOOK NOT FOUND.");
    }

    public static void borrowBook(Scanner sc) {
        System.out.println("ENTER USER ID");
        int userid = sc.nextInt();
        sc.nextLine();
        User u = findUserById(userid);
        String usrname = "";
        if (u == null) {
            System.out.println("ENTER YOUR NAME:");
            usrname = sc.nextLine();
        }
        System.out.println("ENTER BOOK ID TO BORROW:");
        int id = sc.nextInt();
        Book b = findBookById(id);
        if (b != null && b.available) {
            if (u != null) {
                u.borrowedBooks.add(b.name);
                b.available = false;
                System.out.println("BOOK BORROWED SUCCESSFULLY.");
            } else {
                User newUser = new User(userid, usrname);
                newUser.borrowedBooks.add(b.name);
                user.add(newUser);
                b.available = false;
                System.out.println("BOOK BORROWED SUCCESSFULLY.");
            }
        } else {
            System.out.println("BOOK NOT AVAILABLE");
        }
    }

    public static void returnBook(Scanner sc) {
        System.out.println("ENTER USER ID");
        int userid = sc.nextInt();
        System.out.println("ENTER BOOK ID TO RETURN:");
        int id = sc.nextInt();
        User u = findUserById(userid);
        Book b = findBookById(id);
        if (u != null && b != null && u.borrowedBooks.contains(b.name)) {
            b.available = true;
            u.borrowedBooks.remove(b.name);
            System.out.println("BOOK RETURNED SUCCESSFULLY.");
        } else {
            System.out.println("INVALID RETURN.");
        }
    }

    public static void viewBooks() {
        if (book.isEmpty()) {
            System.out.println("NO BOOKS AVAILABLE.");
            return;
        }
        for (Book b : book) {
            System.out.println(b.toString());
        }
    }

    public static void viewUser() {
        if (user.isEmpty()) {
            System.out.println("NO USERS AVAILABLE.");
            return;
        }
        for (User u : user) {
            System.out.println(u.toString());
        }
    }

    private static User findUserById(int id) {
        for (User u : user) {
            if (u.user_id == id) return u;
        }
        return null;
    }

    private static Book findBookById(int id) {
        for (Book b : book) {
            if (b.id == id) return b;
        }
        return null;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.println("=========== LIBRARY MANAGEMENT SYSTEM ============");
            System.out.println("1. ADD BOOK");
            System.out.println("2. DELETE BOOK");
            System.out.println("3. VIEW BOOKS");
            System.out.println("4. BORROW BOOK");
            System.out.println("5. RETURN BOOK");
            System.out.println("6. VIEW USER");
            System.out.println("7. EXIT");
            int choice = sc.nextInt();
            switch (choice) {
                case 1:
                    addBook(sc);
                    break;
                case 2:
                    deleteBook(sc);
                    break;
                case 3:
                    viewBooks();
                    break;
                case 4:
                    borrowBook(sc);
                    break;
                case 5:
                    returnBook(sc);
                    break;
                case 6:
                    viewUser();
                    break;
                case 7:
                    System.out.println("EXIT SUCCESSFULL");
                    return;
                default:
                    System.out.println("INVALID CHOICE");
                    break;
            }
        }
    }
}
