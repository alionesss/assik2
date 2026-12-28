import java.util.ArrayList;
import java.util.Collections;

public class Main {
    public static void main(String[] args) {
        ArrayList<Person> list = new ArrayList<>();

        list.add(new Employee("John", "Lennon", "Developer", 27045.78));
        list.add(new Employee("George", "Harrison", "Manager", 50000.00));
        list.add(new Student("Ringo", "Starr", 2.1));
        list.add(new Student("Paul", "McCartney", 3.5));

        Collections.sort(list);
        printData(list);
    }

    public static void printData(Iterable<Person> people) {
        for (Person p : people) {
            System.out.printf("%s earns %.2f tenge%n", p.toString(), p.getPaymentAmount());
        }
    }
}