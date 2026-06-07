public class ArrayQueue {
    private int[] arr;
    private int front, rear, size, capacity;
    public ArrayQueue(int capacity){
        this.capacity=capacity;
        this.arr=new int[capacity];
        this.front=0;
        this.size=0;
        this.rear=-1; //initially empty
    }

    // Check if queue is full
    public boolean isFull() {
        return size == capacity;
    }

    // Check if queue is empty
    public boolean isEmpty() {
        return size == 0;
    }

    //add element to the rear
    public void enqueue(int data){
        if(isEmpty()){
            System.out.println("Queue is empty");
            return;
        }
        rear = (rear + 1) % capacity; // Wrap around logic
        arr[rear] = data;
        size++;
    }

    //remove element from front
    public int dequeue(){
        if (isEmpty()) {
            System.out.println("Queue is empty!");
            return -1;
        }
        int item = arr[front];
        front = (front + 1) % capacity; // Wrap around logic
        size--;
        return item;

    }
    public int peek() {
        if (isEmpty()) return -1;
        return arr[front];
    }
}
