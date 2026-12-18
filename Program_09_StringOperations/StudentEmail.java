import java.util.Scanner;

public class StudentEmail {
    public static void main(String[] args) {
        System.out.println("Dhruv Prakash - 1BM25CS114");
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter email: ");
        String rawEmail = scanner.nextLine();

        String trimmedEmail = rawEmail.trim();

        System.out.println("Trimmed Email: '" + trimmedEmail + "'");

        int length = trimmedEmail.length();
        System.out.println("Length of the email: " + length);

        int atIndex = trimmedEmail.indexOf('@');
        if (atIndex > 0 && atIndex < trimmedEmail.length() - 1) {
            String username = trimmedEmail.substring(0, atIndex);
            System.out.println("Username: " + username);

            String domain = trimmedEmail.substring(atIndex + 1);
            System.out.println("Domain: " + domain);

            if (domain.equalsIgnoreCase("bmsce.ac.in")) {
                System.out.println("Verified institutional email.");
            } else {
                System.out.println("Non - institutional email");
            }
        } else {
            System.out.println("Invalid email");
        }

        String lowerCaseEmail = trimmedEmail.toLowerCase();
        System.out.println("Lowercase Email: " + lowerCaseEmail);

        System.out.print("\nEnter a prefix: ");
        String prefix = scanner.nextLine();
        if (lowerCaseEmail.startsWith(prefix.toLowerCase())) {
            System.out.println("Starts with prefix");
        } else {
            System.out.println("Does NOT start with prefix");
        }

        boolean endsWithDomain = lowerCaseEmail.endsWith("bmsce.ac.in");
        System.out.println("Ends with 'bmsce.ac.in': " + endsWithDomain);

        String updatedEmail = lowerCaseEmail.replace("bmsce.ac.in", "cse.bmsce.ac.in");
        System.out.println("Updated Email: " + updatedEmail);

        System.out.print("\nEnter a character or sequence to search: ");
        String sequence = scanner.nextLine();
        boolean containsSeq = lowerCaseEmail.contains(sequence.toLowerCase());
        System.out.println("Contains '" + sequence + "': " + containsSeq);

        System.out.print("\nEnter a second email: ");
        String secondEmail = scanner.nextLine().trim();
        if (trimmedEmail.equalsIgnoreCase(secondEmail)) {
            System.out.println("Identical");
        } else {
            System.out.println("Not identical");
        }

        scanner.close();
    }
}
