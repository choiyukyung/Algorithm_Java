import java.io.*;
import java.util.*;

public class Main1269 {
    static int n;

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        int n = Integer.parseInt(st.nextToken());
        int m = Integer.parseInt(st.nextToken());

        int[] arr = new int[n + m];
        st = new StringTokenizer(br.readLine());
        for (int i = 0; i < n; i++) {
            arr[i] = Integer.parseInt(st.nextToken());
        }

        st = new StringTokenizer(br.readLine());
        for (int i = 0; i < m; i++) {
            arr[n + i] = Integer.parseInt(st.nextToken());
        }

        Arrays.sort(arr);
        int answer = 0;

        for (int i = 0; i < n + m - 1; i++) {
            if(arr[i] != arr[i+1]) {
                answer++;
            } else {
                i+=1;
            }
        }

        if(arr[n+m-1] != arr[n+m-2]) {
            answer++;
        }


        System.out.println(answer);

    }

}
