package com.library.application.controller;

import com.library.application.response.SuccessMessage;
import com.library.application.response.util.ResponseUtils;
import com.library.domain.boundary.LibraryInterface;
import com.library.domain.dto.Book;
import com.library.domain.dto.Borrower;
import com.library.domain.dto.Response;
import com.library.domain.entity.BookEntity;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.util.Collections;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

class LibraryControllerTest {

    @Mock
    private LibraryInterface libraryInterface;

    @Mock
    private ResponseUtils responseUtils;

    @InjectMocks
    private LibraryController libraryController;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void registerBorrower_shouldReturnSuccessMessage() {
        Borrower borrower = new Borrower();
        Response response = Response.builder().name("test").id(1L).build();
        SuccessMessage successMessage = new SuccessMessage("0000", "success", "2024-12-12T10:00:00Z", response);

        when(libraryInterface.registerBorrower(any(Borrower.class))).thenReturn(response);
        when(responseUtils.wrapSuccess(response, HttpStatus.CREATED)).thenReturn(new ResponseEntity<>(successMessage, HttpStatus.CREATED));

        ResponseEntity<SuccessMessage> actualResponse = libraryController.registerBorrower(borrower);

        assertEquals(HttpStatus.CREATED, actualResponse.getStatusCode());
        assertEquals(successMessage, actualResponse.getBody());
        verify(libraryInterface, times(1)).registerBorrower(any(Borrower.class));
    }

    @Test
    void registerBook_shouldReturnSuccessMessage() {
        Book book = new Book();
        Response response = Response.builder().name("test").id(1L).build();
        SuccessMessage successMessage = new SuccessMessage("0000", "success", "2024-12-12T10:00:00Z", response);

        when(libraryInterface.registerBook(any(Book.class))).thenReturn(response);
        when(responseUtils.wrapSuccess(response, HttpStatus.CREATED))
                .thenReturn(new ResponseEntity<>(successMessage, HttpStatus.CREATED));

        ResponseEntity<SuccessMessage> actualResponse = libraryController.registerBook(book);

        assertEquals(HttpStatus.CREATED, actualResponse.getStatusCode());
        assertEquals(successMessage, actualResponse.getBody());
        verify(libraryInterface, times(1)).registerBook(any(Book.class));
    }

    @Test
    void getAllBooks_shouldReturnSuccessMessage() {
        SuccessMessage successMessage = new SuccessMessage("0000", "success", "2024-12-12T10:00:00Z", Collections.emptyList());
        when(libraryInterface.getAllBooks()).thenReturn(Collections.emptyList());
        when(responseUtils.wrapSuccess(Collections.emptyList(), HttpStatus.OK)).thenReturn(new ResponseEntity<>(successMessage, HttpStatus.OK));

        ResponseEntity<SuccessMessage> response = libraryController.getAllBooks();

        assertEquals(HttpStatus.OK, response.getStatusCode());
        verify(libraryInterface, times(1)).getAllBooks();
    }

    @Test
    void borrowBook_shouldReturnSuccessMessage() {
        Long bookId = 1L;
        Long borrowerId = 2L;
        BookEntity bookEntity = new BookEntity();
        SuccessMessage successMessage = new SuccessMessage("0000", "success", "2024-12-12T10:00:00Z", bookEntity);

        when(libraryInterface.borrowBook(bookId, borrowerId)).thenReturn(bookEntity);
        when(responseUtils.wrapSuccess(bookEntity, HttpStatus.OK)).thenReturn(new ResponseEntity<>(successMessage, HttpStatus.OK));

        ResponseEntity<SuccessMessage> response = libraryController.borrowBook(bookId, borrowerId);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(successMessage, response.getBody());
        verify(libraryInterface, times(1)).borrowBook(bookId, borrowerId);
    }

    @Test
    void returnBook_shouldReturnSuccessMessage() {
        Long bookId = 1L;
        Long borrowerId = 2L;
        SuccessMessage successMessage = new SuccessMessage("0000", "success", "2024-12-12T10:00:00Z", "Book returned successfully");
        when(libraryInterface.returnBook(bookId,borrowerId)).thenReturn("Book returned successfully");
        when(responseUtils.wrapSuccess("Book returned successfully", HttpStatus.OK)).thenReturn(new ResponseEntity<>(successMessage, HttpStatus.OK));

        ResponseEntity<SuccessMessage> response = libraryController.returnBook(bookId,borrowerId);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(successMessage, response.getBody());
        verify(libraryInterface, times(1)).returnBook(bookId,borrowerId);
    }
}
