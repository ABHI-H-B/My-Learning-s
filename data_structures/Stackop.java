class Stack {
    int size;
    int top;
    int stackArray[];

    Stack(int size) {
        this.size = size;
        this.top = -1;
        this.stackArray = new int[size];
    }

    // public void balanced(String str) {
    //     // TODO Auto-generated method stub
    //     throw new UnsupportedOperationException("Unimplemented method 'balanced'");
    // }

    // public void balanced(String str) {
    //     // TODO Auto-generated method stub
    //     throw new UnsupportedOperationException("Unimplemented method 'balanced'");
    // }
}

class Stack_2 extends Stack {

    Stack_2(int size) {
        super(size);
    }

    public void push(int data) {
        if (isFull()) {
            System.out.println("Stack overflow");
            return;
        }
        stackArray[++top] = data;
    }

    public boolean isEmpty() {
        return this.top == -1;
    }

    public boolean isFull() {
        return this.top == this.size - 1;
    }
    public void pop(){
        if(isEmpty()){
            System.out.println("stack is empty");
            return;
        }
        stackArray[top--]=0;
    }

    public void print() {
        if (isEmpty()) {
            System.out.println("Stack is empty.");
            return;
        }
        System.out.println("Stack contents");
        // for (int i = top; i >= 0; i--) {
        //     System.out.println(stackArray[i]);
        // }
        for(int i:stackArray){
            System.out.println(i);
        }
    }
}
public class Stackop {

    public static void main(String[] args) {
        Stack_2 ss=new Stack_2(5);
        ss.push(22);
        ss.push(23);
        ss.push(24);
        ss.print();
        ss.pop();
        ss.print();
        ss.pop();
        ss.print();
    }
}