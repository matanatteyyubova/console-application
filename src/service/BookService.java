package service;

import dao.BookDao;
import model.Book;

public class BookService {
    private BookDao bookDao = new BookDao();

    public void createItems(String author, int id, String title, int price) {
        if (id <= 0) {
            System.out.println("Book ID must be greater than zero.");
            return;
        }
        if (author == null || author.trim().isEmpty()) {
            System.out.println("Author name cannot be empty.");
            return;
        }
        if (title == null || title.trim().isEmpty()) {
            System.out.println("Book title cannot be empty.");
            return;
        }
        if (price < 0) {
            System.out.println("Price cannot be negative.");
            return;
        }
        bookDao.addBook(new Book(author, id, title, price));
        System.out.println("Book added successfully.");
    }

    public void listItems() {
        bookDao.viewAllBook();
    }

    public void removeItem(int id) {
        if (id <= 0) {
            System.out.println("Please provide a valid ID to delete.");
            return;
        }
        bookDao.deleteBook(id);

    }
}
