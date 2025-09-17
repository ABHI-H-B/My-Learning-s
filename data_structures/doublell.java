 
class Node1{
    int data;
    Node1 next;
    Node1 prev;
    Node1(){

    }
    Node1(int data){
        this.data=data;
        this.next= null;
        this.prev=null;
    }
    Node1(int data,Node1 next,Node1 prev){
        this.data=data;
        this.next= next;
        this.prev=prev;
    }
}
class DoubleLinkedList{
    Node1 head;
    public void insertatbegin(int data){
        Node1 new_node=new Node1(data);
        if(head==null){
                head=new_node;
                return;
        }   
            new_node.next=head;
            head.prev=new_node;
            head=new_node;
     }
     public void insertatend(int data){
        Node1 newNode=new Node1(data);
        if(head==null){
            head=newNode;
            return;
        }
        Node1 temp= head;
        while(temp.next!=null){
            temp=temp.next;
        }
        temp.next=newNode;
        newNode.prev=temp;

     }
     public void insertatpos(int pos,int data){
        Node1 newNode= new Node1(data);
        if(pos==1){
            newNode.next=head;
            head.prev=newNode;
            head=newNode;
           return; 
        }
        Node1 temp=head;
        int count=1;
        while(temp!=null && count<pos-1){
            temp=temp.next;
            count++;
        }
        if(temp==null){
            System.out.println("out of bound");
            return;
        }
        newNode.next=temp.next;
        if(temp.next!=null){
            temp.next.prev=newNode;
        }
        temp.next=newNode;
        newNode.prev=temp;

     }
     public void deleteatbegin(){
        if(head==null){
            System.out.println("No elements to delete");
            return;
        }
            head=head.next;
            if(head!=null){
            head.prev=null;}
     }
    public void deleteatend(){
        if(head==null){
            System.out.println("No elements to delete");
            return;
        }
        if(head.next==null){
            head=null;
            return;
        }
        Node1 temp=head;
        Node1 pre_node=null;
        while(temp.next!=null){
            pre_node=temp;
            temp=temp.next;
        }
        pre_node.next=null;
     }
     public void deleteatpos(int pos){
        if(head==null){
            System.out.println("No elements to delete");
            return;
        }
        if(pos==1){
            head=head.next;
            if(head!=null){
            head.prev=null;}
            return;
        }
        Node1 temp=head;
        Node1 pre_node=null;
        int count=1;
        while(temp!=null && count<pos){
            pre_node=temp;
            temp=temp.next;
            count++;
        }
        if(temp==null){
            System.out.println("Out of bound");
            return;
        }
        
        pre_node.next=temp.next;
        if(temp.next!=null){
        temp.next.prev=pre_node;}
     }
     public void search(int val){
        Node1 temp=head;
        int pos=1;
        while(temp!=null){
            if(temp.data==val){
                System.out.println("element is at the position --> "+ pos);
                return;
            }
            
            temp=temp.next;
            if(temp==null){
                System.out.println("element is not in the list");
                return;
            }
            pos++;
        }
     }

     public void printlist(){
        Node1 temp=head;
        while(temp!=null){
            System.out.print(temp.data + " --> ");
            temp=temp.next;
        }
        System.out.println("null");
     }
     public void backward_display(){
            Node1 temp=head;
            while(temp.next!=null){
                temp=temp.next;
            }
            
            System.out.println("backward display");
            System.out.print("null");
            while(temp!=null){
                
                System.out.print( " <-- "+temp.data);
                temp=temp.prev;
            }
            System.out.print(" <-- null");
     }
}


public class doublell {
    public static void main(String[] args) {
        DoubleLinkedList d1= new DoubleLinkedList();
        d1.insertatbegin(0);
        d1.insertatbegin(1);
        d1.insertatbegin(12);
        d1.insertatend(5);
        d1.insertatpos(3,33);
        d1.insertatpos(4,32);
        d1.insertatpos(7,22);
        d1.printlist();
        d1.deleteatbegin();
        System.out.println();
        System.out.println("after deletion at start");
        d1.printlist();
        d1.deleteatend();
        System.out.println();
        System.out.println("after deletion at end");
        d1.printlist();
        System.out.println();
        System.out.println("after deletion at position");
        d1.deleteatpos(4);
        d1.printlist();
        System.out.println();
        System.out.println("Searching the element in list");
        d1.search(3);
        System.out.println();
        d1.backward_display();
    }
    
}
