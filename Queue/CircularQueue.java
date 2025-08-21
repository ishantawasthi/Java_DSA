package Queue;

public class CircularQueue {
    public  static class cqa {
        int front = 1;
        int rear = 1;
        int size = 0;
        int[] arr = new int[5];

        void add(int val) {
            if (size == arr.length) {
                System.out.println("array is full");
                return;
            } else if (size == 0) {
                front = rear = 0;
                arr[0] = val;
            } else if (rear < arr.length) {
                arr[++rear] = val;
            } else if (rear == arr.length) {
                rear = 0;
                arr[0] = val;

            }
            size++;
        }

        int remove() {

            if (size == 0) {
                System.out.println("Queue is Empty");
                return -1;
            } else {
                int val = arr[front];
                if (front == arr.length) front = 0;
                else front++;
                size--;
                return val;
            }

        }


        int peek() {
            if (size == 0) {
                System.out.println("Queue is Empty");
                return -1;
            } else return arr[front];
        }

        void display() {
            if (size == 0) {
                System.out.println("Queue is Empty");
                return;
            } else if (front <= rear) {
                for (int i = front; i <= rear; i++) {
                    System.out.print(arr[i] + " ");
                }
            } else {
                for (int i = front; i < arr.length; i++) {
                    System.out.print(arr[i] + ",");
                }
                for (int i = 0; i < rear; i++) {
                    System.out.print(arr[i] + ",");
                }

            }
            System.out.println();
        }

        boolean isEmpty() {
            if (size == 0) return true;
            else return false;

        }
    }

    public static void main(String[] args) {

      cqa q=new cqa();
      q.display();
        q.add(1);
        q.add(2);
        q.add(3);
        q.add(4);
        q.add(5) ;
        q.display();
        q.remove();
        q.display();
        System.out.println(q.peek());


    }
}
