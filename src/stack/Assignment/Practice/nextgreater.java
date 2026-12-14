package stack.Assignment.Practice;

import java.util.HashMap;
import java.util.Stack;

public class nextgreater {
    static void main() {
        int[] arr={4, 5, 2, 10, 8};
        HashMap<Integer,Integer> map=new HashMap<>();
        Stack<Integer> st=new Stack<>();
        for(int num:arr){
            while(!st.isEmpty() && st.peek()<num){
                map.put(st.pop(),num);
            }
            st.push(num);
        }
        while(!st.isEmpty()){
            map.put(st.pop(),-1);
        }

        for(int i=0;i<arr.length;i++){
            arr[i]=map.get(arr[i]);
            System.out.print(arr[i]+" ");
        }


    }
}
