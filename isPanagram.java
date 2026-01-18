import java.util.Scanner;

public class PangramChecker {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String str = sc.nextLine();

        if (isPangram(str)) {
            System.out.println("is a Pangram");
        } else {
            System.out.println("is not a Pangram");
        }
    }

    public static boolean isPangram(String str) {
        if (str.length() < 26) {
            return false;
        }

        boolean[] mark = new boolean[26];
        int index = 0;
        int count = 0;

        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);

            if ('A' <= ch && ch <= 'Z') {
                index = ch - 'A';
            } else if ('a' <= ch && ch <= 'z') {
                index = ch - 'a';
            } else {
                continue;
            }

            if (!mark[index]) {
                mark[index] = true;
                count++;
            }
        }

        return count == 26;
    }
}
