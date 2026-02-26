package application;

import util.StackIntf;
import util.DequeStack;

public class BracketParser implements BracketParserIntf
{
    @Override
    public boolean checkBrackets(String text)
    {
        if (text == null) {
            return false;
        }

        StackIntf<Character> stack = new DequeStack<>();

        for (int i = 0; i < text.length(); i++) {
            char c = text.charAt(i);

            if (c == '(' || c == '[' || c == '{' || c == '<') {
                stack.push(c);
            } else if (c == ')' || c == ']' || c == '}' || c == '>') {
                Character open = stack.pop();
                if (open == null) {
                    return false;
                }
                if (!isMatchingPair(open, c)) {
                    return false;
                }
            }
        }

        return stack.isEmpty();
    }

    private boolean isMatchingPair(char open, char close) {
        return (open == '(' && close == ')')
                || (open == '[' && close == ']')
                || (open == '{' && close == '}')
                || (open == '<' && close == '>');
    }
}
