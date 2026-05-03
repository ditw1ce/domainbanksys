package domain;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.UUID;

public class AccountStatement {
    private UUID id;
    private UUID accountId;
    private LocalDate statementDate;
    private Money openingBalance;
    private Money closingBalance;
    private Money totalCredits;
    private Money totalDebits;
    private LocalDateTime generatedAt;

    public AccountStatement(UUID accountId, LocalDate statementDate,
                            Money openingBalance, Money closingBalance,
                            Money totalCredits, Money totalDebits) {
        this.id = UUID.randomUUID();
        this.accountId = accountId;
        this.statementDate = statementDate;
        this.openingBalance = openingBalance;
        this.closingBalance = closingBalance;
        this.totalCredits = totalCredits;
        this.totalDebits = totalDebits;
        this.generatedAt = LocalDateTime.now();
    }

    public boolean isConsistent() {
        Money expected = openingBalance.add(totalCredits).subtract(totalDebits);
        return expected.getAmount().compareTo(closingBalance.getAmount()) == 0;
    }

    public UUID getId(){ return id; }

    public UUID getAccountId(){ return accountId; }

    public LocalDate getStatementDate(){ return statementDate; }

    public Money getOpeningBalance(){ return openingBalance; }

    public Money getClosingBalance(){ return closingBalance; }

    public Money getTotalCredits(){ return totalCredits; }

    public Money getTotalDebits(){ return totalDebits; }

    public LocalDateTime getGeneratedAt(){ return generatedAt; }
}