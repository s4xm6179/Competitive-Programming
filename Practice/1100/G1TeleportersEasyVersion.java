import java.io.*;
import java.util.*;

public class G1TeleportersEasyVersion{
    public static void main(String[] args)throws Exception{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int t = Integer.parseInt(br.readLine());
        while(t-- > 0){
            StringTokenizer st = new StringTokenizer(br.readLine());
            int n = Integer.parseInt(st.nextToken()), c = Integer.parseInt(st.nextToken());
            st  = new StringTokenizer(br.readLine());
            long[] arr = new long[n];
            for(int i = 0;i<n;i++){
                long num = Long.parseLong(st.nextToken());
                arr[i] = num + i + 1;
            }
            Arrays.sort(arr);
            int count = 0;
            int k = 0;
            while(k<n && arr[k]<=c){
                count++;
                c -= arr[k++];
            }
            System.out.println(count);
        }
    }
}

/*
Codeforces: 1791G1 - Teleporters (Easy Version)
https://codeforces.com/problemset/problem/1791/G1
*/