import java.io.*;
import java.util.*;

public class ADragons{
    public static void main(String[] args)throws Exception{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        int s = Integer.parseInt(st.nextToken()), n = Integer.parseInt(st.nextToken());
        HashMap<Integer,Integer>map = new HashMap<>();
        HashSet<Integer>set = new HashSet<>();
        for(int i = 0;i<n;i++){
            st = new StringTokenizer(br.readLine());
            int x = Integer.parseInt(st.nextToken());
            set.add(x);
            int y = Integer.parseInt(st.nextToken());
            map.put(x,map.getOrDefault(x,0)+y);
        }
        int k = 0;
        int[] arr = new int[set.size()];
        for(int ss : set){
            arr[k++] = ss;
        }
        Arrays.sort(arr);
        for(int i = 0;i<k;i++){
            if(arr[i]>=s){
                System.out.println("NO");
                return ;
            }
            s += map.get(arr[i]);
        }
        System.out.println("YES");
    }
}

/*
Codeforces: 230A - Dragons
https://codeforces.com/problemset/problem/230/A
*/