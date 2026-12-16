class Solution {
    public String reverseParentheses(String s) {
        Stack<String>st=new Stack<>();
        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            if(ch!=')'){
                st.push(ch+"");
            }
            else{
                 StringBuilder sb=new StringBuilder();
                while(!st.peek().equals("(")){
                    sb.append(st.pop());
                }
                st.pop();
                sb.reverse();
                st.push(sb.toString());
            }
            
        }
        StringBuilder ans=new StringBuilder();
        while(!st.isEmpty()){
            ans.append(st.pop());
        }
        
        return ans.reverse().toString();
    }
}