import java.util.Scanner;
public class q25 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        for (int i = 0; i < n; i++) {

            // spaces
            for (int j = 0; j < i; j++) {
                System.out.print(" ");
            }

            // descending alphabets
            for (char ch = (char)('A' + n - i - 1); ch >= 'A'; ch--) {
                System.out.print(ch);
            }

            // ascending alphabets
            for (char ch = 'B'; ch <= (char)('A' + n - i - 1); ch++) {
                System.out.print(ch);
            }

            System.out.println();
        }
    }
}
