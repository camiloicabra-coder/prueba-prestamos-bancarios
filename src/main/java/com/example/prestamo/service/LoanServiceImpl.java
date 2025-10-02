package com.example.prestamo.service;

import com.example.prestamo.entity.Loan;
import com.example.prestamo.entity.LoanStatus;
import com.example.prestamo.entity.User;
import com.example.prestamo.repository.LoanRepository;
import com.example.prestamo.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class LoanServiceImpl implements LoanService {

    private final LoanRepository loanRepo;
    private final UserRepository userRepo;

    public LoanServiceImpl(LoanRepository loanRepo, UserRepository userRepo) {
        this.loanRepo = loanRepo;
        this.userRepo = userRepo;
    }

    @Override
    public Loan applyLoan(Long userId, Loan loan) {
        User user = userRepo.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));
        loan.setUser(user);
        loan.setStatus(LoanStatus.PENDING);
        loan.setRequestedAt(LocalDateTime.now());
        return loanRepo.save(loan);
    }

    @Override
    public List<Loan> getLoansForUser(Long userId) {
        return loanRepo.findByUserId(userId);
    }

    @Override
    @Transactional
    public Loan approveLoan(Long loanId, Long adminId, LoanStatus status) {
        Loan loan = loanRepo.findById(loanId)
                .orElseThrow(() -> new RuntimeException("Loan not found"));
        loan.setStatus(status);
        loan.setApprovedBy(adminId);
        loan.setDecisionAt(LocalDateTime.now());
        return loanRepo.save(loan);
    }
}
