import java.util.ArrayList;
import java.util.List;

public class StandartAccount extends Account {
    private double balance;
    private List<String> transaction_history =new ArrayList<>();


    public StandartAccount(Customer owner, double balance) {
        super(owner);
        System.out.println("The Standart Account generated."+owner.getName() );
        this.balance = balance;
        this.showHistory();



    }

    @Override
    public double deposit(double amount){
        balance+=amount;
        transaction_history.add(String.format("Deposited: +%.2f | New Balance: %.2f", amount, balance));
        System.out.println("Deposited : " + amount + " New Balance : +"+ balance );
        return balance;

    }


    @Override
    public double  withdraw(double amount){
        balance-=amount;
        transaction_history.add(String.format("Deposited: -%.2f | New Balance: %.2f", amount, balance));
        System.out.println("  Withdrawn: -" + amount + " New Balance : " + balance );
        return balance;

    }

    public void showHistory(){
        System.out.println(" This is Transaction History : ");
        for (String i : transaction_history) {
            System.out.println(" - "+ i);


        }
    }

    @Override
    public String toString(){
        return super.toString() + " Transaction history " + transaction_history + " Balance " + balance;
    }

    public double getBalance() {
        return balance;
    }
}
