package com.bank.transaction.entity;

import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "transactions")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class TransactionEntity {

    @Id
    @Column(name = "transaction_id", length = 50)
    private String transactionId;

    @Column(name = "from_account_id", length = 50, nullable = false)
    private String fromAccountId;

    @Column(name = "to_account_id", length = 50, nullable = false)
    private String toAccountId;

    @Column(name = "amount", precision = 19, scale = 2, nullable = false)
    private BigDecimal amount;

    @Column(name = "currency", length = 3, nullable = false)
    private String currency;

    @Column(name = "description", length = 255)
    private String description;

    @Enumerated(EnumType.STRING)
    @Column(name = "status", length = 20, nullable = false)
    private TransferStatus status;

    @Column(name = "timestamp", nullable = false)
    private LocalDateTime timestamp;

    @Column(name = "from_account_balance", precision = 19, scale = 2, nullable = false)
    private BigDecimal fromAccountBalance;

    @Column(name = "to_account_balance", precision = 19, scale = 2, nullable = false)
    private BigDecimal toAccountBalance;

    public enum TransferStatus {
        COMPLETED, FAILED
    }
}
