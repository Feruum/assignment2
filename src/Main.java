import java.util.*;

public class Main {
    public static void main(String[] args) {
        List<Person> people = new ArrayList<>();
        Employee John = new Employee("John", "Lennon", "Manager", 27045.78);
        people.add(John);
        Employee Barsik = new Employee("Barsik", "Harrison", "Developer", 50000.00);
        people.add(Barsik);
        Student Beka = new Student("Beka", "Starr", 2.0);
        people.add(Beka); // no
        Student Petya = new Student("Petya", "Karl", 2.8);
        people.add(Petya); // yes

        Collections.sort(people);

        printData(people);
    }

    public static void printData(Iterable<Person> persons) {
        for (Person p : persons) {
            System.out.printf("%s earns %.2f tenge%n", p.toString(), p.getPaymentAmount());
        }
    }
}