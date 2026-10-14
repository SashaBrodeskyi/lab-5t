package ua.opnu;

public class Main {
    public static void main(String[] args) {
        Person person1 = new Person("Smith", "Tom", 18);
        Person student1 = new Student("Brodetskyi", "Oleksandr", 18, "UP-25", "123456");
        Person lecturer1 = new Lecturer("Kolonko", "Vlad", 45, "Informational Systems", 40000);

        Person[] array = new Person[3];
        array[0] = person1;
        array[1] = student1;
        array[2] = lecturer1;

        for  (Person person: array) {
            System.out.println(person.toString());
        }
    }
}
