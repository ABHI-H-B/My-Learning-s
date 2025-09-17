// class CircularQueue{
//     int max_size;
//     int front=-1;
//     int rear=-1;
//     int queueArray[];
//     CircularQueue(int max_size){
//         this.max_size=max_size;
//         this.queueArray=new int[max_size];
//     }
//     public boolean isFull(){
//         return rear==max_size-1 && front==0;
//     }
//     public boolean isEmpty(){
//         return front==-1;
//     }
//     public void enqueue(int data){
//         if(isFull()){
//             System.out.println("Queue is full");
//             return;
//         }
//         if(isEmpty()){
//             front++;
//         }
//         if(front!=0 && rear==max_size-1){
//             queueArray[++rear]=data;
//             return;
//         }
//         rear++;
//         queueArray[rear]=data;
//     }
//     public int dequeue(){
//         if(isEmpty()){
//             System.out.println("no elements to delete");
//             return -1;
//         }
        
//         int temp=queueArray[front];
//         front++;
//         return temp;
//     }
//     public void printQueue(){
//         if(isEmpty()){
//             System.out.println("no elements to display");
//             return;
//         }
//         for(int i=front;i<=rear;i++){
//             System.out.print(queueArray[i]+" ");
//         }
//     }
// }
class CircularQueue {
    int max_size;
    int front = -1;
    int rear = -1;
    int queueArray[];

    CircularQueue(int max_size) {
        this.max_size = max_size;
        this.queueArray = new int[max_size];
    }

    public boolean isFull() {
        return (front == (rear + 1) % max_size);
    }

    public boolean isEmpty() {
        return front == -1;
    }

    public void enqueue(int data) {
        if (isFull()) {
            System.out.println("Queue is full");
            return;
        }

        if (isEmpty()) {
            front = rear = 0;
        } else {
            rear = (rear + 1) % max_size;
        }

        queueArray[rear] = data;
    }

    public int dequeue() {
        if (isEmpty()) {
            System.out.println("No elements to delete");
            return -1;
        }

        int temp = queueArray[front];

        if (front == rear) {
            front = rear = -1;
        } else {
            front = (front + 1) % max_size;
        }

        return temp;
    }

    public void printQueue() {
        if (isEmpty()) {
            System.out.println("No elements to display");
            return;
        }

        int i = front;
        while (true) {
            System.out.print(queueArray[i] + " ");
            if (i == rear) break;
            i = (i + 1) % max_size;
        }
        System.out.println();
    }
}


public class CircularQueueop {

    public static void main(String[] args) {
        CircularQueue cq=new CircularQueue(5);
        cq.enqueue(5);
        cq.enqueue(3);
        cq.enqueue(23);
        cq.enqueue(1);
        cq.enqueue(22);
        cq.printQueue();
        System.out.println();
        System.out.println("aftert deleting --> "+ cq.dequeue());
        cq.printQueue();
        System.out.println();
        cq.enqueue(66);
        cq.printQueue();

    }
}
