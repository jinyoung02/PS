import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int n = Integer.parseInt(br.readLine());
        int answer = -1;
        int a;  // 5kg 봉지 수
        int b;  // 남은 무게

        for(a=n/5; a>=0; a--) {
            b=n-5*a;

            if(b%3==0) {
                answer=a+b/3;
                break;
            }
        }
        System.out.println(answer);
    }
}