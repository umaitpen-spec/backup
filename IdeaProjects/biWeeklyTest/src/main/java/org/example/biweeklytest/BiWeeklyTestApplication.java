package org.example.biweeklytest;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.Arrays;
import java.util.HashMap;

import static org.example.biweeklytest.BiWeeklyTestApplication.minNumberOfFrogs;


public class BiWeeklyTestApplication {

    public static void main(String[] args) {

        //rearrangeWords("Leetcode makes me happy" );
        //rearrangeWords("Keep calm and carry on" );
        //Palindrome("abaa");
        //Palindrome("abcd");
        System.out.println(minNumberOfFrogs("crcoakroak"));
        System.out.println(minNumberOfFrogs("croakcrook"));
        System.out.println(minNumberOfFrogs("croakcroak"));
        SpringApplication.run(BiWeeklyTestApplication.class, args);
    }

    public static int minNumberOfFrogs(String str) {
        int n = str.length(),frogs = 0,maxVal = 0;
        char[] alpha = new char[26];
        for(int i=0;i<n;i++)
        {
            char ch = str.charAt(i);
            if(ch == 'c')
            {
                frogs++;
                maxVal = Math.max(maxVal,frogs);
                alpha[ch-'a']++;
            }
            else if(ch == 'r')
            {
                if(alpha['c'-'a'] == 0) return -1;
                alpha[ch-'a']++;
                alpha['c'-'a']--;
            }
            else if(ch == 'o')
            {
                if(alpha['r'-'a'] == 0) return -1;
                alpha[ch-'a']++;
                alpha['r'-'a']--;
            }
            else if(ch == 'a')
            {
                if(alpha['o'-'a'] == 0) return -1;
                alpha[ch-'a']++;
                alpha['o'-'a']--;
            }
            else if(ch == 'k')
            {
                if(alpha['a'-'a'] == 0) return -1;
                alpha[ch-'a']++;
                alpha['a'-'a']--;
                frogs--;
            }
        }
        return maxVal;
    }

    public static void Palindrome(String s)
    {
        int n = s.length(),i=0;
        for( i=n-1;i>0;i--)
        {
            if(isPalindrome(s,0,i))
                break;
        }
        //System.out.println(i);
        String str = s.substring(i+1);
        String reversed = new StringBuilder(str).reverse().toString();
        System.out.println(reversed + s);
    }
    public static boolean isPalindrome(String s,int l,int r)
    {
        while(l<r && s.charAt(l) == s.charAt(r))
        {
            l++;
            r--;
        }
        return (l == r);
    }

    public static void rearrangeWords(String s) {
        String[] str = s.split(" ");
        Arrays.sort(str, (a, b) ->
                {
                        return a.length() - b.length();
                }
        );
        StringBuilder sb = new StringBuilder();
        str[0] = str[0].toUpperCase();
        str[0] = str[0].substring(0,1)+ str[0].substring(1).toLowerCase();
        sb.append(str[0]);
        for(int i=1;i<str.length;i++)
            sb.append(" "+str[i].toLowerCase());
        System.out.println(sb.toString());
    }
}