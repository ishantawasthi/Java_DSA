package DoublyLinkedList;

class Node {
    int val;
    Node next;
    Node prev;
     Node(int val){               //  constructor
      this.val=val;
    }
}
class DLL{
    Node head;
    Node tail;
    int size;
    void display(){
        Node temp =head;
        while(temp!=null){
            System.out.print(temp.val+" ");
            temp=temp.next;
        }
        System.out.println();

    }
    void insertAtTail(int val){
        Node temp=new Node(val);
        if(size==0)  head=tail=temp;
        else{
            tail.next=temp;
            temp.prev=tail;
            tail=temp;
        }
        size++;
    }
    void inserAthead(int val){
        Node temp=new Node(val);
        if(size==0)  head=tail=temp;
        else{
            temp.next=head;
            head.prev=temp;
            head=temp;
        }
        size++;
    }
    void deleteAtHead()  throws Error{
        if(head==null)  throw new Error("List is Empty");
        head=head.next;
        head.prev=null;
        size--;
    }
    void deleteAtTail()  throws Error{
        if(head==null)  throw new Error("List is Empty");
        tail=tail.prev;
        tail.next=null;
        size--;
    }



}

public class ImplementationOfDoublyLL {
    public static void main(String[] args) {
       DLL list=new DLL();
       list.insertAtTail(1);
       list.insertAtTail(2);
       list.display();
       list.inserAthead(5);
       list.display();

    }
}
