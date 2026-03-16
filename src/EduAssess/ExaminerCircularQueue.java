package EduAssess;

class ExaminerCircularQueue {
    String[] examiners;
    int front = -1, rear = -1, size;

    ExaminerCircularQueue(int size) {
        this.size = size;
        examiners = new String[size];
    }

    void enqueue(String name) {
        if ((rear + 1) % size == front) {
            System.out.println("Queue Full");
            return;
        }
        if (front == -1) front = 0;
        rear = (rear + 1) % size;
        examiners[rear] = name;
    }

    String dequeue() {
        if (front == -1) return null;
        String temp = examiners[front];
        if (front == rear) {
            front = rear = -1;
        } else {
            front = (front + 1) % size;
        }
        return temp;
    }
}