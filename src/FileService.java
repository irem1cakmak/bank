import java.io.*;

public class FileService {
    public File file;

    public void filecreatedCustomer(){
        try {
            file = new File("Customer.txt");

            if (file.createNewFile()) {
                System.out.println(" Created customer file. " + file.getName());

            }else {
                System.out.println("File already exists. ");
            }

        } catch (IOException e) {
            System.out.println("Error");
            e.printStackTrace();

        }


    }
    public  void  fileWriteCustomer(Customer customer){

        try {
            BufferedWriter bufferedWriter= new BufferedWriter(new FileWriter("customer.txt",true));
            bufferedWriter.append(" Customer number : "+ customer.getCustomer_number() +
                    " Name "+ customer.getName() + "  Surname: " + customer.getSurname() +
                    " T.C " + customer.getRepublic_of_turkey() );
            bufferedWriter.newLine();
            bufferedWriter.flush();
            bufferedWriter.close();
            BufferedReader bufferedReader = new BufferedReader(new FileReader("customer.txt"));
            String line;
            while ((line=bufferedReader.readLine())!= null){
                System.out.println(line);
            }
            bufferedReader.close();

        } catch (IOException e) {
            System.out.println("Error");
            e.printStackTrace();
        }
    }
    public  void  fileReadCustomer(){

        try {

            BufferedReader bufferedReader = new BufferedReader(new FileReader("customer.txt"));
            String line;
            while ((line=bufferedReader.readLine())!= null){
                System.out.println(line);
            }
            bufferedReader.close();

        } catch (IOException e) {
            System.out.println("Error");
            e.printStackTrace();
        }
    }
    public void fileCreatedAccount(){
        try {
            file=new File("Account.txt");
            if (file.createNewFile()) {
                System.out.println("Created new account file. " +file.getName());
            }else {
                System.out.println("file already exists.");
            }
        }catch (IOException e){
            System.out.println("Error");
            e.printStackTrace();
        }

    }
    public void fileWriteAccount(Account account){
        try {
            BufferedWriter bufferedWriter=new BufferedWriter(new FileWriter("Account.txt"));
            bufferedWriter.append("Customer Number: "+account.getOwner().getCustomer_number()+
                    "Name: "+account.getOwner().getName()+" Surname: " + account.getOwner().getSurname()+
                    " IBAN " + account.getIBAN()+ " Type :"+ account.getClass().getSimpleName());
            bufferedWriter.newLine();
            bufferedWriter.flush();
            bufferedWriter.close();

        } catch (Exception e) {
            System.out.println("Error");
            e.printStackTrace();

        }

    }
    public void fileReadAccount(){
        try {

            BufferedReader bufferedReader = new BufferedReader(new FileReader("Account.txt"));
            String line;
            while ((line=bufferedReader.readLine())!= null){
                System.out.println(line);
            }
            bufferedReader.close();

        } catch (IOException e) {
            System.out.println("Error");
            e.printStackTrace();
        }

    }
    public void fileCreatedTransaction(){
        try{
            file =new File("Transaction{iban}.txt");
            if (file.createNewFile()) {
                System.out.println("Created file transaction." + file.getName());
            }else{
                System.out.println("File already exists.");
            }
        } catch (IOException e) {
            System.out.println("Error");
            e.printStackTrace();
        }
    }
    public void fileWriteTransaction(Account standartAccount,Transaction transaction){
        try {
            BufferedWriter bufferedWriter=new BufferedWriter(new FileWriter("Transaction{iban}.txt"));
            switch (transaction.getType()){
                case DEPOSIT ->
                        bufferedWriter.append("Yeni Bakiye: " +((StandartAccount) standartAccount).getBalance() + "Yatırılan Miktar:  "+transaction.getAmount()+
                                "Açıklama"+ transaction.getDescription()+"İsim" +transaction.getFromAccount().getOwner().getName()+"Soyad:"+
                                transaction.getFromAccount().getOwner().getSurname()+transaction.getFromAccount().getIBAN()+
                                " Zaman:" + transaction.getFormatof_DateTime());

                case WITHDRAW ->
                        bufferedWriter.append("Yeni Bakiye: " +((StandartAccount) standartAccount).getBalance() + "Çekilen Miktar:  "+transaction.getAmount()+
                                "Açıklama"+ transaction.getDescription()+"İsim" +transaction.getFromAccount().getOwner().getName()+"Soyad:"+
                                transaction.getFromAccount().getOwner().getSurname()+transaction.getFromAccount().getIBAN()+
                                " Zaman:" + transaction.getFormatof_DateTime());



            }
            bufferedWriter.newLine();
            bufferedWriter.flush();
            bufferedWriter.close();

        } catch (Exception e) {
            System.out.println("Error");
            e.printStackTrace();

        }

    }
    public void fileWriteTransactiontwo(Transaction transaction){
        try {
            BufferedWriter bufferedWriter=new BufferedWriter(new FileWriter("Transaction{iban}.txt"));
            switch (transaction.getType()){

                case TRANSFER ->
                        bufferedWriter.append( "Gönderilen Miktar:  "+transaction.getAmount()+
                                " Açıklama "+ transaction.getDescription()+" Gönderen :" +transaction.getFromAccount().getOwner().getName()+" "+
                                transaction.getFromAccount().getOwner().getSurname()+" Gönderen Iban :"+transaction.getFromAccount().getIBAN()+
                                " Alıcı: " +transaction.getToAccount().getOwner().getName() +" "+ transaction.getToAccount().getOwner().getSurname()+
                                "Alıcının ibanı:" + transaction.getToAccount().getIBAN()+" Zaman:" + transaction.getFormatof_DateTime());



            }
            bufferedWriter.newLine();
            bufferedWriter.flush();
            bufferedWriter.close();

        } catch (Exception e) {
            System.out.println("Error");
            e.printStackTrace();

        }

    }
    public void fileReadTransaction(){
        try {

            BufferedReader bufferedReader = new BufferedReader(new FileReader("Transaction{iban}.txt"));
            String line;
            while ((line=bufferedReader.readLine())!= null){
                System.out.println(line);
            }
            bufferedReader.close();

        } catch (IOException e) {
            System.out.println("Error");
            e.printStackTrace();
        }

    }
    public void deleteFile() {
        File Obj1 = new File("Customer.txt");
        File Obj2 = new File("Account.txt");
        File Obj3 = new File("Transaction{iban}.txt");
        if (Obj1.delete() & Obj2.delete() & Obj3.delete()) {
            System.out.println("The deleted file is : " + Obj1.getName() + " " + Obj2.getName() + " " + Obj3.getName());
        } else {
            System.out.println(
                    "Failed in deleting the file.");


        }


    }
}
