
public class DLLDeletion {
    public class Node{
        int data;
        Node next;
        Node previous;

        public Node(int data,Node next,Node previous){
            this.data=data;
            this.next=next;
            this.previous=previous;
        }
        public Node(int data){
            this.data=data;
            this.next=null;
            this.previous=null;
        }
    }
    Node head;
    Node tail;

    public void add(int data){
        Node newNode=new Node(data);

        if(head ==null){
            head=newNode;
            tail=newNode;
            return;
        }
        tail.next=newNode;
        newNode.previous=tail;
        tail=newNode;
    }

    public  void display(){
        Node temp=head;

        while(temp !=null){
            System.out.print(temp.data+" ");
            temp=temp.next;
        }
        System.out.println();
    }

    public void deleteHead(){
        if (head == null)return; //if List is empty
        if (head.next ==null){ //if the List has 1 element
            head=null;
            tail=null;
            return;
        }
        Node temp =head; //store head to a temp variable
        head=head.next; //move old head to new head
        head.previous=null; //new head previous become null as head
        temp.next=null;// Disconnect from new head
    }

    public void deleteTail(){
        if(head==null)return; //if List is empty
        if(tail.previous == null){ //if List has 1 element
            tail=null;
            head=null;
            return;
        }
        Node temp=tail; //store tail in temp value
        tail=tail.previous; //move tail to previous element
        tail.next=null;//so we disconnect new tail from old tail
        temp.previous=null;// then old tail disconnect from new tail
    }

    public void deleteKthElement(int position){
        if(head==null && position <1)return;

        Node kthNode=head;
        int count=0; //standard 1-based indexing
        while (kthNode !=null){
            count++;
            if(count==position)break;
            kthNode=kthNode.next;
        }
        Node prev=kthNode.previous; // we initialize the poistion before element
        Node front=kthNode.next; //we initialize the position after element

        if( prev ==null && front == null){
            return;
        }else if (front ==null){
            deleteHead();
        }else if(prev ==null){
            deleteTail();
        }else {
            prev.next=front; //connect previou to next element
            front.previous=prev; //connect front to previous element
            kthNode.next=null; //disconnecting from front
            kthNode.previous=null; //disconnecting from back
        }


    }


    public void deleteByNode(Node temp){
        Node prev=temp.previous;
        Node front =temp.next;

        //we can't take head as temp as per condition
        if(front==null){ //what if temp is at tail
            prev.next=null;
            temp.previous=null;
            return;
        }

        prev.next=front;
        front.previous=prev;
        temp.next=temp.previous=null;

    }

    public static void main(String[] args) {
        DLLDeletion dl =new DLLDeletion();
        dl.add(10);
        dl.add(20);
        dl.add(30);
        dl.add(40);
        dl.add(50);
        dl.add(60);

        System.out.println("Print all the Element");
        dl.display();

        dl.deleteHead();
        System.out.println("Delete Head element");
        dl.display();

        dl.deleteTail();
        System.out.println("Delete Tail ELement");
        dl.display();

        dl.deleteKthElement(4);
        System.out.println("Delete 4th element");
        dl.display();

        dl.deleteByNode(dl.head.next);
        System.out.println("Delete Element next to head");
        dl.display();
    }
}
