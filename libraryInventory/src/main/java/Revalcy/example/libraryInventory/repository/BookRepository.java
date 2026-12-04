package Revalcy.example.libraryInventory.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import Revalcy.example.libraryInventory.model.Book;

public interface BookRepository extends JpaRepository<Book, Long>{
    List<Book> findByIsAvailable(boolean isAvailable);
}
