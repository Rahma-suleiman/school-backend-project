package com.example.school.service;

import java.util.List;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.school.dto.BookDTO;
import com.example.school.entity.Book;
import com.example.school.entity.Student;
import com.example.school.repository.BookRepository;
import com.example.school.repository.StudentRepository;

import jakarta.transaction.Transactional;

@Service
@Transactional
public class BookService {
    @Autowired
    private BookRepository bookRepository;

    @Autowired
    private StudentRepository studentRepository;

    @Autowired
    private ModelMapper modelMapper;

    public BookDTO createBook(BookDTO bookDTO) {
        // Fetch the Student entity by the provided studentId
        Student student = studentRepository.findById(bookDTO.getStudentId())
                .orElseThrow(() -> new IllegalStateException("Invalid student ID"));
        // Map the BookDTO to the Book entity
        Book book = modelMapper.map(bookDTO, Book.class);

        // Set the relationship between Book and Student
        book.setStudent(student);

        Book savedBook = bookRepository.save(book);

        return modelMapper.map(savedBook, BookDTO.class);
    }

    public BookDTO getBookById(Long id) {
        Book book = bookRepository.findById(id)
                .orElseThrow(() -> new IllegalStateException("Book not found"));
        return modelMapper.map(book, BookDTO.class);
    }

    public List<BookDTO> getAllBooks() {
        List<Book> books = bookRepository.findAll();
        return books.stream()
                .map(book -> modelMapper.map(book, BookDTO.class))
                .collect(Collectors.toList());
    }

    public BookDTO updateBook(Long id, BookDTO bookDTO) {
        // Fetch the existing Book entity by bookId
        Book existingBook = bookRepository.findById(id)
                .orElseThrow(() -> new IllegalStateException("book not found"));
        // Map the fields from BookDTO to the existing Book entity
        modelMapper.map(bookDTO, existingBook);

        // Fetch the Student entity by studentId from the BookDTO
        Student student = studentRepository.findById(bookDTO.getStudentId())
                .orElseThrow(() -> new RuntimeException("Student not found with ID: " + bookDTO.getStudentId()));

        // Set the relationship between the Book and Student
        existingBook.setStudent(student);

        // Save the updated Book entity
        Book updatedBook = bookRepository.save(existingBook);

        // Convert the updated Book entity back to BookDTO and return it
        return modelMapper.map(updatedBook, BookDTO.class);

    }

    public void deleteBook(Long id) {

        bookRepository.deleteById(id);
    }

  

}
