class Node{
    int data;
    Node previous;
    Node next;

    public Node(int data,Node next,Node previous){
        this.data=data;
        this.next=next;
        this.previous=previous;
    }
    public Node(int data){
        this.data=data;
        this.previous=null;
        this.next=null;
    }

}


public class DLLfromArray {
    public static Node covertArrayToDLL(int[] arr){
        //if no array
        if(arr == null && arr.length ==0) return null;

        Node head=new Node(arr[0]);
        Node current=head;

        for(int i=1;i<arr.length;i++){
            Node newNode=new Node(arr[i]);

            // Link current node's next to the new node
            current.next=newNode;

            // Link new node's prev to the current node
            newNode.previous=current;

            // Move the current pointer to the new node
            current=newNode;

        }

        return head;
    }

    public static void display(Node head){
        while (head !=null){
            System.out.print(head.data +" ");
            head=head.next;
        }
    }

    public static void main(String[] args) {
        int[] arr= {1,2,3,4,5,6};
        Node head=covertArrayToDLL(arr);
        display(head);
    }

}
