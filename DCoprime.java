import java.io.*;
import java.util.*;

public class DCoprime{
    public static int gcd(int a, int b){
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
            int[] last = new int[1001];
            int gcdd = 0;
            for(int i = 0;i<n;i++){
                int num = Integer.parseInt(st.nextToken());
                last[num] = i+1;
                gcdd = gcd(gcdd,num);
            }
            if(gcdd>1){
                System.out.println(-1);
                continue;
            }
            long max = 0;
            for(int i = 1;i<1001;i++){
                if(last[i]==0){
                    continue;
                }
                for(int j = i;j<1001;j++){
                    if(last[j]==0){
                        continue;
                    }
                    if(gcd(i,j)==1){
                        max = Math.max(max,(long)last[i]+(long)last[j]);
                    }
                }
            }
            System.out.println((max==0?-1 : max));
        }
    }
}

/*
Codeforces: 1742D - Coprime
https://codeforces.com/problemset/problem/1742/D
*/