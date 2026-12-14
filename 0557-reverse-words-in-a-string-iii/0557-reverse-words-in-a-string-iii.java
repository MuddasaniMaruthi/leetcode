class Solution {
    public String reverseWords(String s) {
        String ans="";
        Stack<Character>st=new Stack<>();
        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            if(ch!=' '){
            st.push(ch);
            }
            else{
                while(!st.isEmpty()){
                    ans+=st.pop();
                }
                if(i!=0){
                ans+=' ';
                }
            }

        }
        while(!st.isEmpty()){
            ans+=st.pop();
        }
        return ans;
    }
}