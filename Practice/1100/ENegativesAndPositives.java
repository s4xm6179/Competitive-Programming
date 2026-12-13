import java.io.*;
import java.util.*;

public class ENegativesAndPositives{
    public static void main(String[] args)throws Exception{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int t = Integer.parseInt(br.readLine());
        while(t-- > 0){
            int n= Integer.parseInt(br.readLine());
            StringTokenizer st = new StringTokenizer(br.readLine());
            boolean flag = false;
            int min = Integer.MAX_VALUE;
            int negCount = 0;
            long sum = 0;
            for(int i = 0;i<n;i++){
                int num = Integer.parseInt(st.nextToken());
                if(num<0){
                    negCount++;
                }
                num = Math.abs(num);
                if(num<min){
                    min = num;
                }
                sum += num;
            }
            if(!flag && negCount%2!=0){
                sum -= 2 * min;
            }
            System.out.println(sum);
        }
    }
}

/*
Codeforces: 1791E - Negatives and Positives
https://codeforces.com/problemset/problem/1791/E
*/