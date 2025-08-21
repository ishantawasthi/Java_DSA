package Queue;

import java.util.Deque;

public class Dequeue_Implementation {
     static class Node {
         int val;
         Node next;
         Node prev;

         Node(int val) {
             this.val = val;
             this.prev = null;
             this.next = null;
         }
     }
      static  class Deque{

         Node front;
         Node rear;
         int size;

         Deque(){
             front=rear=null;
             size=0;
         }

         boolean isEmpty(){
             if(size==0) return true;
             else return false;
         }

         int size(){
             return size;
         }

       void insertfront(int data){
             Node newNode=new Node(data);
             if(front==null)  rear=front=newNode;
             else {
                 newNode.next=front;
                 front.prev=newNode;
                 front=newNode;
             }
             size++;
       }

      void insertRear(int data){
          Node newNode=new Node(data);
          if(rear==null)  rear=front=newNode;
          else{
              newNode.prev=rear;
              rear.next=newNode;
              rear=newNode;
          }
          size++;
      }

      void deletefront(){
             if(size==0) System.out.println("underflow");
             else {
                 Node temp=front;
               front=  front.next;
               if(front==null)  rear=null;
               else   front.prev=null;
             }
             size--;
      }


      void deleterear(){
          if(size==0) System.out.println("underflow");
          else {
              Node temp=rear;
              rear=  rear.next;
              if(rear==null)  front=null;
              else   rear.next=null;
          }
          size--;
      }

      int getfront(){
             if(size==0){
                 System.out.println("undeflow");
                 return -1;
             }
             else{
                 return front.val;
             }
      }

          int getrear(){
              if(size==0){
                  System.out.println("undeflow");
                  return -1;
              }
              else{
                  return rear.val;
              }
          }


        }


    public static void main(String[] args) {

        Deque dq=new Deque ();
        dq.insertfront(5);
        dq.insertfront(4);
        dq.insertfront(47);
        dq.insertfront(6);
        dq.deleterear();
        dq.insertRear(14);

        System.out.println(dq.getfront());
        System.out.println(dq.getrear());
        System.out.println(dq.size());







    }
}
