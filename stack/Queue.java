public class Queue {

    class Node{
        int data;
        Node next;
        public Node(int data){
            this.data=data;
            this.next=null;
        }
    }
    Node head;
    Node tail;
    Queue(){
        head=tail=null;
    }
    public void push(int data){//insert data at tail of the linked list
        Node newNode=new Node(data);
        if(isEmpty()){
            head=newNode;
            tail=newNode;
            return;
        }
        tail.next=newNode;
        tail=newNode;
    }
    public void pop(){
        if(isEmpty()){
            System.out.println("List is empty");
            return;
        }
        Node temp=head;
        head=head.next;

    }
    public int front(){
        if(isEmpty()){
            System.out.println("List is empty");
            return -1;
        }
        return head.data;
    }

    boolean isEmpty(){
        return head==null;
    }

    public void traverse(){
        Node temp=head;
        while(temp!=null){
            System.out.print(temp.data+" ");
            temp=temp.next;
        }
        System.out.println();
    }


    static void main() {
        Queue qu =new Queue();
        qu.isEmpty();
        qu.push(10);
        qu.push(20);
        qu.push(30);
        qu.push(40);
        qu .push(50);

        System.out.println(qu.front());
        qu.pop();
        System.out.println("pop the element :");
        qu.traverse();
    }
}
