import java.util.Scanner;

class Runner extends Thread {
    String name;
    int delay;
    static String winner = null;

    Runner(String name, int delay) {
        this.name = name;
        this.delay = delay;
    }

    public void run() {
        for (int i = 1; i <= 10; i++) {
            System.out.println(name + " count: " + i);
            try {
                Thread.sleep(delay);
            } catch (InterruptedException e) {
            }
        }
        declareWinner(name);
        System.out.println(name + " Finished!");
    }

    static synchronized void declareWinner(String name) {
        if (winner == null) {
            winner = name;
            System.out.println(name + " Wins the Race!");
        }
    }
}

public class RaceSimulation {
    public static void main(String[] args) throws InterruptedException {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter delay for Runner A, delay for Runner B (ms) and who starts first (A/B): ");
        int delayA = sc.nextInt();
        int delayB = sc.nextInt();
        String first = sc.next();

        Runner runnerA = new Runner("Runner A", delayA);
        Runner runnerB = new Runner("Runner B", delayB);

        if (first.equalsIgnoreCase("B")) {
            runnerB.start();
            runnerA.start();
        } else {
            runnerA.start();
            runnerB.start();
        }

        runnerA.join();
        runnerB.join();
        System.out.println("Winner: " + Runner.winner);

        sc.close();

        // Name: Krishanth | REG NO: 2117250020218 | CSE D
        System.out.println("NAME: KRISHANTH");
        System.out.println("REG NO: 2117250020218");
    }
}
