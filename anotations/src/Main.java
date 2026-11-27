import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.METHOD)
@interface MyInfo{
    String author();
    int version();
}

public class Main {
    @MyInfo(author="Hasan", version=1)
    public static void show() {
        System.out.println("Hello World");
    }

    public static void main(String[] args) {
        show();
    }
}