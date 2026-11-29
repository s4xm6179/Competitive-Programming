import java.io.*;
import java.util.*;

public class CHamburgers{
    public static void main(String[] args)throws Exception{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String s = br.readLine();
        StringTokenizer st = new StringTokenizer(br.readLine());
        int nb = Integer.parseInt(st.nextToken()), ns = Integer.parseInt(st.nextToken()), nc = Integer.parseInt(st.nextToken());
        st = new StringTokenizer(br.readLine());
        int pb = Integer.parseInt(st.nextToken()), ps = Integer.parseInt(st.nextToken()), pc = Integer.parseInt(st.nextToken());
        long r = Long.parseLong(br.readLine());
        long low = 1, high = 1000000000100L;
        long ans = 0;
        int bCount = 0, sCount = 0, cCount = 0;
        for(int i = 0;i<s.length();i++){
            if(s.charAt(i)=='S'){
                sCount++;
            }else if(s.charAt(i)=='B'){
                bCount++;
            }else{
                cCount++;
            }
        }
        while(low<=high){
            long mid = low + (high - low)/2;
            long totalB = mid * bCount, totalC = mid * cCount, totalS = mid * sCount;
            long totalPrice = (Math.max(totalB-nb,0) * (long)pb) + (Math.max(totalC-nc,0) * (long)pc) + (Math.max(totalS-ns,0) * (long)ps);
            if(totalPrice <= r && totalPrice>=0){
                ans = mid;
                low = mid + 1;
            }else{
                high = mid-1;
            }
        }
        System.out.println(ans);
    }
}

/*
Codeforces: 371C - Hamburgers
https://codeforces.com/problemset/problem/371/C
*/