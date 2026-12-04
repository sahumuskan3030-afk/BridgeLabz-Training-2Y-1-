package LinkedList.PracticeQues;

import java.util.Scanner;

public class splitTwoLinkedList {
    public static class Node{
        int data;
        Node next;

        Node(int data){
            this.data=data;
            this.next=null;
        }
    }
    public static void split(Node head){
        Node temp0=new Node(-1);
        Node tempE=new Node(0);

        Node odd=temp0;
        Node even=tempE;


        Node temp=head;

        while(temp!=null){
            if(temp.data%2!=0){
                odd.next=temp;
                odd=temp;

            }else{
                even.next=temp;
                even=temp;

            }
            temp=temp.next;
        }
        odd.next=null;
        even.next=null;
        System.out.print("print the odd linked list");
        display(temp0);
        System.out.println();
        System.out.print("print the even linked list");
        display(tempE);
    }

    public static void display(Node head){
        Node temp=head;
        while(temp!=null){
            System.out.println(temp.data+"->");
            temp=temp.next;
        }
        System.out.println("null");
    }

    static void main() {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the no of list");
        int n=sc.nextInt();

        Node head=null;
        Node tail=null;

        System.out.println("enter the value of linked list");
        for(int i=0;i<n;i++){
            int value=sc.nextInt();

            Node newNode=new Node(value);

            Node temp=head;

            if (head == null) {

                head=newNode;
                tail=newNode;
            }else{
                tail.next=newNode;
                tail=newNode;
            }

        }
        split(head);
    }
}
