public class CustomList {

    private Node head;

    public Node getHead() {
        return head;
    }

    public CustomList(){}

    public CustomList(Node head){
        this.head = head;
    }

    private class Node{
        private int value;
        private Node next;

        public Node(int value){
            this.value = value;
        }

        public Node(int value, Node next){
            this.value = value;
            this.next = next;
        }
    }

    public void insertFirst(int value){
        Node node = new Node(value);

        if( head == null ){
            head = node;
            return;
        }

        node.next = head;
        head = node;
    }

    public void insertLastRecursion(int val, Node temp){

        if(temp.next == null){
            Node node = new Node(val);
            temp.next = node;
            return;
        }
        insertLastRecursion(val, temp.next);
    }

    public void insertLast(int value){
        Node node = new Node(value);

        if( head == null ){
            head = node;
            return;
        }

        Node temp = head;
        while(temp.next != null){
            temp = temp.next;
        }

        temp.next = node;
    }

    public Node insertAtIndexRecursion(int index, int value, Node node){
        if(index == 0){
            Node newNode = new Node(value, node);
            return newNode;
        }

        node.next = insertAtIndexRecursion(index-1, value, node.next);
        return node;
    }

    public void insertAtIndex(int index, int value){
        Node node = new Node(value);

        if( head == null ){
            head = node;
            return;
        }
        if(index == 0){
            insertFirst(value);
        }

        int tempIndex = 0;
        Node temp = head;

        while(temp != null){
            if(tempIndex == index-1){
                node.next = temp.next;
                temp.next = node;
                break;
            }
            tempIndex++;
            temp = temp.next;
        }
    }

    public void deleteFirst(){
        if( head == null ){
            throw new RuntimeException("list is null");
        }

        head = head.next;
    }

    public void deleteLast(){
        if( head == null ){
            throw new RuntimeException("list is null");
        }

        if(head.next == null){
            head = null;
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

    public void deletefun(){
        head = deleteDuplicates(head);
    }

    public Node deleteDuplicates(Node head) {
        if(head == null){
            return null;
        }

        Node temp = head;
        while(temp.next != null){
            int value = temp.value;
            if(value == temp.next.value){
                temp.next = temp.next.next;
            }else{
                temp = temp.next;
            }
        }
        return head;
    }

    public CustomList mergeFun(Node node1, Node node2){

        return mergeTwoLists(node1, node2);
    }

    public CustomList mergeTwoLists(Node list1, Node list2) {
        Node temp1 = list1, temp2 = list2;
        CustomList list = new CustomList();
        while(temp1.next != null && temp2.next != null){
            if( temp1.value < temp2.value ) {
                list.insertLast(temp1.value);
                temp1 = temp1.next;
            }else{
                list.insertLast(temp2.value);
                temp2 = temp2.next;
            }
        }

        while(temp1 != null){
            list.insertLast(temp1.value);
            temp1 = temp1.next;
        }
        while(temp2 != null){
            list.insertLast(temp2.value);
            temp2 = temp2.next;
        }
        return list;
    }


    public void reverse(){
        Node prev = null;
        Node curr = head;
        Node next = curr.next;

        while(curr != null ){
            curr.next = prev;
            prev = curr;
            curr = next;
            if(next != null) {
                next = next.next;
            }
        }
        head = prev;
    }
}
