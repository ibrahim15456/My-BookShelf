package org.meicode.myapplication;

public class Book {

    private int id;
    private String title;
    private String author;
    private int pages;
    private int image;
    private int progress;
    private String description;        // ⭐ NEW
    private int clickCount = 0;
    private boolean isFavorite = false;

    // 🔹 Constructor الجديد
    public Book(int id, String title, String author, int pages,
                int image, int progress, String description) {

        this.id = id;
        this.title = title;
        this.author = author;
        this.pages = pages;
        this.image = image;
        this.progress = progress;
        this.description = description;
    }

    // 🔹 Getters
    public int getId() { return id; }
    public String getTitle() { return title; }
    public String getAuthor() { return author; }
    public int getPages() { return pages; }
    public int getImage() { return image; }
    public int getProgress() { return progress; }
    public String getDescription() { return description; }   // ⭐ NEW
    public int getClickCount() { return clickCount; }
    public boolean isFavorite() { return isFavorite; }

    // 🔹 Setters
    public void setFavorite(boolean fav) {
        this.isFavorite = fav;
    }

    public void incrementClickCount() {
        clickCount++;
    }
}
