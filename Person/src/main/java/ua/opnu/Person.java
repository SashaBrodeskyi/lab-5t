package ua.opnu;

public class Person {
    private String surname, name;
    private int age;

    Person(String surname, String name, int age) {
        this.surname = surname;
        this.name = name;
        this.age = age;
    }

    public String getSurname() {
        return surname;
    }
    public String getName() {
        return name;
    }
    public int getAge () {
        return age;
    }

    public void setSurname(String surname) {
        if (surname == null) {
            return;
        }
        this.surname = surname;
    }

    public void setName(String name) {
        if (name == null) {
            return;
        }
        this.name = name;
    }

    public void setAge(int age) {
        if (age < 0) {
            return;
        }
        this.age = age;
    }

    @Override
    public String toString() {
        return "Людина " + surname + " " + name + ", вік: " + age;
    }
}

class Student extends Person {
    private String group, studentTicket;

    Student(String surname, String name, int age, String group, String studentTicket) {
        super(surname, name, age);
        this.group = group;
        this.studentTicket = studentTicket;
    }
    @Override
    public String toString() {
        return "Студент групи " + group + ", " + this.getSurname() + " " + this.getName() + ", вік: " + this.getAge() + ". Номер студентського квитка: " + studentTicket;
    }

    public String getGroup() {
        return group;
    }
    public String getStudentTicket() {
        return studentTicket;
    }

    public void setGroup(String group) {
        this.group = group;
    }
    public void setStudentTicket(String studentTicket) {
        this.studentTicket = studentTicket;
    }
}

class Lecturer extends Person {
    private String kathedra;
    private int payment;

    Lecturer(String surname, String name, int age, String kathedra, int payment) {
        super(surname, name, age);
        this.kathedra = kathedra;
        this.payment = payment;
    }

    public String getKathedra() {
        return kathedra;
    }
    public int getPayment() {
        return payment;
    }

    public void setKathedra(String kathedra){
        this.kathedra = kathedra;
    }
    public void setPayment(int payment) {
        this.payment = payment;
    }

    @Override
    public String toString() {
        return "Викладач кафедри " + kathedra + ", " + this.getSurname() + " " + this.getName() + ", вік: " + this.getAge() + ". Зарплата: " + payment;
    }
}
