package Revalcy.example.libraryInventory.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import Revalcy.example.libraryInventory.model.Book;
import Revalcy.example.libraryInventory.service.BookService;

@RestController
@RequestMapping("/books") 
public class BookController {
    private final BookService bookService;

    public BookController(BookService bookService){
        this.bookService = bookService;
    }
    
    @GetMapping() 
    public ResponseEntity<List<Book>> getAllBooks(@RequestParam(required = false) Boolean isAvailable){
        List<Book> allBooks = bookService.getAllBooks(isAvailable);
        return ResponseEntity.ok().body(allBooks);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Book> getBookById(@PathVariable Long id){
        Book getBook = bookService.getBookById(id);
        return ResponseEntity.ok().body(getBook);
    }
}
