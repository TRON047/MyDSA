public class DoublyLinkedList {
    public class Node{
        int data;
        Node previous;
        Node next;
        public Node(int data){
            this.data=data;
            this.previous=null;
            this.next=null;
        }
    }
    Node head;
    Node tail;


    public void  add(int data){
        Node newNode=new Node(data);

        if(head == null){
            head =newNode;
            tail=newNode;
            return;
        }
        tail.next=newNode;
        newNode.previous=tail;
        tail=newNode;
    }

    public void displayForward(){
        Node temp=head;
        while (temp != null){
            System.out.println(temp.data);
            temp=temp.next;
        }
    }
    public  void  displayBackward(){
        Node temp=tail;
        while (temp != null){
            System.out.println(temp.data);
            temp=temp.previous;
        }
    }

    public void removeHead(Node head){
        Node temp=head;
    }
}
