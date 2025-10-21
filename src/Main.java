import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Scanner input=new Scanner(System.in);
        Bank bank=new Bank();
        FileService fileService=new FileService();

        int choice ;
      do {
            System.out.println("\\n=== MENÜ ===");
            System.out.println(" 1. Yeni Müşteri Ekle ");
            System.out.println(" 2. Mevcut müşteriye Hesap Aç ");
            System.out.println(" 3. Çıkış ");
            System.out.println(" 4. Para Yatır");
            System.out.println(" 5. Para Çek ");
            System.out.println(" 6. Havale Yap ");
            System.out.println(" 7. Hesap Hareketlerini Görüntüle ");
            System.out.print(" Şeçiminizi giriniz: ");
            choice=input.nextInt();
            input.nextLine();
            switch (choice){
                case 1:
                    System.out.println(" 1. Yeni Müşteri Ekle ");
                    System.out.println("İsim giriniz: ");
                    String name=input.nextLine();
                    System.out.println("Soyadınızı giriniz: ");
                    String surname=input.nextLine();
                    System.out.println("T.C 'nizi giriniz : ");
                    String tc=input.nextLine();
                    Customer customer=new Customer(name,surname,tc);
                    System.out.println(customer);
                    bank.addCustomer(customer);
                    bank.showAllCustomer();
                    fileService.filecreatedCustomer();
                    fileService.fileWriteCustomer( bank.addCustomer(customer));
                    fileService.fileReadCustomer();
                    break;
                case 2:
                    System.out.println("2. Mevcut müşteriye Hesap Aç");
                    Customer selectedCustomer = bank.selectCustomer();
                    if (selectedCustomer != null) {
                        System.out.print("Bakiye giriniz: ");
                        double balance = input.nextDouble();
                        Account newAccount = new StandartAccount(selectedCustomer, balance);
                        System.out.println(newAccount);
                        bank.showAllAccount();
                        bank.addAcoount(newAccount);
                        fileService.fileCreatedAccount();
                        fileService.fileWriteAccount(bank.addAcoount(newAccount));
                        fileService.fileReadAccount();
                    } else {
                        System.out.println("Hesap açma işlemi iptal edildi.");}
                    break;
                case 3:
                    System.out.println("Programdan çıkılıyor...");
                    fileService.deleteFile();
                    break;
                case 4:
                    System.out.println(" 4. Para Yatır ");
                    Account selectedAccount = bank.selectAccount();

                    if (selectedAccount != null) {
                        System.out.println("Para yatıracağınız tutarı giriniz :");
                        double amount= input.nextDouble();
                        Transaction transaction=new Transaction(TransactionType.DEPOSIT,
                                selectedAccount,amount,"Para yatırma işlemini gerçekleşmiştir.");
                        System.out.println(transaction);

                        fileService.fileCreatedTransaction();
                        fileService.fileWriteTransaction(selectedAccount,transaction);
                        fileService.fileReadTransaction();
                    } else {
                        System.out.println("Para Yatırma işlemi iptal edildi.");}
                    break;
                case 5:
                    System.out.println(" 5. Para Çek ");
                    Account selectedAccountTwo= bank.selectAccount();
                    if (selectedAccountTwo != null) {
                        System.out.println("Para çekeceğiniz tutarı giriniz :");
                        double amount= input.nextDouble();
                        Transaction transaction=new Transaction(TransactionType.WITHDRAW,
                                selectedAccountTwo,amount,"Para çekme işlemi gerçekleşmiştir.");
                        System.out.println(transaction);
                        fileService.fileCreatedTransaction();;
                        fileService.fileWriteTransaction(selectedAccountTwo,transaction);
                        fileService.fileReadTransaction();
                    } else {
                        System.out.println("Para Çekme işlemi iptal edildi.");}
                    break;
                case 6:
                    System.out.println(" 6. Havale Yap ");
                    Account selectedFromAccount= bank.selectAccount();
                    Account  selectedToAccount= bank.selectAccount();
                    if (selectedFromAccount!= null &  selectedToAccount!= null) {
                        System.out.println("Para çekeceğiniz tutarı giriniz :");
                        double amount= input.nextDouble();
                        Transaction transaction=new Transaction(TransactionType.TRANSFER,amount,selectedFromAccount,
                               selectedToAccount,"Havale  işlemi gerçekleşmiştir.");
                        System.out.println(transaction);
                        fileService.fileCreatedTransaction();;
                        fileService.fileWriteTransactiontwo(transaction);
                        fileService.fileReadTransaction();
                    } else {
                        System.out.println("Havale işlemi iptal edildi.");}
                    break;
                case 7:
                    System.out.println(" 7. Hesap Hareketlerini Görüntüle ");
                    fileService.fileReadTransaction();
                    break;
                default:
                    System.out.println("Geçersiz seçim!");
            }

        } while (choice != 3);
       input.close();


    }
}