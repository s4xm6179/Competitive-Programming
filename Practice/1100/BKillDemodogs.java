import java.io.*;
import java.util.*;

public class BKillDemodogs{
    public static void main(String[] args)throws Exception{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int t = Integer.parseInt(br.readLine());
        while(t-- > 0){
            long n = Long.parseLong(br.readLine());
            long sum = 0;
            long mod = 1000000007;
            long a = n;
            long b = n+1;
            long c = 4*n - 1;
            if(a%2==0){
                a = a/2;
            }else{
                b = b/2;
            }
            if(a%3==0){
                a = a/3;
            }else if(b%3==0){
                b = b/3;
            }else{
                c = c/3;
            }
            sum = ((a * b)%mod * (c%mod))%mod;
            sum = (sum * 2022)%mod;
            System.out.println(sum);
        }
    }
}

/*
Codeforces: 1731B - Kill Demodogs
https://codeforces.com/problemset/problem/1731
*/