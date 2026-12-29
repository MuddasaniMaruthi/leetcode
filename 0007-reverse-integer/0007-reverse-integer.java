class Solution {
    public int reverse(int x) {
        Queue<Integer>st=new LinkedList<>();
        int min=Integer.MIN_VALUE;
        int max=Integer.MAX_VALUE;
       int temp=x;
       if(x<0){
        temp=x*-1;
       }
       while(temp>0){
        int rem=temp%10;
            st.add(rem);
            temp=temp/10;
       }
       int  ans=0;
       while(!st.isEmpty()){
        int digit=st.poll();
        if(ans>Integer.MAX_VALUE/10||ans==Integer.MAX_VALUE/10&&digit>7){
            return 0;
        }
        if(ans<Integer.MIN_VALUE/10||ans==Integer.MIN_VALUE/10&&digit<-8){
            return 0;
        }
        ans=ans*10+digit;
       }
       if(x<0){
        return -ans;
       }
       return ans;
      
    }
}