import java.util.Stack;

public class BottomElement {
    public static void main(String[] args) {
        Stack<Integer>stack=new Stack<>();
        stack.push(12);
        stack.push(13);
        stack.push(14);
        System.out.println(getBottomElement(stack));
        System.out.println(stack);

    }


    public static int getBottomElement(Stack<Integer> stack){
        Stack<Integer>tempStack=new Stack<>();
        while(!stack.isEmpty()){
            tempStack.push(stack.pop());
        }

        //last element
        int lastElement=tempStack.peek();


        while (!tempStack.isEmpty()){
            stack.push(tempStack.pop());

        }
        return lastElement;

    }
}
