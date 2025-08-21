package Tree;
class Node {

    int val;
    Node left;
    Node right;

    Node(int val) {
        this.val = val;
    }
}
public class NodesInTree {

    static void display(Node root){
        if(root==null)  return ; //   Base case
        System.out.print(root.val+" ");
        display(root.left);
        display(root.right);
    }

     static  int sum(Node root){
        if(root ==null)  return 0;
        return root.val+sum(root.left)+sum(root.right);

    }
    static  int levels(Node root){
        if(root ==null)  return 0;
        return 1+ Math.max(levels(root.left),levels(root.right));

    }
    static  int size(Node root){
        if(root ==null)  return 0;
        return 1+size(root.left)+size(root.right);

    }
    static  int max(Node root){
        if(root ==null)  return Integer.MIN_VALUE;
        int a=root.val;
        int b=max(root.left);
        int c=max(root.right);
        return Math.max(a,Math.max(b,c));

    }
    public  static void main(String[] args) {

        Node a = new Node(2);
        Node b = new Node(4);
        Node c = new Node(5);
        Node d = new Node(6);
        Node e = new Node(9);
        Node f = new Node(2);
        a.left=b; a.right=c;
        b.left=d; b.right=e;
        c.right=f;

        System.out.println(e.val);
        System.out.println(a.left.right.val);
        display(a);
        System.out.println();
        System.out.println(sum(a));
        System.out.println(max(a));
        System.out.println(size(a));
        System.out.println(levels(a));
    }
}
