import java.util.LinkedList;
import java.util.Queue;

public class BST {

    private class Node{
        private int value;
        private Node left;
        private Node right;
        private int height;

        public Node(int value){
            this.value = value;
        }

        public int getValue(){
            return value;
        }
    }

    private Node root;

    public int getHeight(Node node){
        return node == null ? -1 : node.height;
    }

    public boolean isEmpty(){
        return root == null;
    }

    public void insert(int value){
        root = insert(value, root);
    }

    private Node insert(int value, Node node){
        if(node == null){
            node = new Node(value);
            return node;
        }

        if(value < node.value){
            node.left = insert(value, node.left);
        }

        if(value > node.value){
            node.right = insert(value, node.right);
        }

        node.height = Math.max(getHeight(node.left), getHeight(node.right)) + 1;
        System.out.println("Height of "+node.value + " is : "+node.height);

        return node;
    }

    public void insertMany(int[] nums){
        for(int num: nums){
            insert(num);
        }
    }

    public void display(){
        display(root, "Root value : ");
    }

    private void display(Node node, String msg){
        if(node == null){
            return;
        }
        System.out.println(msg + node.value);
        display(node.left, "Left of "+node.getValue()+ " : ");
        display(node.right, "Right of "+node.getValue()+ " : ");
    }

    public void displayPreOrder(){
        System.out.println("Pre Order traversal");
        displayPreOrder(root);
    }

    private void displayPreOrder(Node node){
        if(node == null){
            return;
        }
        System.out.print(node.value + " -> ");
        displayPreOrder(node.left);
        displayPreOrder(node.right);
    }

    public void displayInOrder(){
        System.out.println("In Order traversal");
        displayInOrder(root);
    }

    private void displayInOrder(Node node){
        if(node == null){
            return;
        }
        displayInOrder(node.left);
        System.out.println(node.value + " -> ");
        displayInOrder(node.right);
    }


    public void displayPostOrder(){
        System.out.print("Post Order traversal");
        displayPostOrder(root);
    }

    private void displayPostOrder(Node node){
        if(node == null){
            return;
        }
        displayPostOrder(node.left);
        displayPostOrder(node.right);
        System.out.print(node.value + " -> ");
    }

    public boolean isBalanced(){
        return isBalanced(root);
    }

    private boolean isBalanced(Node node){
        if(node == null) return true;

        return Math.abs(getHeight(node.left)-getHeight(node.right)) <= 1 && isBalanced(node.left) && isBalanced(node.right);
    }

    public int sumNumbers(){
        return sumNumbers(root);
    }

    public int sumNumbers(Node root) {
        return helper(root,0);
    }

    public int helper(Node root, int sum){
        if(root == null) return 0;

        int left = sum*10 + root.value + helper(root.left,sum);
        int right = sum*10 + root.value + helper(root.right,sum);

        return left+right;
    }

    public int levelOrderSuccessor(int val){
        return levelOrderSuccessor(root, val);
    }

    public int levelOrderSuccessor(Node node, int val){
        Queue<Node> queue = new LinkedList<>();
        if(node == null) return -1;
        queue.offer(node);
        while(!queue.isEmpty()){
            int levelSize = queue.size();
            for(int i=0; i<levelSize; i++){
                Node n = queue.poll();
                if(n.left!=null) queue.offer(n.left);
                if(n.right!=null) queue.offer(n.right);
                if(val == n.value) return queue.peek().value;
            }
        }
        return -1;
    }


    public static void main(String[] args) {
        BST tree = new BST();
        int[] nums = {5,3,6,7,8,2,1,9};
        tree.insertMany(nums);
        tree.display();
        System.out.println("Balanced ? " + tree.isBalanced());
        tree.displayPreOrder();
        tree.displayInOrder();
        tree.displayPostOrder();
        tree.sumNumbers();
        System.out.println("test" + tree.levelOrderSuccessor(13));
    }

}
