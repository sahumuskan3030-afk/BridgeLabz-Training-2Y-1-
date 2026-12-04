package Queue.Practice;

import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;

public class ImplementStackUsingQueue {
    public static class Stack {
        Queue<Integer> queue;

        Stack() {
            queue = new LinkedList<>();

        }
            public  void push ( int x){
                queue.add(x);
                for (int i = 1; i < queue.size(); i++) {
                    queue.add(queue.remove());
                }
            }

            public  int pop() {
                return queue.remove();
            }

            public  int top() {
                return queue.peek();
            }

            public  boolean empty() {
                return queue.isEmpty();
            }
        }


    static void main() {
        Scanner sc=new Scanner(System.in);
        Stack stack=new Stack();
        System.out.println("enter number of operations:");
        int n=sc.nextInt();

        System.out.println("1=push, 2=pop");

        for(int i=0;i<n;i++){
            int op =sc.nextInt();
            switch (op){
                case 1:
                    int x=sc.nextInt();
                    stack.push(x);
                    System.out.println("pushed:"+x);
                    break;

                case 2:
                    if(!stack.empty()){
                        System.out.println("popped:"+stack.pop());
                    }else{
                        System.out.println("stack is empty");
                    }
                    break;

                case 3:
                    if(!stack.empty()){
                        System.out.println("top:"+stack.top());
                    }else{
                        System.out.println("stack is empty");
                    }
                    break;

                case 4:
                    System.out.println("empty:"+stack.empty());
                    break;

                default:
                    System.out.println("invalid operation");
            }
        }
sc.close();
    }
}
