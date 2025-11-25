import java.io.*;
import java.util.*;

public class MatchGroupingSymbols {
    public static void main(String[] args) {
        if (args.length < 1) {
            System.out.println("Usage: java MatchGroupingSymbols <filename>");
            return;
        }

        String filename = args[0];
        try {
            if (checkSymbols(filename)) {
                System.out.println("All grouping symbols are correctly matched.");
            } else {
                System.out.println("Grouping symbols are NOT matched correctly.");
            }
        } catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
        }
    }

    public static boolean checkSymbols(String filename) throws IOException {
        Stack<Character> stack = new Stack<>();
        BufferedReader reader = new BufferedReader(new FileReader(filename));
        String line;

        while ((line = reader.readLine()) != null) {
            for (char ch : line.toCharArray()) {
                if (ch == '(' || ch == '{' || ch == '[') {
                    stack.push(ch);
                } else if (ch == ')' || ch == '}' || ch == ']') {
                    if (stack.isEmpty()) {
                        reader.close();
                        return false;
                    }

                    char open = stack.pop();
                    if (!isMatchingPair(open, ch)) {
                        reader.close();
                        return false; 
                }
            }
        }

        reader.close();
        return stack.isEmpty();
    }

    public static boolean isMatchingPair(char open, char close) {
        return (open == '(' && close == ')') ||
               (open == '{' && close == '}') ||
               (open == '[' && close == ']');
    }
}
