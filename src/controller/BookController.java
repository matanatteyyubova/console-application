package controller;

import service.BookService;

import java.util.Scanner;

public class BookController {
    private BookService bookService = new BookService();
    Scanner scanner = new Scanner(System.in);

    public void start(){
         while (true){
             System.out.println("\n1.  Add new book  ");
             System.out.println("2. View all books  ");
             System.out.println("3. Delete a book by id ");
             System.out.println("0. Exit");
             System.out.print("Choice: ");

             int choice = scanner.nextInt();
             scanner.nextLine();



             switch (choice){
                 case 1:
                     System.out.println("Author: ");
                     String author = scanner.nextLine();
                     System.out.println("ID: ");
                     int id = scanner.nextInt();
                     scanner.nextLine();
                     System.out.println("Title: ");
                     String  title = scanner.nextLine();
                     System.out.println("Price: ");
                     int price = scanner.nextInt();
                     bookService.createItems(author,id,title,price);
                     break;
                 case 2 :
                     bookService.listItems();
                     break;

                 case 3 :
                     System.out.println("ID daxil edin:");
                     int deleteId = scanner.nextInt();
                     bookService.removeItem(deleteId);
                     break;

                 case 0:
                     return;

                 default:
                     System.out.println("Wrong choice");
             }
         }

    }
}
