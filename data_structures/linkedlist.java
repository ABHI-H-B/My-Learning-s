
// import java.util.*;
class Node{
    int data;
    Node next;
    
    Node(int data){
        this.data=data;
        this.next=null;
    }
}
class SingleLinkedList{
    Node head;
    public void insertatbegin(int data){
        Node new_node= new Node(data);
        if(head==null){
            head=new_node;
            return;
        }
        new_node.next=head;
        head=new_node;
    }
    public void insertatend(int data){
        Node new_node=new Node(data);
        if(head==null){
            head=new_node;
            return;
        }
        Node temp=head;
        while(temp.next!=null){
            temp=temp.next;
        }
        temp.next=new_node;
    }
    public void insertatpos(int pos,int data){
        
        pos=pos-1;
        Node newNode = new Node(data);
        Node temp=head;
        if(pos==0){
            newNode.next=head;
            head=newNode;
            return;
        }
        for(int i=1;i<=pos;i++){
            if(temp.next==null){
                System.out.println("position is out of bound");
                return;
            }
            if(i==pos){
               newNode.next=temp.next;
                temp.next=newNode;
            }
            temp=temp.next;

        }
    }
    public void deleteatbegin(){
        if(head==null){
            System.out.println("no element found");
            return;
        }
        head=head.next;
    }
    public void deleteatlast(){
        if(head==null){
            System.out.println("no element found");
            return;
        }
        if(head.next==null){
            head=null;
            return;
        }
        Node temp=head;
        while(temp.next.next!=null){
            temp=temp.next;
        }
        temp.next=null;
    }
    public void deleteatpos(int pos){
        if(head==null){
            System.out.println("no element found");
            return;
        }
        Node temp=head;
        Node prev=null;
        int count=1;
        if(pos<1){
            System.out.println("give crt position");
            return;
        }
        if(pos==1){
            head=temp.next;
            return;
        }
        while((temp!=null) && (count<pos)){
            prev=temp;
            temp=temp.next;
            count++;
        }
        if(temp==null){
            System.out.println("Out off bound");
            return;
        }
        if(prev!=null){
        prev.next=temp.next;}
    }
    public void search(int data){
        if(head==null){
            System.out.println("no element present");
            return;
        }
        Node temp=head;
        int count=1;
        while(temp.next!=null){
            if(temp.data==data){
                System.out.println(data+" found at position "+count);
                return;
            }
            temp=temp.next;
            count++;
        }
        System.out.println("element not found");
    }
    
    public void printlist(){
        Node temp=head;
        while(temp !=null){
            System.out.print(temp.data+" --> ");
            temp=temp.next;
        }
             System.out.print(" null ");
    }
    public void reverse(){
        Node temp=head;
        Node pre=null;
        while(temp!=null){
            Node first=temp.next;
            temp.next=pre;
            pre=temp;
            temp=first;
        }
        while(pre!=null){
            System.out.print(pre.data+" --> ");
            pre=pre.next;
        }
        System.out.println("null");
    }
}
class linkedlist {
    public static void main(String[] args) {
        SingleLinkedList s1=new SingleLinkedList();
        s1.insertatbegin(1);
        s1.insertatbegin(2);
        s1.insertatend(3);
        s1.insertatend(36);
        // Scanner in =new Scanner(System.in);
        // int pos=in.nextInt();
        s1.insertatpos(2,4);
        s1.printlist();
        s1.deleteatbegin();
        System.out.println("");
        System.out.println("after deletion at start");
        s1.printlist();
        System.out.println("");
        System.out.println("after deletion at end");
        s1.deleteatlast();
        s1.printlist();
        System.out.println("");
        System.out.println("after deletion at pos");
        s1.deleteatpos(3);
        s1.printlist();
        System.out.println("");
        s1.search(8);
         System.out.println("");
        System.out.println("after reversing list");
        s1.reverse();

    }
}