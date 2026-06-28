import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int score = 0;

        System.out.println("===== Quiz Application =====");

        System.out.println("1. What is the capital of India?");
        System.out.println("a) Chennai");
        System.out.println("b) New Delhi");
        System.out.println("c) Mumbai");
        String ans1 = sc.next();
        if (ans1.equalsIgnoreCase("b")) score++;

        System.out.println("\n2. 5 + 3 = ?");
        System.out.println("a) 6");
        System.out.println("b) 7");
        System.out.println("c) 8");
        String ans2 = sc.next();
        if (ans2.equalsIgnoreCase("c")) score++;

        System.out.println("\n3. Java is a?");
        System.out.println("a) Programming Language");
        System.out.println("b) Mobile");
        System.out.println("c) Browser");
        String ans3 = sc.next();
        if (ans3.equalsIgnoreCase("a")) score++;

        System.out.println("\nYour Score: " + score + "/3");

        sc.close();
    }
}
