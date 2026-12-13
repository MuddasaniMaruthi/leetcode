class Solution {
    public String replaceDigits(String s) {
       char[] arr=s.toCharArray();
       for(int i=0;i<arr.length;i++){
        if(i%2!=0){
            arr[i]=(char)(arr[i-1]+(arr[i]-'0'));
        }
       }
       String ans=new String(arr);
       return ans;
    }
}