import java.io.*;
import java.util.*;

public class BXeniaAndRingroad{
    public static void main(String[] args)throws Exception{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        int n = Integer.parseInt(st.nextToken()), m = Integer.parseInt(st.nextToken());
        st = new StringTokenizer(br.readLine());
        long count = 0;
        int pre = 1;
        for(int i = 0;i<m;i++){
            int num = Integer.parseInt(st.nextToken());
            if(num < pre){
                count += n;
                count -= pre-num;
            }else{
                count += (num - pre);
            }
            pre = num;
        }
        System.out.println(count);
    }
}

/*
Codeforces: 339B - Xenia and Ringroad
https://codeforces.com/problemset/problem/339/B
*/