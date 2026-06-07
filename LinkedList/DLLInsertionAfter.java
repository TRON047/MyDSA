public class DLLInsertionAfter {
    class Node{
        int data;
        Node next;
        Node prev;

        public Node(int data,Node next,Node prev){
            this.data=data;
            this.next=next;
            this.prev=prev;
        }

        public Node(int data){
            this.data=data;
            this.next=null;
            this.prev=null;
        }
    }
    Node head;
    Node tail;

    public void add(int data){
        Node newNode= new Node(data);
        //for new node
        if(head ==null){
            head=newNode;
            tail=newNode;
            return;
        }
        tail.next=newNode;
        newNode.prev=tail;
        tail=newNode;
    }

    public  void display(){
        Node temp=head;
        while(temp !=null){
            System.out.print(temp.data +" ");
            temp=temp.next;
        }
        System.out.println();
    }

    public void insertAfterHead(int data){

        if(head == null){
            add(data);
            return;
        }
        Node front=head.next;
        Node newNode=new Node(data,null,head);
        newNode.next=front;
        newNode.prev=head;
        head.next=newNode;
        if(front != null){
            front.prev=newNode;
        }

    }

    public void insertAfterTail(int data){
        if(head ==null){ //if no element exist
            add(data);
            return;
        }
        if(head.next ==null){
            insertAfterHead(data);
            return;
        }

        Node temp=head;
        while(temp.next !=null){
            temp=temp.next;
        }
        Node newNode=new Node(data);
        newNode.prev=temp;
        temp.next=newNode;

    }

    public void insertAfterKthElement(int k,int data){
        if(k==1){
            if(head!=null){
                insertAfterHead(data);
                return;
            }
            add(data);
            return;
        }

        Node temp =head;
        int count=0;
        while(temp!=null && count<k){
            count++;
            temp=temp.next;
        }
        Node front=temp.next;
        Node newNode=new Node(data,front,temp);

        newNode.prev=temp;
        newNode.next=front;

        temp.next=newNode;
        front.prev=newNode;

    }

    public void insertAfterGivenNode(Node node,int data){
        Node front=node.next;
        Node newNode=new Node(data,front,node);
        newNode.prev=node;
        newNode.next=front;
        node.next=newNode;
        front.prev=newNode;
    }

    public static void main(String[] args) {
        DLLInsertionAfter dl=new DLLInsertionAfter();
        dl.add(10);
        dl.add(20);
        dl.add(30);
        dl.add(40);
        dl.add(50);
        dl.add(60);

        System.out.println("Print all the Linked List Element: ");
        dl.display();


        dl.insertAfterHead(15);
        System.out.println("Insert Element after head :");
        dl.display();

        dl.insertAfterTail(65);
        System.out.println("Insert Element after Tail :");
        dl.display();


        dl.insertAfterKthElement(2,35);
        System.out.println("Insert after K(3)th position element :");
        dl.display();


        dl.insertAfterGivenNode(dl.head.next.next, 21);
        System.out.println("Insert Element After Given Node :");
        dl.display();
    }
}
