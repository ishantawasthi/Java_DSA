package Stack;

class Node {
    int val;
    Node next;
    Node(int val){
        this.val=val;
    }
}
class stackImplementation{
    Node head=null;
    int size=0;
    void push(int x){
        Node temp=new Node(1);
        temp.next=head;
        head=temp;
        size++;
    }
    int size(){
        return size;
    }
    int pop(){
        if(head==null)  {
            System.out.println("Stack is empty");
            return -1;
        }
        int x=head.val;
        head=head.next;
        size--;
        return x;
    }
    int peek(){
        if(head==null){
            System.out.println("Stack is empty");
            return -1;
        }
        int x=head.val;
        return x;
    }
    boolean isEmpty(){
    if(size==0)  return true;
    else return false ;
    }
    void diplay(){
        diplayrec(head);
    }
    void diplayrec(Node h){
        if(h==null)  return ;
        diplayrec(h.next);
        System.out.print(h.val+" ");
    }


}
public class LinkedListImplementation {
    public static void main(String[] args) {
        stack st=new stack();
        st.push(1);
        st.push(2);
        st.push(3);
        st.push(4);
        st.push(5);
        System.out.println(st.peek());
        System.out.println(st.size());
        st.display();
        st.pop();
        System.out.println(st.size());
        System.out.println(st.pop());
        System.out.println(st.peek() );
        st.display();
    }

}
