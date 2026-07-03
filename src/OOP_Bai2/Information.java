package OOP_Bai2;

public class Information {
    public static void main(String[] args) {


    Person person = new Person("15484555", "hanoi", "nu", "29", "hoai");
//    person.thongtin();
    person.getAddress();
    person.getAge();
    person.getGender();
    person.getName();
    person.getPhone();
        System.out.println(person.getAddress());
        System.out.println(person.getAge());
        System.out.println(person.getGender());
        System.out.println(person.getName());
        System.out.println(person.getPhone());


    }
}