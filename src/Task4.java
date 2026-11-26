import java.util.Scanner;

public class Task4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String input = sc.nextLine().trim();

        if (input.isEmpty()) {
            System.out.println("Words = 0");
        } else {
            String[] words = input.split("\\s+");
            System.out.println("Words = " + words.length);
        }
    }
}
