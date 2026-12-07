package Revalcy.example.libraryInventory.dto;

import Revalcy.example.libraryInventory.model.Book;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class CreateBookRequestDTO {
    
    @NotBlank(message = "Title is required")
    private String title;

    @NotBlank(message = "Author is required")
    private String author;

    @NotNull(message = "ISBN is required")
    private Long isbn;

    @Min(value = 1000, message = "Invalid year")
    @Max(value = 2200, message = "Invalid year")
    private int publishedYear;

    private boolean isAvailable;

    public CreateBookRequestDTO(){}
    public CreateBookRequestDTO(Book book){
        this.title = book.getTitle();
        this.author = book.getAuthor();
        this.isbn = book.getIsbn();
        this.publishedYear = book.getPublishedYear();
        this.isAvailable = book.isAvailable();
    }

    public String getTitle(){
        return title;
    }

    public void setTitle(String title){
        this.title = title;
    }

    public String getAuthor(){
        return author;
    }

    public void setAuthor(String author){
        this.author = author;
    }

    public Long getIsbn(){
        return isbn;
    }

    public void setIsbn(Long isbn){
        this.isbn = isbn;
    }

    public int getPublishedYear(){
        return publishedYear;
    }

    public void setPublishedYear(int publishedYear){
        this.publishedYear = publishedYear;
    }

    public boolean isAvailable(){
        return isAvailable;
    }

    public void setIsAvailable(boolean isAvailable){
        this.isAvailable = isAvailable;
    }

    public Book toEntity(){
        Book book = new Book(this.title, this.author, this.isbn, this.publishedYear);
        book.setIsAvailable(this.isAvailable);
        return book;
    }
}
