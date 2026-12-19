package data.structures.trees;

public class BinarySearchTreeStatistics {
    public static Node root;
    public static class Node{
        int data;
        Node left;
        Node right;
        Node(int data){
            this.data = data;
        }
    }
    public static void createNode(int data){
        Node tree = new Node(data);
        if(root == null){
            root = tree;
            return;
        }
        Node curr = root;
        while (true){
            if(tree.data < curr.data){
                if(curr.left == null){
                    curr.left = tree;
                    break;
                }
                    curr = curr.left;
            }
            else{
                if(curr.right == null){
                    curr.right = tree;
                    break;
                }
                    curr = curr.right;
            }
        }
    }

    static int height(Node curr){
        if(curr==null){
            return  0;
        }
       int leftHT=  height(curr.left);
        int rightHT =height(curr.right);

        return Math.max(leftHT,rightHT)+1;
    }
    static int sum =0;
    static int summ(Node curr){
        if(curr==null){
            return  0;
        }
        int leftHT=  summ(curr.left);
        int rightHT =summ(curr.right);

        return leftHT+rightHT+ curr.data;
    }
    static int count1 =0;
    static int count(Node curr){
        if(curr==null){
            return  0;
        }
        int leftHT=  count(curr.left);

        int rightHT =count(curr.right);
        return leftHT+rightHT+1;
    }

    static void Inorder(Node val) {
        if (val == null) {
            return;
        }
        Inorder(val.left);
        System.out.print(val.data + "->");
        Inorder(val.right);
    }
    static void preorder(Node val) {
        if (val == null) {
            return;
        }
        System.out.print(val.data + "->");
        preorder(val.left);
        preorder(val.right);
    }
    static void postorder(Node val) {
        if (val == null) {
            return;
        }
        postorder(val.left);
        postorder(val.right);
        System.out.print(val.data + "->");
    }
    public static void main(String[] args){
        int arr[] = { 12, 14, 16,11,13};
        for(int val:arr){
            createNode(val);
        }

//        System.out.println("inorder traversal");
//        Inorder(root);
//        System.out.println("preorder traversal");
//        preorder(root);
//        System.out.println("postorder traversal");
//        postorder(root);
        System.out.println("sum of tree:"+summ(root));
        System.out.println("the height of the tree:"+height(root));
        System.out.println("Total elements in the tree:"+count(root));
    }
}
