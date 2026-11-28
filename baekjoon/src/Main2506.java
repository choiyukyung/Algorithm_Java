import java.io.*;
import java.util.*;

public class Main2506 {
    static int n;

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        n = Integer.parseInt(st.nextToken());
        
        st = new StringTokenizer(br.readLine());
        int answer = 0;
        int front = 0;

        for (int i = 0; i < n; i++) {
            if(Integer.parseInt(st.nextToken()) == 1) {
                front++;
            } else {
                front = 0;
            }
            answer += front;
        }

        System.out.println(answer);

    }

}
