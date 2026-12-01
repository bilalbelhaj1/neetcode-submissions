class Solution {
    public boolean isValid(String s) {
        Stack<Character> brackets = new Stack<>();
        for (char c : s.toCharArray()) {
            if ("({[".contains(c+"")) {
                brackets.push(c);
            } else {
                if (brackets.isEmpty()) {
                    return false;
                }
                char bracket = brackets.pop();
                if ((c == ')' && bracket != '(') || (c == ']' && bracket != '[') || (c == '}' && bracket != '{')) {
                    return false;
                }
            }
        }
        return brackets.isEmpty();
    }
}
