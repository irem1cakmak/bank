import java.util.Random;

public abstract class Account {
    private Customer owner;
    private String IBAN;


    Account(Customer owner){
        System.out.println("The Standart Account generated." );
        this.owner=owner;
        owner.getName();
        owner.getSurname();
        this.IBAN=generateIBAN();


    }
    private String generateIBAN(){
        String iban="TR45 0011 ";
        Random random=new Random();
        StringBuilder stringBuilder=new StringBuilder();
        for (int i = 0; i <16 ; i++) {
            stringBuilder.append(random.nextInt(10));

        }
        IBAN=iban+stringBuilder.toString();
        return  IBAN;
    }

    public String getIBAN() {
        return IBAN;
    }

    public Customer getOwner() {
        return owner;
    }
    public abstract double deposit(double amount);
    public abstract double withdraw(double amount);

    @Override
    public String toString(){
        return "Iban : " +  IBAN + " | Name " + owner.getName() + " | Surname  " + owner.getSurname();
    }
}
