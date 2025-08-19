package com.example.school.controller;

import com.example.school.dto.BookDTO;
import com.example.school.service.BookService;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/api/school/book")
// @CrossOrigin(origins = "*") // Allows all origins
public class BookController {
    @Autowired
    private BookService bookService;

    @PostMapping
    public ResponseEntity<BookDTO> createBook(@RequestBody BookDTO bookDTO) {
        BookDTO bookcreated = bookService.createBook(bookDTO);
        return new ResponseEntity<>(bookcreated,HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public ResponseEntity<BookDTO> getBookById(@PathVariable Long id) {
        BookDTO book = bookService.getBookById(id);
        return ResponseEntity.ok(book);
    }

    @GetMapping
    public ResponseEntity<List<BookDTO>> getAllBooks() {
        List<BookDTO> getBooks = bookService.getAllBooks();
        return ResponseEntity.ok(getBooks);
    }

    @PutMapping("/{id}")
    public ResponseEntity<BookDTO> updateBook(@PathVariable Long id, @RequestBody BookDTO bookDTO) {
        BookDTO updateBookDTO = bookService.updateBook(id,bookDTO);
        return ResponseEntity.ok(updateBookDTO);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteBook(@PathVariable Long id) {
        bookService.deleteBook(id);
        return ResponseEntity.noContent().build();
    }
    
    
}
// How to post book
// {
//     "id": 0,
//     "bookname": "My Demon",
//     "studentId": 17
//   }