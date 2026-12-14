package stack.Assignment.Practice;

import java.util.HashMap;
import java.util.Stack;

public class prevGreater {
    static void main() {
        int[] arr={4,1,2};
        Stack<Integer> st=new Stack<>();
        HashMap<Integer,Integer> map=new HashMap<>();
        for(int num:arr){
            while(!st.isEmpty() && st.peek()<=num){
               st.pop();
            }
            if(st.empty()){
                map.put(num,-1);
            }else{
                map.put(num,st.peek());
            }
            st.push(num);
        }


        for(int i=0;i<arr.length;i++){
            arr[i]=map.get(arr[i]);
            System.out.println(arr[i]);
        }
    }
}
