public class Main {
    public static void main() {

        Person person1 = new Person ("bob", "bobbybillbton@gmail.com");
        BusinessPerson busyb = new BusinessPerson("Jieedon", "Json0nblackfireday@gmail.com", 1011234567);


        person1.display();
        busyb.display();

    }
}


class Person {
    private String name;
    private String email;

    public Person(String name, String email) {
        this.name = name;
        this.email = email;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
    public void display() {
        System.out.println("This guy's name is " +
                  name + '\'' +
                " And their email='" + email
        );

    }

}





class BusinessPerson extends Person{
    private int phoneNum;

    public BusinessPerson(String name, String email, int phoneNum) {
        super(name, email);
        this.phoneNum = phoneNum;
    }

    public int getPhoneNum() {
        return phoneNum;
    }

    public void setPhoneNum(int phoneNum) {
        this.phoneNum = phoneNum;
    }


    @Override
    public void display() {
        super.display();
        System.out.println(phoneNum);
    }
}
