package com.example.prestamo.service;

import com.example.prestamo.entity.Loan;
import com.example.prestamo.entity.LoanStatus;

import java.util.List;

public interface LoanService {
    Loan applyLoan(Long userId, Loan loan);
    List<Loan> getLoansForUser(Long userId);
    Loan approveLoan(Long loanId, Long adminId, LoanStatus status);
}
