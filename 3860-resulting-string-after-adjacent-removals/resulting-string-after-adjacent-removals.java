class Solution {
    public String resultingString(String s) {
        StringBuilder sb = new StringBuilder();
        Stack<Character> st = new Stack<>();

        for (int i = 0; i < s.length(); i++) {
            if (!st.isEmpty() && 
                (st.peek() - 'a' - 1 == s.charAt(i) - 'a' ||
                 st.peek() - 'a' + 1 == s.charAt(i) - 'a' ||
                 (st.peek() == 'a' && s.charAt(i) == 'z') ||
                 (st.peek() == 'z' && s.charAt(i) == 'a'))) {
                st.pop();
            } else {
                st.push(s.charAt(i));
            }
        }

        while (!st.isEmpty()) {
            sb.append(st.pop());
        }

        return sb.reverse().toString();
    }
}