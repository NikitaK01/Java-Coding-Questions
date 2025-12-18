public class AVL {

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

        return rotateNode(node);
    }

    private Node rotateNode(Node node){
        //left heavy
        if(getHeight(node.left) - getHeight(node.right) > 1){
            if(getHeight(node.left.left) - getHeight(node.left.right) > 0){
                return rightRotate(node);
            }
            if(getHeight(node.left.left) - getHeight(node.left.right) < 0){
                node.left = leftRotate(node);
                return rightRotate(node);
            }
        }

        //right heavy
        if(getHeight(node.left) - getHeight(node.right) < -1){
            if(getHeight(node.right.left) - getHeight(node.right.right) < 0){
                return leftRotate(node);
            }
            if(getHeight(node.right.left) - getHeight(node.right.right) > 0){
                node.right = rightRotate(node);
                return leftRotate(node);
            }
        }

        return node;
    }

    private Node rightRotate(Node p){
        Node c = p.left;
        c.right = p;
        p.left = c.right;

        p.height = Math.max(getHeight(p.left),getHeight(p.right)) + 1;
        c.height = Math.max(getHeight(c.left),getHeight(c.right)) + 1;
        return c;
    }

    private Node leftRotate(Node p){
        Node c = p.right;
        p.right = c.left;
        c.left = p;
        p.height = Math.max(getHeight(p.left),getHeight(p.right)) + 1;
        c.height = Math.max(getHeight(c.left),getHeight(c.right)) + 1;
        return c;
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
        System.out.print(node.value + " -> ");
        displayInOrder(node.right);
    }


    public void displayPostOrder(){
        System.out.println("Post Order traversal");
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


    public static void main(String[] args) {
        AVL tree = new AVL();
        int[] nums = {1,2,3,4,5,6,7,8,9,10,11,12,13,14,15,16,17,18};
        tree.insertMany(nums);
        tree.display();
        System.out.println("Balanced ? " + tree.isBalanced());
        tree.displayPreOrder();
        tree.displayInOrder();
        tree.displayPostOrder();
    }

}
