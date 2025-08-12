package dao;

import model.Book;

public class BookDao {
    Book[] books = new Book[10];
    int count = 0;

    public void addBook(Book book) {
        if (count < books.length) {
            books[count] = book;
            count ++;
            System.out.println("Book created.");
        }else{
            System.out.println("The array is full, no more books can be added.");

        }
    }
    public void deleteBook(int id) {
        for (int i = 0; i < count; i++) {
            if (books[i].getId() == id) {
                books[i] = books[count - 1];
                books[count - 1] = null;
                count--;
                System.out.println("Book deleted.");
                return;
            }
        }
        System.out.println("Book not found.");
    }


    public void viewAllBook(){
         for(int i=0;i< count; i++){
             System.out.println(books[i].getTitle() + "-"+ books[i].getPrice());
        }

    }
}
