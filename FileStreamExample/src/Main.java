import java.io.*;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
            String fileName = "notes.txt";

            try(BufferedWriter writer = new BufferedWriter(new FileWriter(fileName))) {
                    writer.write("Hello World");
                    writer.newLine();
                    writer.write("This is a test");
            } catch (IOException e) {
                System.out.println("Error writing to file" + e.getMessage());
            }

        // ২. Character Stream read line by line
        try(BufferedReader reader = new BufferedReader(new FileReader(fileName))) {
            String line;
            while((line = reader.readLine()) != null){
                System.out.println(line);
            }
        } catch (IOException e) {
            System.out.println("Error writing to file" + e.getMessage());
        }
    }
}