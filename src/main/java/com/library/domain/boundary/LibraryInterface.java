package com.library.domain.boundary;

import com.library.domain.dto.Book;
import com.library.domain.dto.Borrower;
import com.library.domain.dto.Response;
import com.library.domain.entity.BookEntity;

import java.util.List;

public interface LibraryInterface {
    Response registerBorrower(Borrower borrower);
    Response registerBook(Book book);
    List<BookEntity> getAllBooks();
    BookEntity borrowBook(Long bookId, Long borrowerId);
    String returnBook(Long bookId,Long borrowerId);
}
