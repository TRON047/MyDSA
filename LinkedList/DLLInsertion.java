public class DLLInsertion {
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

    public void insertBeforeHead(int value){
        // Edge case: If the list is completely empty, inserting at the head
        // is the same as just adding a normal node.
        if (head == null) {
            add(value);
            return;
        }

        Node newHead = new Node(value, head, null);
        head.previous = newHead; // Link old head backwards
        head = newHead;

    }

    public void insertBeforetail(int value){
        // Edge case: Empty list
        if (head == null) {
            add(value);
            return;
        }

        //if it has one element tail become head and this is similar to add before head
        if(head.next == null){
            insertBeforeHead(value);
            return;
        }

        //traverse until you get tail
        Node temp=head;
        while(temp.next !=null){
            temp=temp.next;
        }

        Node prev=temp.previous;
        Node newNode=new Node(value,temp,prev);
        prev.next=newNode;
        temp.previous=newNode;

    }

    public void insertBeforeKthElement(int vaule,int position){

        if(position ==1){
            insertBeforeHead(vaule);
        }

        Node temp=head;
        int count=0;
        while (temp !=null){
            count++;
            if(count == position) break;
            temp=temp.next;
        }
        Node prev =temp.previous;

        Node newNode=new Node(vaule,temp,prev);
        prev.next=newNode;
        temp.previous=newNode;

    }

    public void insertBeofreGivenNode(int value,Node node){
        //Condition: this head cannot be the given
        Node prev=node.previous;
        Node newNode=new Node(value,node,prev);
        prev.next=newNode;
        node.previous=newNode;

    }

    public static void main(String[] args) {
        DLLInsertion dl=new DLLInsertion();
        dl.add(2);
        dl.add(3);
        dl.add(4);
        dl.add(5);
        dl.add(6);

        System.out.print("Display all the element : ");
        dl.display();

        dl.insertBeforeHead(13);

        dl.display();

        dl.insertBeforetail(17);
        System.out.println("Insert element at the end");
        dl.display();

        dl.insertBeforeKthElement(21,4);
        System.out.println("Insert element at kth position :");
        dl.display();

        dl.insertBeofreGivenNode(52, dl.head.next.next);
        System.out.println("Insert element before given Node");
        dl.display();

    }
}
