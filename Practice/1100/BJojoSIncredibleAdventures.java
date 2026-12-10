import java.io.*;
import java.util.*;
 
public class BJojoSIncredibleAdventures {
    public static void main(String[] args)throws Exception {
      BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
      int t = Integer.parseInt(br.readLine());
      while(t-- > 0){
        String s = br.readLine();
        long count = 0, maxCount = 0;
        int k = 0;
        while(k<s.length() && s.charAt(k++)=='1'){
          count++;
        }
        if(count==s.length()){
          System.out.println(count * count);
          continue;
        }
        for(int i = s.length()-1;i>=0;i--){
          if(s.charAt(i)=='1'){
            count++;
          }else{
            maxCount = Math.max(count,maxCount);
            count = 0;
          }
        }
        maxCount = Math.max(count,maxCount);
        long low = 1, high = maxCount;
        long ans = 0;
        while(low<=high){
          ans = Math.max(ans, low*high);
          low++;
          high--;
        }
        System.out.println(ans);
      }
    }
}

/*
Codeforces: 1820B - JoJo's Incredible Adventures
https://codeforces.com/problemset/problem/1820/B
*/