class Solution {
    public int[][] floodFill(int[][] image, int sr, int sc, int color) {
        int [][] ans=image;
        int [] drow={-1,0,1,0};
        int [] dcol={0,1,0,-1};
        int ocolor=image[sr][sc];
        if(ocolor == color){
            return image;
        }
        dfs(image,sr,sc,color,drow,dcol,ans,ocolor);
        return image;
    }
    static void dfs(int[][] image,int sr,int sc,int color,int[] drow,int[] dcol,int[][] ans,int ocolor){
        int n=ans.length;
        int m=ans[0].length;
        ans[sr][sc]=color;
        for(int i=0;i<4;i++){
            int row=sr+drow[i];
            int col=sc+dcol[i];
            if(row>=0&&row<n&&col>=0&&col<m&&ans[row][col]==ocolor){
                dfs(image,row,col,color,drow,dcol,ans,ocolor);
            }
        }
    }

}