class Queue{
    int front=-1;
    int rear=-1;
    int max_size;
    int queueArray[];
    Queue(int max_size){
        this.max_size=max_size;
        this.queueArray=new int[max_size];
    }
    public boolean isFull(){
        return rear==max_size-1;
    }
    public boolean isEmpty(){
        return front==-1;
    }
    public void enqueue(int data){
        if(isFull()){
            System.out.println("Queue is Full");
            return;
        }
        if(isEmpty()){
            front++;
        }
        queueArray[++rear]=data;
    }
    public void printQueue(){
        if(isEmpty()){
            System.out.println("queue is empty");
            return;
        }
        for(int i=front;i<max_size;i++){
            System.out.print(queueArray[i]+" ");
        }
    }
    // public void pop(){
    //     if(isEmpty()){
    //         System.out.println("no elements to remove");
    //         return;

    //     }
    //     queueArray[front]=0;
    //     for(int i=front;i<=rear;i++){
    //         queueArray[i]=queueArray[i+1];
    //     }
    //     rear--;

    // }
    public int dequeue(){
        if(isEmpty()){
            System.out.println("no elememnts to delete");
            return -1;
        }
        int temp=queueArray[front];
        if(front==rear){
            front=-1;
            rear=-1;
        }
        else{     
            front++;
        }
        return temp;
    }
}
public class Queueop {
    public static void main(String[] args) {
        Queue q1=new Queue(5);
        q1.enqueue(3);
        q1.enqueue(4);
        q1.enqueue(33);
        q1.enqueue(6);
        // q1.printQueue();
        while(!q1.isEmpty()){
            int element=q1.dequeue();
            System.out.print(element+" ");
        }
        // System.out.println();
        // // q1.pop();
        // System.out.println(q1.dequeue());
        // q1.printQueue();
    }
}
