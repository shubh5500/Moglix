import java.util.Stack;

public class Moglix_Test {
    public static void main(String[] args) {

        // String s = ")()())";
         //String s1 = "(()";
         String s = "";

        

        Stack<Integer> stack = new Stack<>();
        stack.push(-1);

        int max = 0;

        for (int i = 0; i < s.length(); i++) {

            if (s.charAt(i) == '(') {
                stack.push(i);
            } 
            else {
                stack.pop();

                if (stack.isEmpty()) {
                    stack.push(i);
                } 
                else {
                    max = Math.max(max, i - stack.peek());
                }
            }
        }

        System.out.println("Longest valid parentheses length: " + max);
    }
}
