class Deque{
    int front=-1;
    int rear=-1;
    int max_size;
    int dequeArray[];
    Deque(int max_size){
        this.max_size=max_size;
        this.dequeArray=new int[max_size];
    }
    public boolean isFull(){
        return front==(rear+1)%max_size;
    }
    public boolean isEmpty(){
        return front==-1;
    }
    public void insert_at_last(int data){
        if (isFull()) {
            System.out.println("Queue is full");
            return;
        }

        if (isEmpty()) {
            front = rear = 0;
        } else {
            rear = (rear + 1) % max_size;
        }

        dequeArray[rear] = data;
    }
    public void insert_at_front(int data){
        if(isFull()){
            System.out.println("queue is full");
            return;
        }
        if(isEmpty()){
            front=rear=0;
        }
        else if(front==0){
            front=max_size-1;
        }
        else{
            front=front-1;
        }
        dequeArray[front]=data;
    }
    public void removeFront() {
        if (isEmpty()) {
                System.out.println("Deque is empty");
                return;
        }

        front = (front + 1) % max_size;
        }
        
    public void removeRear(){
        if (isEmpty()) {
            System.out.println("Deque is empty");
            return;
        }
        rear=(rear-1+max_size)%max_size;

    }
    public void printDeque() {
        if (isEmpty()) {
            System.out.println("Deque is empty");
            return;
        }

        System.out.print("Deque: ");
        int i = front;
        while(true) {
            System.out.print(dequeArray[i] + " ");
            if(i==rear){
                break;
            }
            i = (i + 1) % max_size;
        }
        System.out.println();
    }
}

public class DequeOperation {
    public static void main(String[] args) {
        Deque dq=new Deque(5);
        dq.insert_at_front(10);
        dq.insert_at_front(2);
        dq.insert_at_front(3);
        dq.insert_at_last(4);
        dq.printDeque();
        System.out.println();
        dq.removeFront();
        dq.printDeque();
        System.out.println();
        dq.removeRear();
        dq.printDeque();
    }
}
