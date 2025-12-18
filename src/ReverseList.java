public class ReverseList {

    private class Node{
        private int val;
        private Node next;

        public Node(){};
        public Node(int val) {
            this.val = val;
        }
    }

    public Node reverse(Node head){
        Node prev = null;
        Node curr = head;
        Node next = head.next;

        while(curr != null){
            curr.next = prev;
            prev = curr;
            curr = next;
            next = next.next;
        }
        return prev;
    }
}
