package com.library.application.controller;

import com.library.application.response.SuccessMessage;
import com.library.application.response.util.ResponseUtils;
import com.library.domain.boundary.LibraryInterface;
import com.library.domain.dto.Book;
import com.library.domain.dto.Borrower;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/api/library")
public class LibraryController {

    private final LibraryInterface libraryInterface;
    private final ResponseUtils responseUtils;

    public LibraryController(LibraryInterface libraryInterface, ResponseUtils responseUtils) {
        this.libraryInterface = libraryInterface;
        this.responseUtils = responseUtils;
    }

    @PostMapping("/borrowers")
    public ResponseEntity<SuccessMessage> registerBorrower(@RequestBody @Valid Borrower borrower) {
        return responseUtils.wrapSuccess(libraryInterface.registerBorrower(borrower),HttpStatus.CREATED);
    }

    @PostMapping("/books")
    public ResponseEntity<SuccessMessage>  registerBook(@RequestBody @Valid Book book) {
        return responseUtils.wrapSuccess(libraryInterface.registerBook(book), HttpStatus.CREATED);
    }

    @GetMapping("/books")
    public ResponseEntity<SuccessMessage> getAllBooks() {
        return responseUtils.wrapSuccess(libraryInterface.getAllBooks(), HttpStatus.OK);
    }

    @PostMapping("/borrow/{bookId}/{borrowerId}")
    public ResponseEntity<SuccessMessage> borrowBook(@PathVariable Long bookId, @PathVariable Long borrowerId) {
        return responseUtils.wrapSuccess(libraryInterface.borrowBook(bookId, borrowerId), HttpStatus.OK);
    }

    @PostMapping("/return/{bookId}/{borrowerId}")
    public ResponseEntity<SuccessMessage> returnBook(@PathVariable Long bookId,@PathVariable Long borrowerId) {
        return responseUtils.wrapSuccess(libraryInterface.returnBook(bookId,borrowerId), HttpStatus.OK);
    }

}
