package library.entity;

import java.util.ArrayList;
import java.util.List;

public class Library {
    private List<Book> books = new ArrayList<>();
    private int nextId = 1;

    public void addBook(String title, String author) {
        Book book = new Book(nextId++, title, author);
        books.add(book);
    }

    public void getAllBooks() {
        if (books.isEmpty()) {
            System.out.println("Library is empty!");
        } else {
            for (Book book : books) {
                System.out.println(book);
            }
        }
    }

    public Book getBookById(int id) {
        for (Book book : books) {
            if (book.getId() == id) {
                return book;
            }
        }
        return null;
    }

    public boolean removeBook(int id) {
        return books.removeIf(book -> book.getId() == id);
    }
}


