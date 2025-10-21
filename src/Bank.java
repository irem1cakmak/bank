import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Bank {
    private final List<Customer> customerList=new ArrayList<>();
    private final List<Account> accountList=new ArrayList<>();




    public Customer addCustomer(Customer customer){
        for (Customer existing :customerList ) {
            if (existing.getRepublic_of_turkey().equals(customer.getRepublic_of_turkey())){
                System.out.println(" This customer already exists. " );
                return existing;
            }
        }
        customerList.add(customer);
        System.out.println(" Customer added ");

        return customer;
    }
    public void showAllCustomer(){
        if (customerList.isEmpty()) {
            System.out.println(" No Customer list found. ");
            return;
        }
        System.out.println("\n--- Customer List ---");
        for (Customer customer: customerList) {
            System.out.println("|Name "+ customer.getName() + " |Surname " + customer.getSurname()
                    + " |Customer number " + customer.getCustomer_number()+ " T.C " + customer.getRepublic_of_turkey());
        }

    }
    public Customer selectCustomer() {
        showAllCustomer();
        System.out.println("Girmek istediğiniz müşteri numarasını giriniz: ");
        Scanner scanner = new Scanner(System.in);
        String customer_number = scanner.nextLine();

        for (Customer customer : customerList) {
            if (customer.getCustomer_number().equals(customer_number)) {
                System.out.println("Müşteri bulundu: " + customer.getName() + " " + customer.getSurname());
                return customer;
            }
        }

        System.out.println("Bu numaraya ait bir müşteri bulunamadı!");
        return null;

    }

    public  Account  addAcoount(Account  account){
        accountList.add(account);
        System.out.println(" Account added for customer: ");
        return account;
    }

    public void showAllAccount() {
        if (accountList.isEmpty()) {
            System.out.println("No Account list found");
        }

        for (Account acc : accountList) {
            System.out.println(" |Customer number " + acc.getOwner().getCustomer_number() +" |Name "+acc.getOwner().getName()+
                    " |Surname " + acc.getOwner().getSurname() + " | " + acc.getIBAN() +
                    " | Type: " + acc.getClass().getSimpleName() );
        }

    }
    public Account selectAccount() {
        showAllAccount();
        System.out.println("Girmek istediğiniz müşteri numarasını giriniz: ");
        Scanner scanner = new Scanner(System.in);
        String customer_number = scanner.nextLine();

        for (Account account : accountList) {
            if (account.getOwner().getCustomer_number().equals(customer_number)) {
                System.out.println("Müşteri bulundu: " + account.getOwner().getName()+ " " + account.getOwner().getSurname());
                return account;
            }
        }

        System.out.println("Bu numaraya ait bir müşteri bulunamadı!");
        return null;

    }



    public List<Customer> getCustomerList() {
        return customerList;
    }

    public List<Account> getAccountList() {
        return accountList;
    }
}
