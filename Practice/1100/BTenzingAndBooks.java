import java.io.*;
import java.util.*;

public class BTenzingAndBooks{
    public static void main(String[] args)throws Exception{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int t = Integer.parseInt(br.readLine());
        while(t-- > 0){
            StringTokenizer st = new StringTokenizer(br.readLine());
            int n = Integer.parseInt(st.nextToken()), x = Integer.parseInt(st.nextToken());
            int v = 0;
            int HighBitValue = 1;
            while(HighBitValue<=x){
                HighBitValue = HighBitValue<<1;
            }
            int DontNeed = x^(HighBitValue-1);
            for(int i = 0;i<3;i++){
                st = new StringTokenizer(br.readLine());
                for(int j = 0;j<n && v!=x;j++){
                    int num = Integer.parseInt(st.nextToken());
                    int temp = v|num;
                    if((temp&DontNeed)>0){
                        break;
                    }
                    v = v|num;
                }
            }
            if(v==x){
                System.out.println("Yes");
            }else{
                System.out.println("No");
            }
        }
    }
}

/*
Codeforces: 1842B - Tenzing and Books
https://codeforces.com/problemset/problem/1842/B
*/