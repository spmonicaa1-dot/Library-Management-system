package com.kce.library.model;

public class Book {
    private String isbn;
    private String title;
    private Author author;
    private int stock;

    public Book(String isbn, String title, Author author, int stock) {
        this.isbn = isbn;
        this.title = title;
        this.author = author;
        this.stock = stock;
    }

    
    public String getIsbn() {
		return isbn;
	}


	public void setIsbn(String isbn) {
		this.isbn = isbn;
	}


	public String getTitle() {
		return title;
	}


	public void setTitle(String title) {
		this.title = title;
	}


	public Author getAuthor() {
		return author;
	}


	public void setAuthor(Author author) {
		this.author = author;
	}


	public int getStock() {
		return stock;
	}


	public void setStock(int stock) {
		this.stock = stock;
	}


	public boolean isAvailable() { return stock > 0; }
    public void reduceStock() { stock--; }
    public void increaseStock() { stock++; }

    @Override
    public String toString() {
        return isbn + " - " + title + " by " + author.getName() + " (Stock: " + stock + ")";
    }
}
