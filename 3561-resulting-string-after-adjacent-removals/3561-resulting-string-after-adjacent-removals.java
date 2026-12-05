class Solution {
    public String resultingString(String s) {
        Stack<Character> st = new Stack<>();
        for(Character c : s.toCharArray()){
            if(st.isEmpty()){
                st.push(c);
                continue;
            }
            int now = st.peek();
            boolean res = Math.abs(now - ( (int) (c) ) ) == 1;
            res |= Math.abs(now - ( (int) (c) ) ) == 25;
            if(!res ) {
                st.push(c);
            }
            else {
                st.pop();
            }
        }
        StringBuilder sb = new StringBuilder();
        while(!st.isEmpty()) {
            sb.append(st.pop());
        }
        return sb.reverse().toString();
    }
}