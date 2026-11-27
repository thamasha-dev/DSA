/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */


public class CircularDoublyLinkedList {

    class Node {
        int data;
        Node next;
        Node previous;

        Node(int value) {
            data = value;
        }
    }

    Node head = null;
    Node tail = null;

    // Add a node at the end
    public void insert(int value) {

        Node newNode = new Node(value);

        if (head == null) {
            head = newNode;
            tail = newNode;

            head.next = head;
            head.previous = head;
        } else {
            newNode.previous = tail;
            newNode.next = head;

            tail.next = newNode;
            head.previous = newNode;

            tail = newNode;
        }
    }

    // Add a node at the beginning
    public void insertFirst(int value) {

        Node newNode = new Node(value);

        if (head == null) {
            insert(value);
            return;
        }

        newNode.next = head;
        newNode.previous = tail;

        head.previous = newNode;
        tail.next = newNode;

        head = newNode;
    }

    // Delete a node by value
    public void delete(int value) {

        if (head == null) {
            System.out.println("List is empty");
            return;
        }

        Node current = head;

        do {
            if (current.data == value) {

                if (head == tail) {
                    head = null;
                    tail = null;
                } else {
                    current.previous.next = current.next;
                    current.next.previous = current.previous;

                    if (current == head) {
                        head = current.next;
                    }

                    if (current == tail) {
                        tail = current.previous;
                    }
                }

                return;
            }

            current = current.next;

        } while (current != head);

        System.out.println("Value not found");
    }

    // Display from head to tail
    public void displayForward() {

        if (head == null) {
            System.out.println("List is empty");
            return;
        }

        Node current = head;

        System.out.print("Forward: ");

        do {
            System.out.print(current.data + " ");
            current = current.next;
        } while (current != head);

        System.out.println();
    }

    // Display from tail to head
    public void displayBackward() {

        if (tail == null) {
            System.out.println("List is empty");
            return;
        }

        Node current = tail;

        System.out.print("Backward: ");

        do {
            System.out.print(current.data + " ");
            current = current.previous;
        } while (current != tail);

        System.out.println();
    }

    public static void main(String[] args) {

        CircularDoublyLinkedList list =
                new CircularDoublyLinkedList();

        list.insert(10);
        list.insert(20);
        list.insert(30);

        list.displayForward();

        list.insertFirst(5);
        list.displayForward();

        list.displayBackward();

        list.delete(20);
        list.displayForward();
    }
}
