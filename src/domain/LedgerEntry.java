package domain;

import java.time.LocalDate;
import java.time.LocalDateTime;

import java.util.UUID;


public class LedgerEntry {
    private UUID id;
    private UUID accountId;
    private Money amount;
    private UUID transactionId;
    private String entryType; // "DEBIT" or "CREDIT"
    private LocalDateTime createdAt;


    public LedgerEntry(UUID accountId, Money amount, String entryType) {
        this.id = UUID.randomUUID();
        this.accountId = accountId;
        this.amount = amount;
        this.entryType = entryType;
        this.createdAt = LocalDateTime.now();
    }


    public UUID getId() {return id;}

    public UUID getAccountId() {return accountId;}

    public Money getAmount() {return amount;}

    public UUID getTransactionId() {return transactionId;}

    public String getEntryType() {return entryType;}

    public LocalDateTime getCreatedAt() {return createdAt;}

}
