package org.example.library.services;

import org.example.library.dto.DashboardStats;
import org.example.library.models.BookInstance;
import org.example.library.repository.AuthorRepository;
import org.example.library.repository.BookInstanceRepository;
import org.example.library.repository.BookRepository;
import org.springframework.stereotype.Service;

@Service
public class DashboardService {

    private final BookRepository bookRepository;
    private final BookInstanceRepository bookInstanceRepository;
    private final AuthorRepository authorRepository;

    public DashboardService(
            BookRepository bookRepository,
            BookInstanceRepository bookInstanceRepository,
            AuthorRepository authorRepository
    ) {
        this.bookRepository = bookRepository;
        this.bookInstanceRepository = bookInstanceRepository;
        this.authorRepository = authorRepository;
    }

    public DashboardStats getDashboardStats() {

        long numBooks = bookRepository.count();

        long numInstances = bookInstanceRepository.count();

        long numInstancesAvailable =
                bookInstanceRepository.countByLoanStatus(BookInstance.LoanStatus.AVAILABLE);

        long numAuthors = authorRepository.count();

        return new DashboardStats(
                numBooks,
                numInstances,
                numInstancesAvailable,
                numAuthors
        );
    }
}