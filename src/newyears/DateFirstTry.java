package newyears;

public class DateFirstTry {
    public String month;
    public int day;
    public int year;

    public void writeOutput() {
        System.out.printf("%s %d, %d%n", month, day, year);
    }
    public void makeItNewYears() {
        if (!month.equals("January") || day != 1) {
            month = "January";
            day = 1;
        }
    }
    public void yellIfNewYears() {
        if (month.equals("January") && day == 1) {
            System.out.println("Hurrah!");
        }
    }
}
