package view;
import java.util.Scanner;
import service.LibraryService;
import java.util.List;
import model.Book;


public class LibraryView {
private LibraryService libraryService;
private Scanner scanner;

public LibraryView(LibraryService libraryService){
this.libraryService = libraryService;
this .scanner  = new Scanner(System.in);
}
//display library menu
public void displayLibraryMenu(){
    while(true){
         System.out.println("\n== LIBRARY MANAGEMENT==");
          System.out.println("1.Add New Book");
           System.out.println("2.Search Book by Title");
            System.out.println("3.Search Book by Author");
             System.out.println("4.View all Books");
              System.out.println("5.View Available Books");
               System.out.println("6.Borrow Book");
                System.out.println("7.Return Book");
                 System.out.println("8.View Borrowed Books");
                  System.out.println("9.Delete Book");
                   System.out.println("10.Main Menu");
                    System.out.println("Enter Your Choice");

                    int choice = Integer.parseInt(scanner.nextLine());
      switch (choice){
        case 1:
                    addNewBook();
                    break;
                case 2:
                    searchBookByTitle();
                    break;
                case 3:
                    searchBookByAuthor();
                    break;
                case 4:
                    viewAllBooks();
                    break;
                case 5:
                    viewAvailableBooks();
                    break;
                case 6:
                    borrowBook();
                    break;
                case 7:
                    returnBook();
                    break;
                case 8:
                    viewBorrowedBooks();
                    break;
                case 9:
                    deleteBook();
                    break;
                case 10:
                    System.out.println("Returning to Main Menu...");
                    return; // exit loop
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
    }

    // Example method stubs
    private void addNewBook() {
        System.out.print("Enter book title: ");
        String title = scanner.nextLine();
        System.out.print("Enter author: ");
        String author = scanner.nextLine();
        libraryService.addBook(title, author);
        System.out.println("Book added successfully!");
    }

    private void searchBookByTitle() {
        System.out.print("Enter book title: ");
        String title = scanner.nextLine();
        libraryService.searchByTitle(title);
    }
    private void searchBookByAuthor(){
        System.out.println("Enter Author Name");
        String Name = scanner.nextLine();
    libraryService.searchByname(name);
    }
    private void viewAllBooks(){
        List<Book> Books = libraryService.getAllBooks();
        if(books.isEmpty()){
           System.out.println("No books in library");
        }else{
            System.out.println("All books");
        }
    }
    private void viewAvailableBooks(){
        List<Book> Books = libraryService.getAvailableBooks();
        if(books.isEmpty()){
            System.out.println("No books available");
        }else{
            System.out.println("Avilable books");
        }
    }
    //student shoud be able to borrow books from the library it is @override to enable student method to orrow books from the library
    @override
    private void borrowBook(){
        System.out.print("Enter book Title to borrow");
        String title = scanner.nextLine();
        if(libraryService.borrowBook(title)){
            System.out.println("Book borrowed Successfully");
        }else{
            System.out.println("Book not found");
        }
    }
    @override
        private void returnBook(){
            System.out.print("Enter book to return");
            String title = scanner.nextLine();
            if(libraryService.returnBook(title)){
                System.out.println("Book Returned Successfully");
            }else{
                System.out.println("Book not Borrowed");
            }
        }
        @override
        private void viewBorrowedBooks(){
            List<java.awt.print.Book> books = libraryService.nextLine();
            if(books.isEmpty()){
                System.out.println("No borrowed books");
            }else{
                System.out.println("Borrowed books");
            }
        }
        private void deleteBook(){
            System.out.println("Enter book title to delete");
            String title = scanner.nextLine();
            if(libraryService.deleteBook(title)){
                System.out.println("Book deleted successfully");
            }else{
                System.out.println("Book not found");
            }
        }

    }
