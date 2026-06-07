public class SinglyLinkedList {
    class Node
    {  //inner class
        int data; ///integer type data
        Node next; /// node or reference

        Node(int data){
            this.data=data;
            next=null;
        }

    }

    Node head;
    Node tail;

    public void addLast(int data) //we add data here
    {
        Node newNode =new Node(data);
        if(head == null){
            head =newNode;
            tail =newNode;
            return;
        }
        tail.next=newNode;
        tail=newNode;
    }

    public  void display(){
         Node tempNode =head;
         while (tempNode != null){
             System.out.println(tempNode.data);
             tempNode =tempNode.next;
         }
    }

    public void removeLast(){
        Node tempNode =head;
        while(tempNode.next !=tail){
            tempNode=tempNode.next;
        }
        tempNode.next =null; //make last node cut
        tail=tempNode;  //store the previous node as last node
    }

    public void removeByValue(int key){
        Node tempNode =head,prev =null;

        if(tempNode !=null && tempNode.data == key){
            //if key value pointing to the head then just pointing head to next
            head =tempNode.next;
            return;
        }

        while (tempNode != null && tempNode.data != key){ ///traverse and value increment
            prev=tempNode;
            tempNode =tempNode.next;
        }
        if(tempNode == null){ //check for null value
            return;
        }
        prev.next =tempNode.next;
    }
    public void removeHead(Node Head){
        while (head == null){
            head=head.next;
            return;
        }
    }

    public Node insertatK(Node head,int input ,int position){
        if(position<1){
            return head;
        }
        //head will change if position=1
        if(position ==1){
            Node newNode= new Node(input);
            newNode.next=head;
            return  newNode;
        }

        Node current=head;
        //trversing data upto pos-1 or just before node you insert
        while (current != null && current.data==position-1){
            current =current.next;
        }

        //if position grater than node
        if(current ==null){
            return head;
        }
        Node newNode =new Node(input);
        newNode.next=current.next;
        current.next=newNode;

        return head;
    }
}
