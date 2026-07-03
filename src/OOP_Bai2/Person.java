package OOP_Bai2;

public class Person {
    public String name ;
    public String age ;
    public String gender ;
    protected String address ;
    protected String phone ;

    protected String getPhone() {
        return phone;
    }

    protected String getAddress() {
        return address;
    }

    public String getGender() {
        return gender;
    }

    public String getAge() {
        return age;
    }

    public String getName() {
        return name;

    }

    public Person(String phone, String address, String gender, String age, String name) {
        this.phone = phone;
        this.address = address;
        this.gender = gender;
        this.age = age;
        this.name = name;
    }
    public void thongtin(){
        System.out.println(phone);
        System.out.println(address);
        System.out.println(gender);
        System.out.println(name);
        System.out.println(age);
    }

}
