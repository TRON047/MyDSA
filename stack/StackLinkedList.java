public class StackLinkedList {
    class Node{
        int data;
        Node next;

        public Node(int data){
            this.data=data;
            this.next=null;
        }

    }
    Node top;
    public void push(int data){
        Node newNode=new Node(data);
        newNode.next=top;
        top =newNode;
    }

    public void traverse(){
        if(top ==null){
            System.out.println("Stack is empty");
            return;
        }
        Node temp =top;
        while(temp !=null){
            System.out.print(temp.data+" ");
            temp=temp.next;
        }
        System.out.println();
    }
    public int pop(){
        if (top == null){
            System.out.println("Stack is empty");
            return -1;
        }
        int value = top.data;
        top=top.next;
        return value;
    }
    public int peek(){
        if(top == null){
            System.out.println("Stack is empty");
            return -1;
        }

        return top.data;
    }

    static void main() {
        StackLinkedList stl= new StackLinkedList();
        stl.traverse();
        stl.pop();
        stl.peek();

        stl.push(10);
        stl.push(20);
        stl.push(30);
        stl.push(40);
        stl.push(50);
        stl.traverse();
        System.out.println("Remove top Element"+stl.pop());
        stl.traverse();

        System.out.println(stl.peek());
    }
}
