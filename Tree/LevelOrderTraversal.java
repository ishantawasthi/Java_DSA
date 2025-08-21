package Tree;
import java.util.LinkedList;
import java.util.Queue;
import java.util.*;

public class LevelOrderTraversal {

   static   int n;
//    public static void levelOrder(Node root) {
//
//        Queue<Node> q=new LinkedList<>();
//        if(root!=null)  q.add(root);
//        while( !q.isEmpty()){
//            Node front=q.remove();
//            System.out.print(front.val+" ");
//            if(front.left!=null)  q.add(front.left);
//            if(front.right!=null)  q.add(front.right);
//
//        }
//    }



    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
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
//        levelOrder(a);
        System.out.println();

        for (int i = 0; i <= 3; i++) {
            n=i;
            nthlevel(a,0);
        }
    }
    public static void nthlevel(Node root, int level){

        if(root==null) return;
        if(level==n) System.out.print(root.val+" ");
        nthlevel(root.left,level+1);
        nthlevel(root.right,level+1);



    }

}
