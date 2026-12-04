package Queue.Practice;

public class queueImp {
    public static class deQueue{
        int arr[]=new int[5];
        int size;
        int rear;
        int front;

        public void deQueue(int data){
            if(arr.length==rear){
                System.out.println("stack is full");
                return;
            }
            arr[rear]=data;
            rear++;
            size++;
        }
    }
}
