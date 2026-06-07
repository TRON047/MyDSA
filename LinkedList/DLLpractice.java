public class DLLpractice {
    public static void main(String[] args) {
        DoublyLinkedList dl=new DoublyLinkedList();

        dl.add(10);
        dl.add(20);
        dl.add(30);
        dl.add(40);
        dl.add(50);
        dl.add(60);
        dl.displayForward();
        System.out.println();
        dl.displayBackward();
    }
}
