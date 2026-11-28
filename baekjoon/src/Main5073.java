import java.io.*;
import java.util.*;

public class Main5073 {
    static int n;

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        
        int[] arr = new int[3];
        StringBuilder sb = new StringBuilder();
        while(true) {

            for(int i = 0; i<3; i++) {
                arr[i] = Integer.parseInt(st.nextToken());
            }

            Arrays.sort(arr);

            if(arr[0] == 0 && arr[2] ==0) {
                break;
            }

            if(arr[0] + arr[1] <= arr[2]) {
                sb.append("Invalid");
            } else if(arr[0] == arr[2]) {
                sb.append("Equilateral");
            } else if(arr[0] == arr[1] || arr[1] == arr[2]) {
                sb.append("Isosceles");
            } else {
                sb.append("Scalene");
            }

            sb.append("\n");

            st = new StringTokenizer(br.readLine());
        }

        System.out.println(sb);

    }

}
