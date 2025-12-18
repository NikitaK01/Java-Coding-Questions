public class CustomListImpl {
    public static void main(String[] args) {
        CustomList list = new CustomList();

        list.insertFirst(10);
        list.insertLast(30);
        list.printList();

//        list.insertFirst(0);
        list.insertLast(20);
        list.printList();

        list.insertAtIndex(3,40);
        list.printList();

        list.insertLastRecursion(100,list.getHead());
        list.insertAtIndexRecursion(2,70, list.getHead());
        list.printList();
        list.deleteFirst();
        list.deleteLast();
        list.printList();

        CustomList list2 = new CustomList();
        list2.insertLast(1);
        list2.insertLast(1);
        list2.insertLast(2);
        list2.insertLast(3);
        list2.insertLast(3);
        list2.printList();
//        list2.deletefun();

        CustomList list3 = new CustomList();
        list3.insertLast(1);
        list3.insertLast(2);
        list3.insertLast(3);
        list3.insertLast(4);
        list3.insertLast(4);
        list3.printList();

        CustomList merge = list2.mergeFun(list2.getHead(),list3.getHead());
        merge.printList();


//        ReverseList list10 = new ReverseList();
        list3.reverse();
        list3.printList();
    }
}
