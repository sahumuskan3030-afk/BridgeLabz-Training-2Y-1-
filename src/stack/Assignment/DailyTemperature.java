package stack.Assignment;

import java.util.Stack;

public class DailyTemperature {
    public static void temperature(int[] days){
        int[] result=new int[days.length];
        Stack<Integer> st=new Stack<>();
        for(int i=0;i<days.length;i++) {
            while (!st.isEmpty() && days[st.peek()] < days[i]) {
                int idx = st.pop();
                result[idx] = i - idx;
            }
            st.push(i);
        }
            for(int i=0;i<days.length;i++) {
                System.out.print(result[i] + " ");

        }
    }

    static void main() {
        int[] days={73,74,75,71,69,72,76,73};
        temperature(days);
    }
}
