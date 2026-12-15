import java.io.*;
import java.util.*;

public class BGcdPartition{
    public static long gcd(long a,long b){
        if(b==0){
            return a;
        }
        return gcd(b,a%b);
    }
    public static void main(String[] args)throws Exception{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int t = Integer.parseInt(br.readLine());
        while(t-- > 0){
            int n = Integer.parseInt(br.readLine());
            StringTokenizer st = new StringTokenizer(br.readLine());
            int[] arr = new int[n];
            for(int i = 0;i<n;i++){
                arr[i] = Integer.parseInt(st.nextToken());
            }
            long[] prefix = new long[n];
            long[] suffix = new long[n];
            prefix[0] = arr[0];
            suffix[n-1] = arr[n-1];
            for(int i= 1;i<n;i++){
                prefix[i] = prefix[i-1] + arr[i];
                suffix[n-i-1] = arr[n-i-1] + suffix[n-i];
            }
            long max = 0;
            for(int i = 0;i<n-1;i++){
                max = Math.max(max,gcd(prefix[i],suffix[i+1]));
            }
            System.out.println(max);
        }
    }
}

/*
Problem: Codeforces 1780B - GCD Partition
Link: https://codeforces.com/problemset/problem/1780/B
*/