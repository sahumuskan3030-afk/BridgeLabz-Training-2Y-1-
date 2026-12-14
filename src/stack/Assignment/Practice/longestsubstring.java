package stack.Assignment.Practice;

import java.util.HashSet;

public class longestsubstring {
    static void main() {
        String s="abcbbcbb";
        HashSet<Character> set=new HashSet<>();
        int start=0;
        int maxLen=Integer.MIN_VALUE;
        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            if(!set.contains(ch)){
                set.add(ch);
            }else{
                while(set.contains(ch)){
                    set.remove(s.charAt(start));
                    start++;
                }
                set.add(ch);
            }
            maxLen=Math.max(i-start+1,maxLen);
        }
        System.out.println(maxLen);
    }
}
