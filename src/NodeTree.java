public class NodeTree {

    int data;
    NodeTree left;
    NodeTree right;

    public NodeTree(int data) {
        this.data = data;
        this.left = null;
        this.right = null;
    }
}

class TMain {
    public static void main(String[] args) {

        BTree tree = new BTree();

        tree.insert(10);
        tree.insert(7);
        tree.insert(3);
        tree.insert(12);
        tree.insert(15);
        tree.insert(11);


        tree.inorder();
        System.out.println();
        tree.preorder();
        System.out.println();
        System.out.println();

        System.out.println(tree.add());



    }
}
