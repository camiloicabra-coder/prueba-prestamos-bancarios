package com.example.prestamo.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "loans")
@Getter @Setter
public class Loan {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name="user_id", nullable=false)
    private User user;

    @Column(nullable=false, precision=12, scale=2)
    private BigDecimal amount;

    @Column(name="term_months", nullable=false)
    private Integer termMonths;

    @Enumerated(EnumType.STRING)
    private LoanStatus status = LoanStatus.PENDING;

    private LocalDateTime requestedAt = LocalDateTime.now();
    private Long approvedBy;
    private LocalDateTime decisionAt;
    private BigDecimal interestRate;
}
