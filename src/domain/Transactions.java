package domain;
import domain.enums.TransactionStatus;
import domain.enums.TransactionType;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;


public class Transactions {
    private UUID id;
    private UUID debitAccountId;
    private UUID creditAccountId;
    private Money amount;
    private TransactionType type;
    private TransactionStatus status;
    private String description;
    private LocalDateTime createdAt;
    private LocalDateTime postedAt;
    private List<LedgerEntry> ledgerEntries = new ArrayList<>();

    public Transactions(UUID debitAccountId, UUID creditAccountId, Money amount,
                        TransactionType type, String description) {
        this.id = UUID.randomUUID();
        this.debitAccountId = debitAccountId;
        this.creditAccountId = creditAccountId;
        this.amount = amount;
        this.type = type;
        this.status = TransactionStatus.PENDING; // Default status
        this.description = description;
        this.createdAt = LocalDateTime.now();
    }
    public void post(Account debitAccount, Account creditAccount) {
        if (status != TransactionStatus.PENDING)
            throw new IllegalStateException("Транзакция уже обработана");
        if (debitAccount.getBalance().isLessThan(amount))
            throw new IllegalStateException("Недостаточно средств на дебетовом счёте");

        debitAccount.withdraw(amount);
        ledgerEntries.add(new LedgerEntry(debitAccountId, amount, "DEBIT"));

        creditAccount.deposit(amount);
        ledgerEntries.add(new LedgerEntry(creditAccountId, amount, "CREDIT"));

        status = TransactionStatus.COMPLETED;
        postedAt = LocalDateTime.now();
    }

    public void cancel(String reason) {
        if (status != TransactionStatus.PENDING)
            throw new IllegalStateException("Транзакцию можно отменить только в статусе PENDING");
        status = TransactionStatus.CANCELLED;
        description = reason;
    }

    public void fail(String reason) {
        if (status != TransactionStatus.PENDING)
            throw new IllegalStateException("Транзакцию можно пометить как FAILED только в статусе PENDING");
        status = TransactionStatus.FAILED;
        description = reason;
    }

    public UUID getId() {return id;}

    public UUID getDebitAccountId() {return debitAccountId;}

    public UUID getCreditAccountId() {return creditAccountId;}

    public Money getAmount() {return amount;}

    public TransactionType getType() {return type;}

    public TransactionStatus getStatus() {return status;}

    public String getDescription() {return description;}

    public LocalDateTime getCreatedAt() {return createdAt;}

    public LocalDateTime getPostedAt() {return postedAt;}

    public List<LedgerEntry> getLedgerEntries() {return ledgerEntries;}
}
