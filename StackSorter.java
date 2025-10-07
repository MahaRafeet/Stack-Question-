import java.util.Stack;

class StackSorter {
    public static void main(String[] args) {
        Stack<Integer>stack=new Stack<>();
        stack.push(10);
        stack.push(5);
        stack.push(15);
        System.out.println(sortStack(stack));
    }
    public static Stack<Integer> sortStack(Stack<Integer> stack) {
        Stack<Integer>sortedStack=new Stack<>();
        while (!stack.isEmpty()){
            int element=stack.pop();
            while (!sortedStack.isEmpty() && sortedStack.peek()>element){
                stack.push(sortedStack.pop());

            }

            sortedStack.push(element);

        }

        while (!sortedStack.isEmpty()){
            stack.push(sortedStack.pop());
        }
        return stack;


    }
}