package com.library.domain.service;

import com.library.application.exception.CommonException;
import com.library.application.exception.NotFoundException;
import com.library.domain.dto.Book;
import com.library.domain.dto.Borrower;
import com.library.domain.dto.Response;
import com.library.domain.entity.BookEntity;
import com.library.domain.entity.BorrowerEntity;
import com.library.external.repository.BookRepository;
import com.library.external.repository.BorrowerRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.http.HttpStatus;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class LibraryServiceTest {

    @Mock
    private BookRepository bookRepository;

    @Mock
    private BorrowerRepository borrowerRepository;

    @InjectMocks
    private LibraryService libraryService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testRegisterBorrower_success() {
        Borrower borrower = new Borrower();
        borrower.setName("John Doe");

        BorrowerEntity borrowerEntity = new BorrowerEntity();
        borrowerEntity.setId(1L);
        borrowerEntity.setName("John Doe");

        when(borrowerRepository.save(any(BorrowerEntity.class))).thenReturn(borrowerEntity);

        Response response = libraryService.registerBorrower(borrower);

        assertNotNull(response);
        assertEquals(1L, response.getId());
        assertEquals("John Doe", response.getName());
    }

    @Test
    void testRegisterBorrower_failure() {
        Borrower borrower = new Borrower();
        when(borrowerRepository.save(any(BorrowerEntity.class))).thenThrow(RuntimeException.class);

        CommonException exception = assertThrows(CommonException.class, () -> libraryService.registerBorrower(borrower));

        assertEquals(HttpStatus.INTERNAL_SERVER_ERROR, exception.getStatus());
    }

    @Test
    void testRegisterBook_success() {
        Book book = new Book();
        book.setIsbn("1234567890");
        book.setTitle("Sample Book");
        book.setAuthor("John Author");

        BookEntity bookEntity = new BookEntity();
        bookEntity.setId(1L);
        bookEntity.setIsbn("1234567890");
        bookEntity.setTitle("Sample Book");
        bookEntity.setAuthor("John Author");

        when(bookRepository.findAll()).thenReturn(List.of());
        when(bookRepository.save(any(BookEntity.class))).thenReturn(bookEntity);

        Response response = libraryService.registerBook(book);

        assertNotNull(response);
        assertEquals(1L, response.getId());
        assertEquals("1234567890", response.getName());
    }

    @Test
    void testRegisterBook_duplicateIsbn() {
        Book book = new Book();
        book.setIsbn("1234567890");
        book.setTitle("Sample Book");
        book.setAuthor("John Author");

        BookEntity existingBook = new BookEntity();
        existingBook.setIsbn("1234567890");
        existingBook.setTitle("Different Title");
        existingBook.setAuthor("Different Author");

        when(bookRepository.findAll()).thenReturn(List.of(existingBook));

        CommonException exception = assertThrows(CommonException.class, () -> libraryService.registerBook(book));

        assertEquals(HttpStatus.BAD_REQUEST, exception.getStatus());
    }

    @Test
    void testBorrowBook_success() {
        Long bookId = 1L;
        Long borrowerId = 1L;

        BookEntity bookEntity = new BookEntity();
        bookEntity.setId(bookId);
        bookEntity.setBorrowed(false);

        BorrowerEntity borrowerEntity = new BorrowerEntity();
        borrowerEntity.setId(borrowerId);

        when(bookRepository.findById(bookId)).thenReturn(Optional.of(bookEntity));
        when(borrowerRepository.findById(borrowerId)).thenReturn(Optional.of(borrowerEntity));
        when(bookRepository.save(any(BookEntity.class))).thenReturn(bookEntity);

        BookEntity borrowedBook = libraryService.borrowBook(bookId, borrowerId);

        assertNotNull(borrowedBook);
        assertTrue(borrowedBook.isBorrowed());
    }

    @Test
    void testBorrowBook_notFound() {
        Long bookId = 1L;
        Long borrowerId = 1L;

        BookEntity bookEntity = new BookEntity();
        bookEntity.setId(bookId);
        bookEntity.setBorrowed(true);

        when(bookRepository.findById(bookId)).thenReturn(Optional.of(bookEntity));

        NotFoundException exception = assertThrows(NotFoundException.class, () -> libraryService.borrowBook(bookId, borrowerId));

        assertEquals(HttpStatus.NOT_FOUND, exception.getStatus());
    }
    @Test
    void testBorrowBook_alreadyBorrowed() {
        Long bookId = 1L;
        Long borrowerId = 1L;

        BookEntity bookEntity = new BookEntity();
        bookEntity.setId(bookId);
        bookEntity.setBorrowed(true);

        BorrowerEntity borrowerEntity = new BorrowerEntity();
        borrowerEntity.setId(borrowerId);
        borrowerEntity.setName("Test-2");
        when(bookRepository.findById(bookId)).thenReturn(Optional.of(bookEntity));
        when(borrowerRepository.findById(borrowerId)).thenReturn(Optional.of(borrowerEntity));
        CommonException exception = assertThrows(CommonException.class, () -> libraryService.borrowBook(bookId, borrowerId));

        assertEquals(HttpStatus.BAD_REQUEST, exception.getStatus());
        assertEquals("Book is already borrowed", exception.getMessage());
    }

    @Test
    void testReturnBook_success() {
        Long bookId = 1L;
        Long borrowerId = 1L;
        BookEntity bookEntity = new BookEntity();
        bookEntity.setId(bookId);
        bookEntity.setBorrowed(true);

        when(bookRepository.findByIdAndAndBorrower(bookId,borrowerId)).thenReturn(Optional.of(bookEntity));
        when(bookRepository.save(any(BookEntity.class))).thenReturn(bookEntity);

        String message = libraryService.returnBook(bookId,borrowerId);

        assertEquals("Book returned successfully", message);
    }

    @Test
    void testReturnBook_notBorrowed() {
        Long bookId = 1L;
        Long borrowerId = 1L;
        BookEntity bookEntity = new BookEntity();
        bookEntity.setId(bookId);
        bookEntity.setBorrowed(false);

        when(bookRepository.findByIdAndAndBorrower(bookId,borrowerId)).thenReturn(Optional.of(bookEntity));

        CommonException exception = assertThrows(CommonException.class, () -> libraryService.returnBook(bookId,borrowerId));

        assertEquals(HttpStatus.BAD_REQUEST, exception.getStatus());
    }
}
