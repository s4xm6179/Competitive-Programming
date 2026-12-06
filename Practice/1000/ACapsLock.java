import java.io.*;
import java.util.*;

public class ACapsLock{
    public static void main(String[] args)throws Exception{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String s = br.readLine();
        int count = 0;
        for(int i = 0;i<s.length();i++){
            if((int)s.charAt(i)>=65 && (int)s.charAt(i)<=90){
                count++;
            }
        }
        if(s.charAt(0)>90 && count==s.length()-1){
            if((int)s.charAt(0)>90){
                int ch = s.charAt(0);
                ch -= 32;
                System.out.print((char)ch);
            }else{
                System.out.print(s.charAt(0));
            }
            for(int i = 1;i<s.length();i++){
                int ch = s.charAt(i);
                if(ch<=90){
                    ch += 32;
                }
                System.out.print((char)ch);
            }
            System.out.println();
        }else if(count==s.length()){
            for(int i = 0;i<s.length();i++){
                int ch = (int)s.charAt(i);
                ch += 32;
                System.out.print((char)ch);
            }
            System.out.println();
        }else{
            System.out.println(s);
        }
    }
}

/*
Codeforces: 131A - Caps Lock
https://codeforces.com/problemset/problem/131/A
*/