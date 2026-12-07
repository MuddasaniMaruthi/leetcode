class Solution {
    public int[] nextGreaterElements(int[] nums) {
        int n=nums.length;
        Stack<Integer>st=new Stack<>();
        ArrayList<Integer>list=new ArrayList<>();
        for(int i=2*n-1;i>=0;i--){
            while(!st.isEmpty()&&nums[i%n]>=st.peek()){
                st.pop();
            }
            if(i<n){
                if(st.isEmpty()){
                    list.add(-1);
                }
                else{
                    list.add(st.peek());
                }
            }
            st.push(nums[i%n]);
        }
        Collections.reverse(list);
        int [] ans=new int[n];
        for(int i=0;i<n;i++){
            ans[i]=list.get(i);
        }
        return ans;
    }
}