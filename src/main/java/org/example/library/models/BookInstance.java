package org.example.library.models;

import jakarta.persistence.*;
import jakarta.validation.constraints.PastOrPresent;

import java.time.LocalDate;

@Entity
public class BookInstance extends BaseEntity {

    public enum LoanStatus {
        MAINTENANCE,
        ON_LOAN,
        AVAILABLE,
        RESERVED
    }

    @ManyToOne
    private Book book;

    private String imprint;

    @PastOrPresent
    @Column(name = "due_back")
    private LocalDate dueBack;


    @ManyToOne
    private User borrower;

    @Enumerated(EnumType.STRING)
    @Column(name = "loan_status")
    private LoanStatus loanStatus;

    public User getBorrower() {
        return borrower;
    }

    public void setBorrower(User borrower) {
        this.borrower = borrower;
    }

    protected BookInstance() {}

}