

public class Customer {
    private String name;
    private String surname;
    private String republic_of_turkey;
    private final  String customer_number;
    static int counter=10000000;



    public Customer(String name, String surname,String republic_of_turkey){
        System.out.println(" Yeni müşteri eklendi! ");
        this.name=name;
        this.surname=surname;
        this.republic_of_turkey= republic_of_turkey;
        this.customer_number = String.format("%08d", counter++);
    }




    @Override
    public String toString(){
        return " Name : " + name + " Surname : " +  surname +" Republic of Turkey : " + republic_of_turkey +
                " Customer Number: " + customer_number ;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getSurname() {
        return surname;
    }

    public void setSurname(String surname) {
        this.surname = surname;
    }

    public String getRepublic_of_turkey() {
        return republic_of_turkey;
    }

    public void setRepublic_of_turkey(String republic_of_turkey) {
        this.republic_of_turkey = republic_of_turkey;
    }

    public String getCustomer_number() {
        return customer_number;
    }
}
