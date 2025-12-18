public class DoublyLinkedListImpl {

    public static void main(String[] args) {
        DoublyLinkedList list = new DoublyLinkedList();
        list.insertFirst(10);
        list.insertFirst(20);
        list.insertLast(50);
        list.insertLast(100);
        list.insertFirst(90);
        list.deleteFirst();
        list.deleteLast();
        list.printList();
        list.deleteFirst();
        list.deleteLast();
        list.printList();
//        list.deleteFirst();
        list.deleteLast();
        list.printList();

    }
}
