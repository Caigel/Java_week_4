import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;
import java.util.Stack;

public class CheckGroupingSymbols {
    public static void main(String[] args) {
        if (args.length != 1) {
            System.out.println("Usage: java CheckGroupingSymbols <filename>");
            return;
        }

        String filename = args[0];
        try {
            Scanner fileScanner = new Scanner(new File(filename));
            Stack<Character> stack = new Stack<>();
            boolean isCorrect = true;
            boolean inString = false;
            boolean inChar = false;
            boolean inComment = false;

            while (fileScanner.hasNextLine() && isCorrect) {
                String line = fileScanner.nextLine();
                for (int i = 0; i < line.length(); i++) {
                    char ch = line.charAt(i);

                    // Handle comment start
                    if (!inString && !inChar) {
                        if (!inComment && i + 1 < line.length()) {
                            if (line.charAt(i) == '/' && line.charAt(i + 1) == '/') {
                                break; // skip rest of line (single-line comment)
                            } else if (line.charAt(i) == '/' && line.charAt(i + 1) == '*') {
                                inComment = true;
                                i++; // skip '*'
                                continue;
                            }
                        } else if (inComment && i + 1 < line.length() &&
                                   line.charAt(i) == '*' && line.charAt(i + 1) == '/') {
                            inComment = false;
                            i++; // skip '/'
                            continue;
                        }
                    }

                    if (inComment) continue;

                    // Handle string literals
                    if (!inChar && ch == '"') {
                        inString = !inString;
                        continue;
                    }

                    // Handle character literals
                    if (!inString && ch == '\'') {
                        inChar = !inChar;
                        continue;
                    }

                    if (inString || inChar) continue;

                    // Check grouping symbols
                    if (ch == '(' || ch == '{' || ch == '[') {
                        stack.push(ch);
                    } else if (ch == ')' || ch == '}' || ch == ']') {
                        if (stack.isEmpty()) {
                            isCorrect = false;
                            break;
                        }
                        char last = stack.pop();
                        if (!matches(last, ch)) {
                            isCorrect = false;
                            break;
                        }
                    }
                }
            }

            if (!stack.isEmpty()) isCorrect = false;

            if (isCorrect) {
                System.out.println("The grouping symbols are correctly paired.");
            } else {
                System.out.println("The grouping symbols are NOT correctly paired.");
            }

            fileScanner.close();
        } catch (FileNotFoundException e) {
            System.out.println("File not found: " + filename);
        }
    }

    private static boolean matches(char open, char close) {
        return (open == '(' && close == ')') ||
               (open == '{' && close == '}') ||
               (open == '[' && close == ']');
    }
}
