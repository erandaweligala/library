package com.library.external.repository;

import com.library.domain.entity.BookEntity;
import lombok.NonNull;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface BookRepository extends JpaRepository<BookEntity,Long> {
    Optional<BookEntity> findByIdAndAndBorrower(Long id,Long borrower);
}
