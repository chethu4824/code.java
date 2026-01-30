import java.util.Scanner;
import java.util.Stack;

public class StackApplication {

    static Stack<Integer> stack = new Stack<>();
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        int choice;

        do {
            System.out.println("\n1 Push");
            System.out.println("2 Pop");
            System.out.println("3 Peek");
            System.out.println("4 Display");
            System.out.println("5 Reverse Stack");
            System.out.println("6 Exit");
            System.out.print("Enter choice: ");

            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    pushElement();
                    break;
                case 2:
                    popElement();
                    break;
                case 3:
                    peekElement();
                    break;
                case 4:
                    displayStack();
                    break;
                case 5:
                    reverseStack();
                    break;
                case 6:
                    System.out.println("Program ended");
                    break;
                default:
                    System.out.println("Invalid choice");
            }
        } while (choice != 6);
    }

    static void pushElement() {
        System.out.print("Enter number: ");
        int num = sc.nextInt();
        stack.push(num);
        System.out.println(num + " pushed");
    }

    static void popElement() {
        if (stack.isEmpty()) {
            System.out.println("Stack is empty");
        } else {
            System.out.println(stack.pop() + " popped");
        }
    }

    static void peekElement() {
        if (stack.isEmpty()) {
            System.out.println("Stack is empty");
        } else {
            System.out.println("Top element: " + stack.peek());
        }
    }

    static void displayStack() {
        if (stack.isEmpty()) {
            System.out.println("Stack is empty");
        } else {
            System.out.println(stack);
        }
    }

    static void reverseStack() {
        Stack<Integer> temp = new Stack<>();

        while (!stack.isEmpty()) {
            temp.push(stack.pop());
        }

        stack = temp;
        System.out.println("Stack reversed");
    }
}
