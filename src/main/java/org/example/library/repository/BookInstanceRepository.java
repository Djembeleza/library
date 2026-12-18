package org.example.library.repository;

import org.example.library.models.BookInstance;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BookInstanceRepository extends JpaRepository<BookInstance, Integer> {

    long countByLoanStatus(BookInstance.LoanStatus loanStatus);
}
