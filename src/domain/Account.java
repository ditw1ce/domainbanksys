package domain;

import java.util.UUID;
import java.math.BigDecimal;
import domain.enums.AccountType;
import domain.enums.Currency;

public class Account {
    private UUID id;
    private UUID clientId;
    private Money balance;
    private AccountType accountType;
    private String accountNumber;
    private Currency currency;
    private boolean isActive;

    public Account(UUID clientId, Money balance, AccountType accountType,
                   String accountNumber, Currency currency) {
        this.id = UUID.randomUUID();
        this.clientId = clientId;
        this.balance = new Money(BigDecimal.ZERO, currency);
        this.accountType = accountType;
        this.accountNumber = accountNumber;
        this.currency = currency;
        this.isActive = true;
    }

    public void deposit(Money amount) {
        if (amount.isZero())
            throw new IllegalArgumentException("Сумма пополнения должна быть положительной");
        balance = balance.add(amount);
    }

    public void withdraw(Money amount) {
        if (amount.isZero())
            throw new IllegalArgumentException("Сумма списания должна быть положительной");
        if (balance.isLessThan(amount))
            throw new IllegalStateException("Недостаточно средств");
        balance = balance.subtract(amount);
    }

    public void close() {
        if (!balance.isZero())
            throw new IllegalStateException("Нельзя закрыть счёт с ненулевым балансом");
        isActive = false;
    }

    public UUID getId()               { return id; }
    public UUID getClientId()         { return clientId; }
    public Money getBalance()    { return balance; }
    public AccountType getAccountType() { return accountType; }
    public String getAccountNumber()  { return accountNumber; }
    public Currency getCurrency()     { return currency; }
    public boolean isActive()         { return isActive; }
}