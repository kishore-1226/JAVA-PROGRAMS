import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

class Main {
    public static void main(String[] args) {

        LocalTime time = LocalTime.now();

        DateTimeFormatter format =
            DateTimeFormatter.ofPattern("HH:mm:ss");

        System.out.println(time.format(format));
    }
}