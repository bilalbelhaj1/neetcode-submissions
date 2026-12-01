class Solution {
    public int calPoints(String[] operations) {
        Stack<Integer> stack = new Stack<>();
        int res = 0;
        for (String op: operations) {
            if ("+DC".contains(op)) {
                if (op.equals("+")) {
                    int i = stack.pop();
                    int j = stack.peek();
                    stack.push(i);
                    stack.push(i+j);
                    res += i+j;
                }
                if (op.equals("C")) {
                    res -= stack.peek();
                    stack.pop();
                }
                if (op.equals("D")) {
                    int k = stack.peek();
                    k *= 2;
                    res += k;
                    stack.push(k);
                }
            } else {
                stack.push(Integer.parseInt(op));
                res += stack.peek();
            }
        }
        return res;
    }
}