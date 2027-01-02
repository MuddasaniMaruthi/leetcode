class Solution {
    public int maxAreaOfIsland(int[][] grid) {
        int [] drow={-1,0,1,0};
        int [] dcol={0,1,0,-1};
        int m=grid.length;
         int n=grid[0].length;
        boolean[][] visited=new boolean[m][n];
        
        int max=0;
        for(int i=0;i<grid.length;i++){
            for(int j=0;j<grid[0].length;j++){
                if(!visited[i][j]&&grid[i][j]==1){
                    visited[i][j]=true;
                    int sum=dfs(i,j,drow,dcol,grid,visited);
                    max=Math.max(max,sum);
                }
            }
        }
        return max;
    }
    static int dfs(int sr,int sc,int[] drow,int[] dcol,int[][] grid,boolean[][] visited){
        int m=grid.length;
        int n=grid[0].length;
        int c=1;
        for(int i=0;i<4;i++){
            int row=sr+drow[i];
            int col=sc+dcol[i];
            if(row>=0&&row<m&&col>=0&&col<n&&!visited[row][col]&&grid[row][col]==1){
             visited[row][col]=true;
             c+=dfs(row,col,drow,dcol,grid,visited);
            }
        }
        return c;
    }
}