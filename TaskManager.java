import java.util.Stack;

class TaskManager {
    public static void main(String[] args) {
        Stack<String>tasks=new Stack<>();
        tasks.push("Task A");
        tasks.push("Task B");
        tasks.push("Task C");
        System.out.println(getTaskSequence(tasks));
    }
    public static String getTaskSequence(Stack<String> tasks) {
        if (tasks.isEmpty()) {
            return "";
        }

        Stack<String> reversedStack = new Stack<>();
        //  move all elements from 'tasks' to 'reversedStack'.
        while (!tasks.isEmpty()){
            reversedStack.push(tasks.pop());
        }
        // This will leave 'tasks' empty.

        StringBuilder sequence = new StringBuilder();
        // pop from 'reversedStack' to build the string.
        while (!reversedStack.isEmpty()){
            String task=reversedStack.pop();
            sequence.append(task);

             if(!reversedStack.isEmpty()){
                 sequence.append("->");
             }
            tasks.push(task);

        }

        return sequence.toString();
    }
}