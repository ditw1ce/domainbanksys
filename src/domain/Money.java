package domain;

import domain.enums.Currency;
import java.math.BigDecimal;
import java.math.RoundingMode;

public class Money {
    private BigDecimal amount;
    private Currency currency;

    public Money(BigDecimal amount, Currency currency) {
        this.amount = amount.setScale(2, RoundingMode.HALF_UP);
        this.currency = currency;
    }

    public Money add(Money other) {
        if (this.currency != other.currency)
            throw new IllegalArgumentException("Валюты не совпадают");
        return new Money(this.amount.add(other.amount), this.currency);
    }

    public Money subtract(Money other) {
        if (this.currency != other.currency)
            throw new IllegalArgumentException("Валюты не совпадают");
        return new Money(this.amount.subtract(other.amount), this.currency);
    }

    public boolean isLessThan(Money other) {
        return this.amount.compareTo(other.amount) < 0;
    }

    public boolean isZero() {
        return this.amount.compareTo(BigDecimal.ZERO) == 0;
    }

    public BigDecimal getAmount(){ return amount; }
    public Currency getCurrency(){ return currency; }

    @Override
    public String toString() { return amount + " " + currency; }
}