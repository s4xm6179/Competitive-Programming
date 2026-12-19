import java.io.*;
import java.util.*;

public class BDifferenceOfGcds{
    public static void main(String[] args)throws Exception{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int t = Integer.parseInt(br.readLine());
        while(t-- > 0){
            StringTokenizer st = new StringTokenizer(br.readLine());
            int n = Integer.parseInt(st.nextToken()), l = Integer.parseInt(st.nextToken()), r = Integer.parseInt(st.nextToken());
            int d = r-l+1;
            ArrayList<Integer>list = new ArrayList<>();
            list.add(l);
            String ans = "YES";
            for(int i = 2;i<=n;i++){
                if(r%i>=d || r<i){
                    ans = "NO";
                    break;
                }
                list.add((r/i)*i);
            }
            System.out.println(ans);
            if(ans.equals("YES")){
                for(int i = 0;i<n;i++){
                    System.out.print(list.get(i) + " ");
                }
                System.out.println();
            }
        }
    }
}

/*
Codeforces: 1708B - Difference of GCDs
https://codeforces.com/problemset/problem/1708/B
*/