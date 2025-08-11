import java.time.*;
import java.time.format.*;
public class DateTimeExample {
    public static void main(String[] args){
        LocalDate d = LocalDate.now();
        System.out.println(d.format(DateTimeFormatter.ofPattern("dd-MMM-yyyy")));
    }
}
