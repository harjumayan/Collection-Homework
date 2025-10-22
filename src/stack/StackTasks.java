package stack;
import java.util.*;


public class StackTasks {
    static boolean isBalanced(String s) {
        Stack<Character> stack = new Stack<>();
        for (char ch : s.toCharArray()) {
            if ("([{".indexOf(ch) != -1){
                stack.push(ch);
            }
            else {
                if (stack.isEmpty()){
                    return false;
                }
                char open = stack.pop();
                if ( !( (open == '(' && ch == ')') || (open == '{' && ch == '}') || (open == '[' && ch == ']') ) ){
                    return false;
                }
            }
        }
        return stack.isEmpty();
    }

    public static void main(String[] args) {
        Stack<Character> stack = new Stack<>();
        String str = "{[()]}";
        System.out.println("Balanced: " + isBalanced(str));

        String word = "hello";
        for (char ch : word.toCharArray()){
            stack.push(ch);
        }
        StringBuilder reversed = new StringBuilder();
        while (!stack.isEmpty()){
            reversed.append(stack.pop());
        }
        System.out.println("Reversed string: " + reversed);
    }
}
