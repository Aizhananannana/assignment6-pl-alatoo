import java.util.Scanner;

public class Task6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String input = sc.nextLine();
        String result = input.replaceAll("[0-9]", "");
        System.out.println(result);
    }
}
