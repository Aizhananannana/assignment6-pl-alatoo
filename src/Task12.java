import java.util.Scanner;

public class Task12 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String input = sc.nextLine().replaceAll("\\s+", "");

        char operator = ' ';
        int opIndex = -1;

        for (int i = 1; i < input.length(); i++) {
            char ch = input.charAt(i);
            if (ch == '+' || ch == '-' || ch == '*' || ch == '/') {
                operator = ch;
                opIndex = i;
                break;
            }
        }

        double num1 = Double.parseDouble(input.substring(0, opIndex));
        double num2 = Double.parseDouble(input.substring(opIndex + 1));
        double result = 0;

        switch (operator) {
            case '+': result = num1 + num2; break;
            case '-': result = num1 - num2; break;
            case '*': result = num1 * num2; break;
            case '/': result = num1 / num2; break;
        }

        if (result == (long) result) {
            System.out.println((long) result);
        } else {
            System.out.println(result);
        }
    }
}
