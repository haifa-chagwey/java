import java.math.BigDecimal;
import java.util.Objects;

import static java.math.BigDecimal.ZERO;


/* Encapsulation benefits */
// The way how we withdraw money can change
// The way to set balance can change
// We can change them without the client notice the behaviour

// Perform some computation on the attributhe before exposing it the client
public class BankAccount {
    private String name;
    private BigDecimal balance;
    private boolean hasOverDraft;

    public BankAccount() {
    }

    public BankAccount(String name, BigDecimal balance, boolean hasOverDraft) {
        this.name = name;
        this.balance = balance;
        this.hasOverDraft = hasOverDraft;
    }


    public BigDecimal withdraw(BigDecimal amount) {
        if (balance.subtract(amount).compareTo(ZERO) >= 0) {
            this.balance = this.balance.subtract(amount);
            return amount;
        }
        return ZERO;
    }

    public BigDecimal getBalance () {
        return balance;
    }
    public void setBalance (BigDecimal balance) {
        this.balance = balance;
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public boolean isHasOverDraft() {
        return hasOverDraft;
    }
    public void setHasOverDraft(boolean hasOverDraft) {
        this.hasOverDraft = hasOverDraft;
    }

    @Override
    public String toString() {
        return "BankAccount{" +
                "name='" + name + '\'' +
                ", balance=" + balance +
                ", hasOverDraft=" + hasOverDraft +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        BankAccount that = (BankAccount) o;
        return hasOverDraft == that.hasOverDraft && Objects.equals(name, that.name) && Objects.equals(balance, that.balance);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, balance, hasOverDraft);
    }
}
