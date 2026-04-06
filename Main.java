import java.util.*;

class Trade {
    double entry, exit, qty, pl;

    Trade(double entry, double exit, double qty) {
        this.entry = entry;
        this.exit = exit;
        this.qty = qty;
        this.pl = (exit - entry) * qty;
    }
}

public class Main {

    static ArrayList<Trade> trades = new ArrayList<>();

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n--- Trading Analyzer ---");
            System.out.println("1. Add Trade");
            System.out.println("2. Show Report");
            System.out.println("3. Exit");

            System.out.print("Enter choice: ");
            int choice = sc.nextInt();

            if (choice == 1) {
                addTrade(sc);
            } else if (choice == 2) {
                showReport();
            } else if (choice == 3) {
                System.out.println("Exiting...");
                break;
            } else {
                System.out.println("Invalid choice");
            }
        }

        sc.close();
    }

    static void addTrade(Scanner sc) {
        System.out.print("Enter Entry Price: ");
        double entry = sc.nextDouble();

        System.out.print("Enter Exit Price: ");
        double exit = sc.nextDouble();

        System.out.print("Enter Quantity: ");
        double qty = sc.nextDouble();

        Trade t = new Trade(entry, exit, qty);
        trades.add(t);

        System.out.println("Trade added. P/L: " + t.pl);
    }

    static void showReport() {

        if (trades.size() == 0) {
            System.out.println("No trades available.");
            return;
        }

        double totalPL = 0;
        int win = 0;
        double best = Double.MIN_VALUE;
        double worst = Double.MAX_VALUE;

        for (Trade t : trades) {
            totalPL += t.pl;

            if (t.pl > 0) win++;

            if (t.pl > best) best = t.pl;
            if (t.pl < worst) worst = t.pl;
        }

        double winRate = (win * 100.0) / trades.size();

        System.out.println("\n--- Trading Report ---");
        System.out.println("Total Trades: " + trades.size());
        System.out.println("Winning Trades: " + win);
        System.out.println("Win Rate: " + winRate + "%");
        System.out.println("Total P/L: " + totalPL);
        System.out.println("Best Trade: " + best);
        System.out.println("Worst Trade: " + worst);
    }
}