import java.io.Serial;
import java.io.Serializable;

public class Student  implements Serializable {
    private final String name;
    private final int age;
    private final String email;

    @Serial
    private static final long serialVersionUID = 1L;

    Student(String name, int age, String email){
        this.name = name;
        this.age = age;
        this.email = email;
    }

    void display(){
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Email: " + email);
    }


}
