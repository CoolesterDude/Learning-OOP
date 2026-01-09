package newyears;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        DateFirstTry date = new DateFirstTry();

        date.month = "July";
        date.day = 4;
        date.year = 2025;

        date.makeItNewYears();
        date.writeOutput();
        date.yellIfNewYears();

    }
}

