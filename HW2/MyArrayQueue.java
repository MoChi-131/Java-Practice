public class MyArrayQueue implements Queue{

    int front, rear;
    Object[ ] queue;    


    public MyArrayQueue(int initialCapacity){
        if (initialCapacity < 1)
            throw new IllegalArgumentException
            ("initialCapacity must be >= 1");
            queue = new Object [initialCapacity + 1];
            front = rear = 0;
    }

    public MyArrayQueue(){
        this(10);
    }

    public boolean isEmpty(){
        return front == rear;
    }
    /** @ return front element of queue
    * @ return null if queue is empty
    */
    public Object peek(){
        if (isEmpty())
            return null;
        else
            return queue[(front+1) % queue.length];
    }
    
    public void enqueue(Object theObject){
        if ((rear+1)%queue.length ==front){
            Object[ ] newQueue = new Object[queue.length*2];
            System.arraycopy(queue, 0, newQueue, 0, queue.length);
            front = 0;
            rear = queue.length + 1;
            queue = newQueue;
        }
        rear = (rear+1)%queue.length;
        queue[rear] = theObject;
    }

    public Object dequeue(){
        if (isEmpty())
            return null;

        front = (front + 1) % queue.length;
        Object frontObject = queue[front];
        queue[front] = null;

        return frontObject;    
    }

    public Object getFrontElement(){
        if (isEmpty())
            return null;
        else
            return queue[front+1];
    }

    public Object getRearElement(){
        if (isEmpty())
            return null;
        else
            return queue[rear];
    }

    public static void main(String[] args) {
        Queue myQueue = new MyArrayQueue(5);

        myQueue.enqueue("apple");
        myQueue.enqueue("banana");
        myQueue.enqueue("cherry");

        System.out.println("Front element of the queue: " + myQueue.peek());

        System.out.println("Dequeuing elements:");
        System.out.println(myQueue.dequeue());
        System.out.println(myQueue.dequeue());

        myQueue.enqueue("orange");
        myQueue.enqueue("grape");
        myQueue.enqueue("kiwi");

        System.out.println("Front element of the queue: " + myQueue.peek());
        System.out.println("Rear element of the queue: " + ((MyArrayQueue) myQueue).getRearElement());

        System.out.println("Dequeuing all elements:");
        while(!myQueue.isEmpty()){
            System.out.println(myQueue.dequeue());
        }
    }
}
