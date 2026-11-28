import java.io.*;
import java.util.*;

public class Main2576 {
    static int n;

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st;

        int oddSum = 0;
        int oddMin = 100;

        for (int t = 0; t<7; t++) {
            st = new StringTokenizer(br.readLine());
            n = Integer.parseInt(st.nextToken());

            if(n%2 == 1) {
                oddSum += n;
                oddMin = Integer.min(oddMin, n);
            }
        }

        if(oddSum == 0) {
            System.out.println("-1");
        } else {
            System.out.println(oddSum);
            System.out.println(oddMin);
        }

    }

}
