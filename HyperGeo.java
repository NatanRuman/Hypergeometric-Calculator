import java.util.Scanner;

class HyperGeo {

    public static final String RESET = "\u001B[0m";
    public static final String RED = "\u001B[31m";
    public static final String GREEN = "\u001B[32m";
    public static final String BLUE = "\u001B[34m";
    public static final String YELLOW = "\u001B[33m";
    public static final String PURPLE = "\u001B[35m";
    public static final String CYAN = "\u001B[36m";

    /*
     * Gets user input, then uses hypergeometric formula to calculate probability
     */
    public static void main(String[] args) {

        System.out.print('\u000C');

        Scanner scan = new Scanner(System.in);

        // Population size - N
        System.out.print(BLUE + "How many cards are in your library?: " + RESET);
        int N = scan.nextInt();
        System.out.println("\n");

        // Sample size - n
        System.out.print(BLUE + "How many cards are you drawing?: " + RESET);
        int n = scan.nextInt();
        System.out.println("\n");

        // Success in deck - S
        System.out.print(BLUE + "How many of the wanted card are in your deck?: " + RESET);
        int S = scan.nextInt();
        System.out.println("\n");

        // Success in sample - s
        System.out.print(BLUE + "How many of these cards do you want to draw?: " + RESET);
        int s = scan.nextInt();
        System.out.println("\n");

        // New formula
        double result = choose(S, s) * choose((N - S), (n - s)) / choose(N, n);
        result *= 100;

        System.out.printf("%sYou have a %.1f%% chance to draw the card.%s\n", GREEN, result, RESET);

    }

    // Does n choose k and returns a value
    public static double choose(double n, double k) {

        double chosen;

        chosen = (double) (factorial(n)) / (factorial(k) * (factorial(n - k)));2

        return chosen;
    }

    // finds the factorial of a number passed to it and returns a double
    public static double factorial(double num) {

        double numFact = 1;

        for (double i = num; i > 0; i--) {

            numFact *= i;
        }

        return numFact;

        scan.close();
    }

}