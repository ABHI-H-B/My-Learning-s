class Node{
    int data;
    Node next;
    Node(){

    }
    Node(int data){
        this.data=data;
        this.next=null;
    }
}
class CircularLinkedList{
    Node head;
    // Node tail;
    public void insertatbegin(int data){
        Node newnode=new Node(data);
        if(head==null){
            head=newnode;
            head.next=head;
            return;
        }
        
        
        Node temp=head;
        while(temp.next!=head){
            temp=temp.next;
        }
        // tail=temp;
        temp.next=newnode;
        newnode.next=head;
        head=newnode;
    }
    public void insert_at_last(int data){
        Node newNode=new Node(data);
        if(head==null){
            head=newNode;
            newNode.next=head;
            return;
        }
        Node temp=head;
        while(temp.next!=head){
            temp=temp.next;
        }
        temp.next=newNode;
        newNode.next=head;
    }
    public void insert_at_pos(int pos,int data){
        Node newnode=new Node(data);
        if(pos==1){
            if(head==null){
            newnode.next=head;
            head=newnode;
            }
            else{
                Node temp=head;
                while(temp.next!=head){
                    temp=temp.next;
                }
                // tail=temp;
                temp.next=newnode;
                newnode.next=head;
                head=newnode;
            }
            return;
        }
        Node temp=head;
        int count=1;
        while(temp.next!=head && count<pos-1){
            temp=temp.next;
            count++;
        }
        if(count!=pos-1){
            System.out.println("out of posititon");
            return;
        }
        newnode.next=temp.next;
        temp.next=newnode;

    }
    public void deleteatbegin(){
        if(head==null){
            System.out.println("no elements to delete");
            return;
        }
        if(head.next==head){
            head=null;
            return;
        }
        Node temp=head;
        while(temp.next!=head){
            temp=temp.next;
        }
        temp.next=head.next;
        head=head.next;
    }
    public void delete_at_end(){
        if(head==null){
            System.out.println("no elements to delete");
            return;
        }
        if(head.next==head){
            head=null;
            return;
        }
        Node temp=head;
        Node prev=null;
        while(temp.next!=head){
            prev=temp;
            temp=temp.next;
        }
        prev.next=head;
    }
    public void delete_at_pos(int pos){
        if(head==null){
            System.out.println("no elements to delete");
            return;
        }
        if(pos==1){
            if(head.next==head){
                head=null;
            }
            else{
                Node temp=head;
                while(temp.next!=head){
                    temp=temp.next;
                }
                temp.next=head.next;
                head=head.next;
            }
            return;
        }
        Node temp2=head;
        Node prev=null;
        int count=1;
        while(temp2.next!=null && count<pos){
            prev=temp2;
            temp2=temp2.next;
            count++;
        }
        if(count!=pos){
            System.out.println("No elements found");
            return;
        }
        prev.next=temp2.next;        
    }
    public void printlist(){
        if(head==null){
            System.out.println("null");
            return;
        }
        Node temp=head;
        System.out.print(temp.data);
        temp=temp.next;
        while(temp!=head){
            System.out.print(" --> "+temp.data);
            temp=temp.next;
        }
        System.out.println(" --> head");
    }
}


public class Circularll {
    public static void main(String[] args) {
        CircularLinkedList c1= new CircularLinkedList();
        c1.insertatbegin(2);
        c1.insertatbegin(3);
        c1.insert_at_last(4);
        c1.insert_at_last(6);
        c1.insert_at_pos(1, 0);
        c1.printlist();
        c1.deleteatbegin();
        System.out.println();
        System.out.println("after deletion at begin");
        c1.printlist();
        System.out.println();
        System.out.println("after deletion at end");
        c1.delete_at_end();
        c1.printlist();
        System.out.println();
        System.out.println("after deletion at pos");
        c1.delete_at_pos(3);
        // System.out.println();
        //  c1.delete_at_pos(2);
        //  System.out.println();
        //  c1.deleteatbegin();
        c1.printlist();
    }
}
