package com.example.prestamo.controller;

import com.example.prestamo.entity.Loan;
import com.example.prestamo.entity.LoanStatus;
import com.example.prestamo.service.LoanService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/loans")
public class LoanController {

    private final LoanService loanService;

    public LoanController(LoanService loanService) {
        this.loanService = loanService;
    }

    // Crear solicitud de préstamo
    @PostMapping("/apply/{userId}")
    public Loan applyLoan(@PathVariable Long userId, @RequestBody Loan loan) {
        return loanService.applyLoan(userId, loan);
    }

    // Consultar préstamos de un usuario
    @GetMapping("/user/{userId}")
    public List<Loan> getLoansForUser(@PathVariable Long userId) {
        return loanService.getLoansForUser(userId);
    }

    // Aprobar o rechazar un préstamo (solo admin en el futuro)
    @PutMapping("/{loanId}/approve")
    public Loan approveLoan(@PathVariable Long loanId,
                            @RequestParam Long adminId,
                            @RequestParam LoanStatus status) {
        return loanService.approveLoan(loanId, adminId, status);
    }
}
