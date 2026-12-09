class Solution {
    public int minFlips(int a, int b, int c) {
        int count=0;
        while(a>0||b>0||c>0){
            int f=a&1;
            int s=b&1;
            int t=c&1;
            if(t==1){
                if(f==0&&s==0){
                    count++;
                }
            }
            else if(t==0){
                if(f==1&&s==1){
                    count =count+2;
                }
                else if((f==0&&s==1)||(f==1&&s==0)){
                    count++;
                }
                
            }
            a=a>>1;
            b=b>>1;
            c=c>>1;
        }
        return count;
    }
}