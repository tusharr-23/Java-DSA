package StackClass;

import java.util.ArrayList;

public class StackB {

    // static class Node {
    //     int data;
    //     Node next;

    //     Node(int data) {
    //         this.data = data;
    //         this.next = null;
    //     }
    // }

    static class Stack {
    //     //Implementation of Stack using LinkedList
    //     static Node head = null;

    //     //Is Empty
    //     public static boolean isEmpty() {
    //         return head == null;
    //     }
    //     //Push
    //     public static void push(int data) {
    //         Node newNode = new Node(data);
    //         if(isEmpty()) {
    //             head = newNode;
    //             return;
    //         }
    //         newNode.next = head;
    //         head = newNode;
    //     }
    //     //Pop
    //     public static int pop() {
    //         if(isEmpty()) {
    //             return -1;
    //         }
    //         int top = head.data;
    //         head = head.next;
    //         return top;
    //     }
    //     //Peek
    //     public static int peek() {
    //         if(isEmpty()) {
    //             return -1;
    //         }
    //         return head.data;
    //     }


    //----------------------------------------------------------------------------------------------------------------//    
        //Implementation of Stack using ArrayList
        static ArrayList<Integer> list = new ArrayList<>();
        //Is Empty
        public static boolean isEmpty() {
            return list.size() == 0;
        }
        //Push
        public static void push(int data) {
            list.add(data);
        }
        //Pop
        public static int pop() {
            if(isEmpty()) {
                return -1;
            }
            int top = list.get(list.size() - 1);
            list.remove(list.size() - 1);
            return top;
        }
        //Peek
        public static int peek() {
            if(isEmpty()) {
                return -1;
            }
            return list.get(list.size() - 1);
        }
    }

    public static void main(String[] args) {
        // Stack s = new Stack();

        // s.push(1);
        // s.push(2);
        // s.push(3);

        // while(!s.isEmpty()){
        //     System.out.println(s.peek());
        //     s.pop();
        // }
    }
}