import java.util.*;

public class BinaryTree {

    public BinaryTree(){}
    private class Node{
        private int val;
        private Node left;
        private Node right;

        private Node(int val){
            this.val = val;
        }
    }

    private Node root;
    public void insert(Scanner scanner){
        System.out.println("Enter the value: ");
        int val = scanner.nextInt();
        root = new Node(val);
        insert(scanner, root);
    }

    public void insert(Scanner scanner, Node node){
        System.out.println("Do you want to enter to the left of : " + node.val);
        boolean left = scanner.nextBoolean();
        if(left){
            System.out.println("Enter the value of the left of : "+ node.val);
            node.left = new Node(scanner.nextInt());
            insert(scanner, node.left);
        }

        System.out.println("Do you want to enter to the right of : " + node.val);
        boolean right = scanner.nextBoolean();
        if(right){
            System.out.println("Enter the value of the right of : "+ node.val);
            node.right = new Node(scanner.nextInt());
            insert(scanner, node.right);
        }
    }

    public void printTree(){
        printTree(root,"");
    }

    public void printTree(Node node,String indent){
        if(node == null){
            return;
        }
        System.out.println(indent + node.val);
        printTree(node.left,indent + "\t");
        printTree(node.right,indent + "\t");
    }

    public void bfs(){

        List<List<Integer>> list = bfs(root);
        System.out.println(list);
    }

    private List<List<Integer>> bfs(Node node){
        Queue<Node> queue = new LinkedList<>();
        List<List<Integer>> list = new ArrayList<>();
        if(node == null) return list;
        queue.offer(node);
        while(!queue.isEmpty()){
            int level = queue.size();
            List<Integer> sub = new ArrayList<>();
            for(int i=0; i<level; i++){
                if(queue.peek().left != null) queue.offer(queue.peek().left);
                if(queue.peek().right != null) queue.offer(queue.peek().right);
                sub.add(queue.poll().val);
            }
            list.add(sub);
        }
        return list;
    }

    public int height(){
        return maxDepth(root);
    }
    int height = 0;

    public int maxDepth(Node root) {
        if(root == null) return 0;

        height = Math.max(maxDepth(root.left), maxDepth(root.right))+1;
        System.out.println("node "+ root.val + "  height "+height);
        return height;
    }

    public boolean isBalanced(){
        return isBalanced(root);
    }

    // this calculates height of tree again and again and will lead to time complexity = o(n2)
    public boolean isBalanced(Node root) {
        if(root == null) return true;

        boolean one = Math.abs(maxDepth(root.left) - maxDepth(root.right)) <=1;
        boolean two = isBalanced(root.left);
        boolean three = isBalanced(root.right);
        return one && two && three;
    }

    public boolean isBalancedTree(){
        return !(isBalancedTree(root)==-1);
    }
    //Time complexity = O(n)
    public int isBalancedTree(Node root) {
        if(root == null) return 0;

        int left = isBalancedTree(root.left);
        if(left == -1) return -1;
        int right = isBalancedTree(root.right);
        if(right == -1) return -1;

        if(Math.abs(left -right) > 1) return -1;
        height = Math.max(left, right)+1;
        return height;
    }

    public static void main(String[] args) {
        BinaryTree bt = new BinaryTree();
        Scanner sc = new Scanner(System.in);
        bt.insert(sc);
        bt.printTree();
        bt.bfs();
        System.out.println(bt.height());
        System.out.println(bt.isBalanced());
    }
}
