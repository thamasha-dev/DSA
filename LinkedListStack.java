/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */


public class LinkedListStack {

    class Node {
        int data;
        Node next;

        Node(int value) {
            data = value;
            next = null;
        }
    }

    Node top = null;

    // Insert an element
    public void push(int value) {

        Node newNode = new Node(value);

        newNode.next = top;
        top = newNode;

        System.out.println(value + " pushed");
    }

    // Remove the top element
    public int pop() {

        if (top == null) {
            throw new IllegalStateException("Stack is empty");
        }

        int removed = top.data;
        top = top.next;

        return removed;
    }

    // View the top element
    public int peek() {

        if (top == null) {
            throw new IllegalStateException("Stack is empty");
        }

        return top.data;
    }

    // Display stack elements
    public void display() {

        if (top == null) {
            System.out.println("Stack is empty");
            return;
        }

        Node current = top;

        System.out.print("Stack: ");

        while (current != null) {
            System.out.print(current.data + " ");
            current = current.next;
        }

        System.out.println();
    }

    public static void main(String[] args) {

        LinkedListStack stack = new LinkedListStack();

        stack.push(10);
        stack.push(20);
        stack.push(30);

        stack.display();

        System.out.println("Top element: " + stack.peek());

        System.out.println("Removed: " + stack.pop());

        stack.display();
    }
}
