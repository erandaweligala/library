package com.library.domain.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.library.application.exception.CommonException;
import com.library.application.exception.NotFoundException;
import com.library.domain.boundary.LibraryInterface;
import com.library.domain.dto.Book;
import com.library.domain.dto.Borrower;
import com.library.domain.dto.Response;
import com.library.domain.entity.BookEntity;
import com.library.domain.entity.BorrowerEntity;
import com.library.external.repository.BookRepository;
import com.library.external.repository.BorrowerRepository;
import lombok.SneakyThrows;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class LibraryService implements LibraryInterface {
    private final BookRepository bookRepository;
    private final BorrowerRepository borrowerRepository;


    public LibraryService(BookRepository bookRepository, BorrowerRepository borrowerRepository) {
        this.bookRepository = bookRepository;
        this.borrowerRepository = borrowerRepository;
    }

    @Override
    public Response registerBorrower(Borrower borrower) {
        try {
            ObjectMapper objectMapper = new ObjectMapper();
            BorrowerEntity borrowerEntity = objectMapper.convertValue(borrower, BorrowerEntity.class);
            BorrowerEntity save = borrowerRepository.save(borrowerEntity);
            return Response.builder()
                    .id(save.getId())
                    .name(save.getName())
                    .build();

        } catch (Exception ex) {
            throw new CommonException("An unexpected error occurred while borrower registering fail", HttpStatus.INTERNAL_SERVER_ERROR, ex);
        }
    }

    @Override
    public Response registerBook(Book book) {
        try {
            ObjectMapper objectMapper = new ObjectMapper();
            BookEntity bookEntity = objectMapper.convertValue(book, BookEntity.class);
            Optional<BookEntity> existingBook = bookRepository.findAll().stream()
                    .filter(b -> b.getIsbn().equals(book.getIsbn()) &&
                            (!b.getTitle().equals(book.getTitle()) || !b.getAuthor().equals(book.getAuthor())))
                    .findFirst();
            if (existingBook.isPresent()) {
                throw new CommonException(String.format(
                        "A book with ISBN '%s' already exists but with a different title ('%s') or author ('%s').",
                        book.getIsbn(), book.getTitle(), book.getAuthor()
                ), HttpStatus.BAD_REQUEST);
            }
            BookEntity save = bookRepository.save(bookEntity);
            return Response.builder()
                    .id(save.getId())
                    .name(save.getIsbn())
                    .build();
        }catch (CommonException ex){
            throw ex;
        } catch (Exception ex) {
            throw new CommonException("An unexpected error occurred while registering the book", HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @Override
    public List<BookEntity> getAllBooks() {
        try {
            return bookRepository.findAll();
        } catch (Exception ex) {
            throw new CommonException("An unexpected error occurred while getting the books", HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @Override
    public BookEntity borrowBook(Long bookId, Long borrowerId) {
        try {
            Optional<BookEntity> bookOpt = bookRepository.findById(bookId);
            Optional<BorrowerEntity> borrowerOpt = borrowerRepository.findById(borrowerId);
            if (bookOpt.isEmpty() || borrowerOpt.isEmpty()) {
                throw new NotFoundException("Book or Borrower not found", "0005", HttpStatus.NOT_FOUND);
            }
            BookEntity book = bookOpt.get();
            if (book.isBorrowed()) {
                throw new CommonException("Book is already borrowed", HttpStatus.BAD_REQUEST);
            }

            book.setBorrowed(true);
            book.setBorrower(borrowerId);
            return bookRepository.save(book);
        }catch (CommonException | NotFoundException ex){
            throw ex;
        } catch (Exception ex) {
            throw new CommonException("An unexpected error occurred while borrowing the book", HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @Override
    public String returnBook(Long bookId,Long borrowerId) {
        try {
            Optional<BookEntity> bookOpt = bookRepository.findByIdAndAndBorrower(bookId,borrowerId);
            if (bookOpt.isEmpty()) {
                throw new NotFoundException("Book not found", "0005", HttpStatus.NOT_FOUND);
            }

            BookEntity book = bookOpt.get();
            if (!book.isBorrowed()) {
                throw new CommonException("Book is not currently borrowed", HttpStatus.BAD_REQUEST);

            }
            book.setBorrowed(false);
            book.setBorrower(null);
            bookRepository.save(book);
            return "Book returned successfully";
        }catch (CommonException | NotFoundException ex){
            throw ex;
        } catch (Exception ex) {
            throw new CommonException("An unexpected error occurred while book returning failed", HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
}
