package ua.opnu;

public class TimeSpan{
    private int hours;
    private int minutes;

    public TimeSpan() {
        this.hours = 0;
        this.minutes = 0;
    }

    public TimeSpan(int minutes) {
        if (minutes < 0) {
            System.out.println("Minutes can't be negative");
            return;
        }
        this.hours = minutes / 60;
        this.minutes = minutes % 60;
    }

    public TimeSpan(int hours, int minutes) {
        if (hours < 0) {
            System.out.println("Hours should be more than 0");
            return;
        }
        if (minutes > 59 || minutes < 0) {
            System.out.println("Minutes can't be more than 59 or negative");
            return;
        }
        this.hours = hours;
        this.minutes = minutes;
    }

    public TimeSpan(TimeSpan timeSpan){
        this.hours = timeSpan.getHours();
        this.minutes = timeSpan.getMinutes();
    }

    public int getHours () {
        return hours;
    }
    public int getMinutes (){
        return minutes;
    }

    public void add(int hours, int minutes) {
        if (hours < 0) {
            System.out.println("Hours can't be less than 0 or equal it");
            return;
        }
        if (minutes < 0 || minutes > 59) {
            System.out.println("Minutes should be between 0 and 59");
            return;
        }

        this.hours = this.hours + hours + ((this.minutes + minutes) / 60);
        this.minutes = (this.minutes + minutes) % 60;
    }

    public void add(int minutes) {
        if (minutes < 0 ) {
            System.out.println("Minutes should be more than 0");
            return;
        }

        this.hours = this.hours + ((this.minutes + minutes) / 60);
        this.minutes = (this.minutes + minutes) % 60;
    }

    public void add(TimeSpan timeSpan) {
        int addedHours = timeSpan.getHours();
        int totalMinutes = this.minutes + timeSpan.getMinutes();
        this.hours = this.hours + addedHours + totalMinutes / 60;
        this.minutes = totalMinutes % 60;

    }

    public void subtract(int hours, int minutes) {
        if (hours < 0) {
            System.out.println("Hours can't be less than 0 or equal it");
            return;
        }
        if (minutes < 0 || minutes > 59) {
            System.out.println("Minutes should be between 0 and 59");
            return;
        }
        int leftMinutes = (this.hours * 60 + this.minutes) - (hours * 60 + minutes);
        if (leftMinutes < 0) {
            System.out.println("Can't process. Substraction cant be more than the first value");
            return;
        }
        this.hours = leftMinutes / 60;
        this.minutes = leftMinutes % 60;
    }

    public void subtract(int minutes) {
        if (minutes < 0) {
            System.out.println("Minutes should be more than 0");
            return;
        }
        int leftMinutes = (this.hours * 60 + this.minutes) - minutes;
        if (leftMinutes < 0) {
            System.out.println("Can't process. Substraction cant be more");
            return;
        }
        this.hours = leftMinutes / 60;
        this.minutes = leftMinutes % 60;
    }

    public void subtract(TimeSpan timeSpan) {
        int leftMinutes = (this.hours * 60 + this.minutes) - (timeSpan.getHours() * 60 + timeSpan.getMinutes());
        if (leftMinutes < 0) {
            System.out.println("Can't process. Substraction cant be more");
            return;
        }
        this.hours = leftMinutes / 60;
        this.minutes = leftMinutes % 60;
    }

    public double getTotalHours() {
        return this.hours + ((double)this.minutes / 60);
    }
    public int getTotalMinutes() {
        return this.hours * 60 + this.minutes;
    }

    public void scale(int factor) {
        if (factor <= 0) {
            System.out.println("Factor must be greater than 0");
            return;
        }
        int totalMinutes = (this.hours * 60 + this.minutes) * factor;
        this.hours = totalMinutes / 60;
        this.minutes = totalMinutes % 60;
    }
}
