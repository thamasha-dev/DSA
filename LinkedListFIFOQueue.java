/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */


public class LinkedListFIFOQueue {

    class Node {
        int data;
        Node next;

        Node(int value) {
            data = value;
            next = null;
        }
    }

    Node front = null;
    Node rear = null;

    // Add an element to the queue
    public void enqueue(int value) {

        Node newNode = new Node(value);

        if (rear == null) {
            front = newNode;
            rear = newNode;
        } else {
            rear.next = newNode;
            rear = newNode;
        }

        System.out.println(value + " added");
    }

    // Remove the front element
    public int dequeue() {

        if (front == null) {
            throw new IllegalStateException("Queue is empty");
        }

        int removed = front.data;

        front = front.next;

        if (front == null) {
            rear = null;
        }

        return removed;
    }

    // View the first element
    public int peek() {

        if (front == null) {
            throw new IllegalStateException("Queue is empty");
        }

        return front.data;
    }

    // Display the queue
    public void display() {

        if (front == null) {
            System.out.println("Queue is empty");
            return;
        }

        Node current = front;

        System.out.print("Queue: ");

        while (current != null) {
            System.out.print(current.data + " ");
            current = current.next;
        }

        System.out.println();
    }

    public static void main(String[] args) {

        LinkedListFIFOQueue queue =
                new LinkedListFIFOQueue();

        queue.enqueue(10);
        queue.enqueue(20);
        queue.enqueue(30);

        queue.display();

        System.out.println("First element: " + queue.peek());

        System.out.println("Removed: " + queue.dequeue());

        queue.display();
    }
}
