import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Transaction {
    private LocalDateTime current ;
    private String formatof_DateTime;
    private TransactionType type;//göndören
    private Account fromAccount;
    private Account toAccount;
    private  double amount;
    private String description;

    public Transaction(
            TransactionType type, Account fromAccount,  double amount, String description) {

        this.type = type;
        this.amount = amount;
        this.fromAccount = fromAccount;
        this.description = description;
        this.type();
        this.localDateTimeApi_two();


    }
    public Transaction(TransactionType type, double amount, Account fromAccount, Account toAccount, String description) {
        this.type = type;
        this.amount = amount;
        this.fromAccount = fromAccount;
        this.toAccount = toAccount;
        this.description = description;
        this.type3();

    }


    public void type(){
        if (type.equals(TransactionType.DEPOSIT)) {
          fromAccount.deposit(amount);
            System.out.println(" Deposit money. " );
            localDateTimeApi();

        } else if (type.equals(TransactionType.WITHDRAW)) {
            fromAccount.withdraw(amount);
            System.out.println(" withdraw money. ");
            localDateTimeApi();
        }

    }

    public void type3(){
        if (type.equals(TransactionType.TRANSFER)) {
            if (fromAccount == null || toAccount == null) {
                System.out.println("Transfer requires both source and target accounts.");
                return;
            }
            if (((StandartAccount) fromAccount).getBalance()<amount) {
                System.out.println("Insufficient funds for transfer.");
                return;
            }
            fromAccount.withdraw(amount);
            localDateTimeApi();
            toAccount.deposit(amount);
            localDateTimeApi_two();
            System.out.println(amount +" TL transferred from " + fromAccount.getIBAN() +" to " + toAccount.getIBAN());


        }
    }
    public  void localDateTimeApi() {
        DateTimeFormatter formatter_time = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");
        current = LocalDateTime.now();
        formatof_DateTime = current.format(formatter_time);
        System.out.println("Alıcı: [" + formatof_DateTime + "] " + type + " | Amount: " + amount + " | Description: " + description);
    }
    public  void localDateTimeApi_two(){
        DateTimeFormatter formatter_time=DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");
        current=LocalDateTime.now();
        formatof_DateTime= current.format(formatter_time);
        System.out.println("Verici: [" + formatof_DateTime + "] " + type + " | Amount: " + amount + " | Description: " + description);


    }
    @Override
    public String toString() {
        return   type + " " + amount + " | " + description;
    }


    public String getDescription() {
        return description;
    }

    public double getAmount() {
        return amount;
    }

    public TransactionType getType() {
        return type;
    }

    public Account getFromAccount() {
        return fromAccount;
    }

    public Account getToAccount() {
        return toAccount;
    }

    public String getFormatof_DateTime() {
        return formatof_DateTime;
    }
}
