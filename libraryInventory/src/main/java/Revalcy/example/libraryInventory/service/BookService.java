package Revalcy.example.libraryInventory.service;

import java.util.List;

import org.springframework.stereotype.Service;

import Revalcy.example.libraryInventory.exception.BookNotFoundException;
import Revalcy.example.libraryInventory.model.Book;
import Revalcy.example.libraryInventory.repository.BookRepository;

@Service 
public class BookService {
    
    private final BookRepository bookRepository;
    
    public BookService(BookRepository bookRepository){
        this.bookRepository = bookRepository;
    }

    public List<Book> getAllBooks(Boolean isAvailable){
        if(isAvailable == null){
            return bookRepository.findAll();
        }

        return bookRepository.findByIsAvailable(isAvailable);
    }

    public Book getBookById(Long id){
        return bookRepository.findById(id).orElseThrow(() -> new BookNotFoundException(id));
    }
}
