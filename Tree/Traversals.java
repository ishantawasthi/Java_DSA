package Tree;

public class Traversals {
    static void preorder(Node root){
        if(root==null)  return ; //   Base case
        System.out.print(root.val+" ");
        preorder(root.left);
        preorder(root.right);
    }
    static void postorder(Node root){
        if(root==null)  return ; //   Base case

        postorder(root.left);
        postorder(root.right);
        System.out.print(root.val+" ");
    }
    static void Inorder(Node root){
        if(root==null)  return ; //   Base case
        Inorder(root.left);
        System.out.print(root.val+" ");
        Inorder(root.right);
    }
    public static void main(String[] args) {
        Node a = new Node(2);
        Node b = new Node(4);
        Node c = new Node(5);
        Node d = new Node(6);
        Node e = new Node(9);
        Node f = new Node(2);
        Node g=  new Node(12);
        a.left=b; a.right=c;
        b.left=d; b.right=e;
        c.left=f; c.right=g;
        preorder(a);
        System.out.println();
        Inorder(a);
        System.out.println();
        postorder(a);
    }
}
