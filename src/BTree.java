public class BTree {
    NodeTree root;

    public void insert(int data) {
        root = insertRecursive(root, data);
    }

    private NodeTree insertRecursive(NodeTree root, int data) {
        // ilk olarak root boş ise ilk verilen sayıyı root yapıyoruz.
        if (root == null) {
            //burada verilen değeri root yaptık.
            root = new NodeTree(data);
        }
        // Bu yeni girilen sayı bizim asıl rootumuzdan küçük ise sola yazacağımız yer.
        else if (data < root.data) {
            root.left = insertRecursive(root.left, data);
        } else if (data > root.data) {// Bu da aynı şeyin sağ için.
            root.right = insertRecursive(root.right, data);
        }

        return root;
    }

    public void inorder() {
        inorderRecursive(root);
    }

    public void inorderRecursive(NodeTree root) {
        if (root != null) {
            inorderRecursive(root.left);
            System.out.print(root.data + " ");
            inorderRecursive(root.right);
        }
    }

    public void preorder() {
        preorderRec(root);
    }

    public void preorderRec(NodeTree root) {
        if (root != null) {
            System.out.print(root.data + " ");
            preorderRec(root.left);
            preorderRec(root.right);

        }
    }

    //Binary Search Tree deki bütün sayıları toplama methodu
    int add() {
        return addRec(root);
    }
    int addRec(NodeTree root) {
        if (root == null) {
            return 0;
        }

        return (root.data + addRec(root.left) + addRec(root.right));
    }

    //tree nin en uzun yolunu bulup döndürüyor
    int height(NodeTree root) {
        if (root == null) {
            return 0;
        }

        int leftHeight = height(root.left);
        int rightHeight = height(root.right);

        if (leftHeight > rightHeight)
            return leftHeight + 1;
        else
            return rightHeight + 1;
    }


    //ağıcı tersine çevirir
    void aynala(NodeTree root) {
        if (root == null) {
            return;
        }

        aynala(root.left);
        aynala(root.right);

        NodeTree temp = root.left;
        root.left = root.right;
        root.right = temp;
    }

    public int countLeaves(NodeTree root) {
        if (root == null) {// boşluk burada kimse yok 0
            return 0;
        }

        if (root.left == null && root.right == null) {// yapsaksa yukarıya 1 gönderiyor
            return 1;
        }

        // sağa ve sola doğru gidiyor
        return countLeaves(root.left) + countLeaves(root.right);
    }

    public NodeTree searchRecursive(NodeTree root, int arananSayi) {
        if( root == null || root.data == arananSayi)
            return root;

        if (arananSayi < root.data) {
            return searchRecursive(root.left, arananSayi);
        } else {
            return searchRecursive(root.right, arananSayi);
        }
    }
}
