package Revalcy.example.libraryInventory.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import Revalcy.example.libraryInventory.dto.CreateBookRequestDTO;
import Revalcy.example.libraryInventory.dto.UpdateBookRequestDTO;
import Revalcy.example.libraryInventory.model.Book;
import Revalcy.example.libraryInventory.service.BookService;
import jakarta.validation.Valid;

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

    @PostMapping()
    public ResponseEntity<Book> createBook(@Valid @RequestBody CreateBookRequestDTO dto){
        Book newBook = bookService.createBook(dto.toEntity());
        return ResponseEntity.status(HttpStatus.CREATED).body(newBook);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Book> updateBook(@PathVariable Long id, @Valid @RequestBody UpdateBookRequestDTO dto){
        Book updateBook = bookService.updateBook(id, dto);
        return ResponseEntity.ok(updateBook);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteBook(@PathVariable Long id){
        bookService.deleteBook(id);
        return ResponseEntity.noContent().build();
    }
}
