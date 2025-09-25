import java.util.Scanner;

public class LibraryManagementSystem {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        BookOP bookOP = new BookOP();
        StudentOP studentOP = new StudentOP();
        LibrarianOP librarianOP = new LibrarianOP();

        while (true) {
            System.out.println("\n===== LIBRARY MENU =====");
            System.out.println("1. Add Book");
            System.out.println("2. View Books");
            System.out.println("3. Update Book");
            System.out.println("4. Delete Book");
            System.out.println("5. Add Student");
            System.out.println("6. View Students");
            System.out.println("7. Update Student");
            System.out.println("8. Delete Student");
            System.out.println("9. Add Librarian");
            System.out.println("10. View Librarians");
            System.out.println("11. Update Librarian");
            System.out.println("12. Delete Librarian");
            System.out.println("0. Exit");
            System.out.print("Enter choice: ");
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Enter Book ID: ");
                    String bid = sc.nextLine();
                    System.out.print("Enter Title: ");
                    String btitle = sc.nextLine();
                    System.out.print("Enter Author: ");
                    String bauthor = sc.nextLine();
                    bookOP.addBook(new Book(bid, btitle, bauthor));
                    break;
                case 2: bookOP.getAllBooks(); break;
                case 3:
                    System.out.print("Enter Book ID: ");
                    String ubid = sc.nextLine();
                    System.out.print("Enter New Title: ");
                    String nt = sc.nextLine();
                    System.out.print("Enter New Author: ");
                    String na = sc.nextLine();
                    bookOP.updateBook(ubid, nt, na);
                    break;
                case 4:
                    System.out.print("Enter Book ID to delete: ");
                    String dbid = sc.nextLine();
                    bookOP.deleteBook(dbid);
                    break;
                case 5:
                    System.out.print("Enter Student ID: ");
                    String sid = sc.nextLine();
                    System.out.print("Enter Name: ");
                    String sname = sc.nextLine();
                    System.out.print("Enter Course: ");
                    String scourse = sc.nextLine();
                    studentOP.addStudent(new Student(sid,sname, scourse));
                    break;
                case 6: studentOP.getAllStudents(); break;
                case 7:
                    System.out.print("Enter Student ID: ");
                    String usid = sc.nextLine();
                    System.out.print("Enter New Name: ");
                    String nsn = sc.nextLine();
                    System.out.print("Enter New Course: ");
                    String nsc = sc.nextLine();
                    studentOP.updateStudent(usid, nsn, nsc);
                    break;
                case 8:
                    System.out.print("Enter Student ID to delete: ");
                    String dsid = sc.nextLine();
                    studentOP.deleteStudent(dsid);
                    break;
                case 9:
                    System.out.print("Enter Librarian ID: ");
                    String lid = sc.nextLine();
                    System.out.print("Enter Name: ");
                    String lname = sc.nextLine();
                    System.out.print("Enter Department: ");
                    String ldept = sc.nextLine();
                    librarianOP.addLibrarian(new Librarian(lid,lname, ldept));
                    break;
                case 10: librarianOP.getAllLibrarians(); break;
                case 11:
                    System.out.print("Enter Librarian ID: ");
                    String ulid = sc.nextLine();
                    System.out.print("Enter New Name: ");
                    String nln = sc.nextLine();
                    System.out.print("Enter New Department: ");
                    String nld = sc.nextLine();
                    librarianOP.updateLibrarian(ulid, nln, nld);
                    break;
                case 12:
                    System.out.print("Enter Librarian ID to delete: ");
                    String dlid = sc.nextLine();
                    librarianOP.deleteLibrarian(dlid);
                    break;
                case 0: System.exit(0);
                default: System.out.println("Invalid choice!");
            }
        }
    }
}
