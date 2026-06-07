public class StackArray {
    int[] arr;
    int top;
    int capacity;

    public StackArray(int size){
        arr =new int[size];
        top=-1;
        capacity=size;
    }

    public void push(int data){
        if(top ==(capacity-1)){
            System.out.println("Stack is full");
            return;
        }
        top++;
        arr[top]=data;
    }

    public int pop(){
        if(top == -1){
            System.out.println("Stack is empty");
            return -1;
        }
        int value=arr[top];
        top--;
        return value;
    }

    public int peek(){
        if(top ==-1){
            System.out.println("Stack is empty");
            return -1;
        }
        return arr[top];
    }
    public void traverse(){
        if(top ==-1){
            System.out.println("Stack is empty");
        }
        for (int i=top;i>=0;i--){
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }

    static void main() {
        StackArray st= new StackArray(6);
        st.push(10);
        st.push(20);
        st.push(30);
        st.push(40);
        st.push(50);
        st.push(60);
        st.push(70);
        st.traverse();

        System.out.println(st.pop());
        st.traverse();
        System.out.println(st.peek());

    }
}