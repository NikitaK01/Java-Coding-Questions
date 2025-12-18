public class SegmentTree {

    public static void main(String[] args) {
        int[] arr = {3,8,7,6,-2,-8,4,9};
        SegmentTree tree = new SegmentTree(arr);
        tree.display();
        System.out.println("sum from 2 to 6: " + tree.query(1,6));
        tree.update(5,8);
        tree.display();
    }

    private class Node{
        private int data;
        private int start;
        private int end;
        private Node left;
        private Node right;

        public Node(int start, int end){
            this.start = start;
            this.end = end;
        }
    }

    private Node root;

    public SegmentTree(int[] arr){
        this.root = constructTree(arr, 0, arr.length-1);
    }

    public Node constructTree(int[] arr, int start, int end){
        if(start == end){
            Node leaf = new Node(start,end);
            leaf.data = arr[start];
            return leaf;
        }
        Node node = new Node(start,end);

        int mid = (start+end)/2;

        node.left = constructTree(arr,start,mid);
        node.right = constructTree(arr,mid+1,end);

        node.data = node.left.data + node.right.data;

        return node;
    }

    public void display(){
        display(root);
    }

    private void display(Node node){
        if(node==null){
            return;
        }
        System.out.println("\t" + node.data );
        display(node.left);
        display(node.right);
    }

    public int query(int qs, int qe){
        return query(this.root, qs, qe);
    }

    private int query(Node node, int qs, int qe){
        if(node.start >= qs && node.end <= qe){
            return node.data;
        }else if(node.start > qe || node.end < qs){
            return 0;
        }else{
            return query(node.left, qs,qe) + query(node.right, qs,qe);
        }
    }

    public void update(int index, int value){
        this.root.data = update(root,index,value);
    }

    private int update(Node node, int index, int value){
        if(index >= node.start && index <= node.end ){
            if(index == node.start && index == node.end){
                node.data = value;
                return node.data;
            }else{
                int left = update(node.left, index, value);
                int right = update(node.right, index, value);
                node.data = left + right;
                return node.data;
            }
        }
        return node.data;
    }
}
