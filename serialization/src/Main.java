import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;

public class Main {
    public static void main(String[] args) {
        Student student = new Student("Hasan", 45, "dr.has82@gmail.com");
        String filePath = "student.ser";

        try (FileOutputStream file = new FileOutputStream(filePath);
             ObjectOutputStream out = new ObjectOutputStream(file)) {
            out.writeObject(student);
            System.out.println("Student data has been written to: " + filePath);
            System.out.println("Student serialization done!");
        } catch (IOException e) {
            System.err.println("Failed to serialize student to " + filePath + ": " + e.getMessage());
        }
    }
}