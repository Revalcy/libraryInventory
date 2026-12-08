package Revalcy.example.libraryInventory.service;

import java.util.List;

import org.springframework.stereotype.Service;

import Revalcy.example.libraryInventory.dto.UpdateBookRequestDTO;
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

    public Book createBook(Book book){
        Book newBook = bookRepository.save(book);
        return newBook;
    }

    public Book updateBook(Long id, UpdateBookRequestDTO dto){
        Book updateBook = getBookById(id);
        updateBook.setTitle(dto.getTitle());
        updateBook.setAuthor(dto.getAuthor());
        updateBook.setIsbn(dto.getIsbn());
        updateBook.setPublishedYear(dto.getPublishedYear());
        updateBook.setIsAvailable(dto.isAvailable());

        return bookRepository.save(updateBook);
    }

    public void deleteBook(Long id){
        if(!bookRepository.existsById(id)){
            throw new BookNotFoundException(id);
        }
        bookRepository.deleteById(id);
    }
}
