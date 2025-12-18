public class DoublyLinkedList {

    private Node head;

    private class Node{
        private int value;
        private Node next;
        private Node prev;

        public Node(int value) {
            this.value = value;
        }

        public Node(int value, Node next, Node prev) {
            this.value = value;
            this.next = next;
            this.prev = prev;
        }
    }

    public void insertFirst(int value){
        Node node = new Node(value);

        if(head == null){
            head = node;
            return;
        }

        head.prev = node;
        node.next = head;
        head = node;
    }

    public void insertLast(int value){
        Node node = new Node(value);

        if(head == null){
            head = node;
            return;
        }

        Node temp = head;
        while(temp.next != null){
            temp = temp.next;
        }

        temp.next = node;
        node.prev = temp;
    }

    public void deleteFirst(){
        if(head==null){
            throw new RuntimeException("list is empty");
        }

        if(head.next == null){
            head = null;
            return;
        }

        head.next.prev = null;
        head = head.next;
    }

    public void deleteLast(){
        if(head==null){
            throw new RuntimeException("list is empty");
        }

        if(head.next == null){
            head=null;
            return;
        }

        Node temp = head;
        while(temp.next.next != null){
            temp = temp.next;
        }

        temp.next = null;
    }

    public void printList(){
        if(head==null){
            throw new RuntimeException("list is empty");
        }

        Node temp = head;
        while(temp != null){
            System.out.print(temp.value + " -> ");
            temp = temp.next;
        }
        System.out.println("END");
    }
}
