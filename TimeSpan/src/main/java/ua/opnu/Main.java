package ua.opnu;

public class Main {
    public static void main(String[] args) {
        TimeSpan first = new TimeSpan();
        TimeSpan second = new TimeSpan(150);
        TimeSpan third = new TimeSpan(2, 30);
        TimeSpan copy = new TimeSpan(third);

        System.out.println("Empty: " + first.getHours() + " h " + first.getMinutes() + " min");
        System.out.println("150 minutes: " + second.getHours() + " h " + second.getMinutes() + " min");
        System.out.println("Start: " + third.getHours() + " h " + third.getMinutes() + " min");
        System.out.println("Copy: " + copy.getHours() + " h " + copy.getMinutes() + " min");

        third.add(1, 45);
        System.out.println("Add 1 h 45 min: " + third.getHours() + " h " + third.getMinutes() + " min");

        third.add(30);
        System.out.println("Add 30 min: " + third.getHours() + " h " + third.getMinutes() + " min");

        third.add(second);
        System.out.println("Add second: " + third.getHours() + " h " + third.getMinutes() + " min");

        third.subtract(1, 15);
        System.out.println("Subtract 1 h 15 min: " + third.getHours() + " h " + third.getMinutes() + " min");

        third.subtract(30);
        System.out.println("Subtract 30 min: " + third.getHours() + " h " + third.getMinutes() + " min");

        third.subtract(second);
        System.out.println("Subtract second: " + third.getHours() + " h " + third.getMinutes() + " min");

        System.out.println("Total hours: " + third.getTotalHours());
        System.out.println("Total minutes: " + third.getTotalMinutes());

        third.scale(2);
        System.out.println("Multiply by 2: " + third.getHours() + " h " + third.getMinutes() + " min");
        System.out.println("Copy is unchanged: " + copy.getHours() + " h " + copy.getMinutes() + " min");
    }
}
