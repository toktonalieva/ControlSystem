public class User extends Person implements Printable{
    private  String email;
    private int age;

    public User(long id, String fullName, int age, String email) {
        super(id, fullName);
        this.age = age;
        this.email = email;
    }

    public User(long id, String fullName) {
        super(id, fullName);
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    @Override
    public void showInfo() {
        System.out.println("ID: " + getId());
        System.out.println("ФИО: " + getFullName());
        System.out.println("Email: " + email);
        System.out.println("Возраст: " + age);

    }

    @Override
    public void printInfo() {

    }
}
