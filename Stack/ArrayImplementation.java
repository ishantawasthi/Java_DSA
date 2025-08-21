package Stack;

class stack{
    int arr[]=new int [10];
    int idx=0;


    void push(int x){
        if(isFull()){
            System.out.println("stack is full");
        }
        arr[idx]=x;
        idx++;
    }
    int peek(){
        if(idx==0) {
            System.out.println("Stack is Empty");
              return 0;
        }
        return  arr[idx-1] ;
    }

    int pop(){
        if(idx==0)  return 0;
        int top=arr[idx-1];
        arr[idx]=0;
        idx--;
        return top;

    }
    boolean isFull(){
        if(idx==arr.length)  return true;
        else return false;
    }
    boolean isEmpty(){
        if(idx==0)  return true;
        else return false;
    }
    int size(){
        return idx;
    }


    void display(){
        for (int i = 0; i < idx; i++) {
            System.out.print(arr[i] +" ");
        }
        System.out.println();
    }

}
public class ArrayImplementation {
    public static void main(String[] args) {
        stack st=new stack();
        st.push(1);
        st.push(2);
        st.push(3);
        st.push(4);
        st.push(5);
        st.display();
        st.pop();
        System.out.println(st.pop());
        System.out.println(st.peek() );
        st.display();



    }
}
