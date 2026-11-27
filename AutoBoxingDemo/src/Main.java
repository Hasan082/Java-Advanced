import java.util.ArrayList;
import java.util.List;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        List<Integer> marks = new ArrayList<>();
        marks.add(127);
        marks.add(955555550);
        marks.add(127);
        System.out.println(marks);


        // Unboxing
        int first = marks.get(0);
        int second = marks.get(1);
        int total = marks.get(0) + marks.get(1);

        System.out.println("first = " + first + ", second = " + second + ", total = " + total);

        System.out.println(marks.get(0).equals(marks.get(1)));
        System.out.println(marks.get(0) == marks.get(2)); // Should not do, it will mislead if more than 127

    }
}