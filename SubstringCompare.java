import java.util.Scanner;

public class SubstringCompare {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String text = sc.nextLine();
        System.out.print("Enter start index: ");
        int start = sc.nextInt();
        System.out.print("Enter end index (exclusive): ");
        int end = sc.nextInt();

        StringBuilder sb = new StringBuilder();
        for (int i = start; i < end && i < text.length(); i++) {
            sb.append(text.charAt(i));
        }
        String substringCharAt = sb.toString();

        String substringMethod = "";
        if (start >= 0 && end <= text.length() && start < end) {
            substringMethod = text.substring(start, end);
        }

        boolean areEqual = substringCharAt.equals(substringMethod);

        System.out.println("Substring using charAt(): " + substringCharAt);
        System.out.println("Substring using substring(): " + substringMethod);
        System.out.println("Are both substrings equal? " + (areEqual ? "Yes" : "No"));

        sc.close();
    }
}