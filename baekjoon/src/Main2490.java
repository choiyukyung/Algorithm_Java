import java.io.*;
import java.util.*;

public class Main2490 {

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st;
        StringBuffer sb = new StringBuffer();
        
        for(int t = 0; t<3 ;t++) {
            int n = 0;
            st = new StringTokenizer(br.readLine());
            for(int i = 0; i<4; i++) {
                n += Integer.parseInt(st.nextToken());
            }
            String result = new String();
            
            switch (n) {
                case 0:
                    result = "D";
                    break;
                case 1:
                    result = "C";
                    break;
                case 2:
                    result = "B";
                    break;
                case 3:
                    result = "A";
                    break;
                case 4:
                    result = "E";
                    break;
            }
            sb.append(result).append("\n");
            
        }

        System.out.println(sb);

    }

}
