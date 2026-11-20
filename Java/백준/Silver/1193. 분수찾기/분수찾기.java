import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int x = sc.nextInt();
        int line = 1; // 대각선 번호

        while (x > line) {
            x = x - line;
            line++;
        }

        int a; // 분자
        int b; // 분모

        if (line % 2 == 0) {
            a = x;
            b = line + 1 - x;
        } else {
            a = line + 1 - x;
            b = x;
        }

        System.out.println(a + "/" + b);
    }
}