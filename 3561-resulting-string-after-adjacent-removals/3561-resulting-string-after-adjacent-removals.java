class Solution {
    public String resultingString(String s) {
        Stack<Integer>st=new Stack<>();
        for(int i=0;i<s.length();i++){
            int top= (int)s.charAt(i);
            if(!st.isEmpty()&&(Math.abs(st.peek()-top)==1||Math.abs(st.peek()-top)==25)){
                st.pop();
            }
            else{
                st.push(top);
            }
            
        }
        StringBuilder ans = new StringBuilder();

        while(!st.isEmpty()) {
            ans.append((char)(int)st.pop());
        }

        return ans.reverse().toString();
    }
}