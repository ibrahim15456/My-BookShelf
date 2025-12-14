package org.meicode.myapplication;

import java.util.ArrayList;

public class BooksManager {

    private static BooksManager instance;

    private final ArrayList<Book> currentlyReadingBooks;
    private final ArrayList<Book> alreadyReadBooks;
    private final ArrayList<Book> wishListBooks;
    private final ArrayList<Book> favouriteBooks;   // NEW ⭐

    private BooksManager() {
        currentlyReadingBooks = new ArrayList<>();
        alreadyReadBooks = new ArrayList<>();
        wishListBooks = new ArrayList<>();
        favouriteBooks = new ArrayList<>();
    }

    public static synchronized BooksManager getInstance() {
        if (instance == null) {
            instance = new BooksManager();
        }
        return instance;
    }

    public ArrayList<Book> getCurrentlyReadingBooks() { return currentlyReadingBooks; }
    public ArrayList<Book> getAlreadyReadBooks() { return alreadyReadBooks; }
    public ArrayList<Book> getWishListBooks() { return wishListBooks; }
    public ArrayList<Book> getFavouriteBooks() { return favouriteBooks; } // NEW

    public void addBookToCurrentlyReading(Book book) {
        for (Book b : currentlyReadingBooks)
            if (b.getId() == book.getId()) return;
        currentlyReadingBooks.add(book);
    }

    public void addBookToAlreadyRead(Book book) {
        for (Book b : alreadyReadBooks)
            if (b.getId() == book.getId()) return;
        alreadyReadBooks.add(book);
    }

    public void addBookToWishList(Book book) {
        for (Book b : wishListBooks)
            if (b.getId() == book.getId()) return;
        wishListBooks.add(book);
    }

    // ⭐⭐ NEW — FAVOURITE CONTROL
    public void addBookToFavourite(Book book) {
        for (Book b : favouriteBooks)
            if (b.getId() == book.getId()) return;
        favouriteBooks.add(book);
    }

    public void removeBookFromFavourite(Book book) {
        favouriteBooks.removeIf(b -> b.getId() == book.getId());
    }
}
