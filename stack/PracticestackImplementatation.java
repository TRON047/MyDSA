public class PracticestackImplementatation {
    class Node{
        int data;
        Node next;
        public Node(int data){
            this.data=data;
            this.next=null;
        }
        public Node(int data,Node next){
            this.data=data;
            this.next=next;
        }
    }
    Node top;
    public void push(int value){
        Node newNode=new Node(value);
        newNode.next=top;
        top=newNode;
    }

    public int pop(){
        if(top == null){
            //control the exception here without going further;
            System.out.println("Stack in Empty");
            return -1;
        }
        int value=top.data;
        top=top.next;
        return value;
    }
    public void traverse(){
        if(top ==null){
            System.out.println("Stack is empty");
            return;
        }
        Node temp=top;
        while(top !=null){
            System.out.print(top.data+" ");
            top=top.next;
        }
        System.out.println();
    }

    static void main() {
        PracticestackImplementatation pl =new PracticestackImplementatation();
        pl.push(10);
        pl.push(20);
        pl.push(30);
        pl.push(40);
        pl.push(50);

        System.out.println("Print all Stack ELement");
        pl.traverse();

        System.out.println(pl.pop());
        System.out.println("AFter removing the top element");
        pl.traverse();
    }
}
