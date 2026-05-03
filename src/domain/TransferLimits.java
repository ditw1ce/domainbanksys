package domain;
import java.math.BigDecimal;
import java.util.UUID;
import domain.enums.LimitType;
import java.time.LocalDateTime;

public class TransferLimits {
    private UUID id;
    private UUID clientId;
    private LimitType limitType;
    private Money limitAmount;
    private Money usedToday;
    private LocalDateTime lastResetDate;

    public TransferLimits(UUID clientId, LimitType limitType, Money limitAmount) {
        this.id = UUID.randomUUID();
        this.clientId = clientId;
        this.limitType = limitType;
        this.limitAmount = limitAmount;
        this.usedToday = new Money(BigDecimal.ZERO, limitAmount.getCurrency());
        this.lastResetDate = LocalDateTime.now();
    }
    public void resetIfNewDay(){
        if(!LocalDateTime.now().equals(lastResetDate)){
            usedToday = new Money(BigDecimal.ZERO, limitAmount.getCurrency());
            lastResetDate = LocalDateTime.now();
        }
    }
    public void consume(Money amount) {
        resetIfNewDay();
        Money newUsed = usedToday.add(amount);
        if (newUsed.isLessThan(limitAmount) || newUsed.equals(limitAmount))
            throw new IllegalStateException("Превышен дневной лимит");
        usedToday = newUsed;
    }

    public UUID getId() {return id;}

    public UUID getClientId() {return clientId;}

    public LimitType getLimitType() {return limitType;}

    public Money getLimitAmount() {return limitAmount;}

    public Money getUsedToday() {return usedToday;}

    public LocalDateTime getLastResetDate() {return lastResetDate;}
}

