import java.math.BigDecimal;

public class Main {
    public static void main(String[] args) {

        BankAccount account = new BankAccount("John Doe", BigDecimal.TEN, true);

        System.out.println(account.withdraw(new BigDecimal("9.0")));
        System.out.println(account.getBalance());
        System.out.println();
        System.out.println(account.withdraw(new BigDecimal("1.0")));
        System.out.println(account.getBalance());
        System.out.println();
        System.out.println(account.withdraw(new BigDecimal("100.0")));
        System.out.println(account.getBalance());
//     Direct access
        //account.balance = new BigDecimal("10000.0");
        String str = "str";
        System.out.println(str);
    }
}