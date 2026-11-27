//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    enum  Day {
        SATURDAY, SUNDAY, MONDAY, TUESDAY, WEDNESDAY, THURSDAY, FRIDAY
    }
    enum Color {
        RED("red"),
        BLUE("blue"),
        YELLOW("yellow");
        private final String  value;
        Color(String value) {
            this.value = value;
        }
        public  String getValue() {
            return value;
        }
    }
    public static void main(String[] args) {
        System.out.println("Hello World!");
        Day today = Day.SATURDAY;
        System.out.println("Today is " + today);

        Color color = Color.YELLOW;
        System.out.println("Your color is " + color);

        for (Day day : Day.values()) {
            System.out.println(day);
        }

        for (Color c : Color.values()) {
            System.out.println(c);
            System.out.println(c.getValue());
        }

    }
}