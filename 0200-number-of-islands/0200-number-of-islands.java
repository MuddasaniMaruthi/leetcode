class Solution {
    public int numIslands(char[][] grid) {
        char [][] ans= grid;
        boolean [][] visited=new boolean[grid.length][grid[0].length];
        int [] drow={-1,0,1,0};
        int [] dcol={0,1,0,-1};
        int c=0;
        for(int i=0;i<grid.length;i++){
            for(int j=0;j<grid[0].length;j++){
                if(!visited[i][j]&&grid[i][j]=='1'){
                    c++;
                    visited[i][j]=true;
                    dfs(i,j,drow,dcol,visited,ans,grid);
                }
            }
        }
        return c;
        
    }
    static void dfs(int sr,int sc,int[] drow,int[] dcol,boolean[][] visited,
    char[][] ans,char[][] grid){
        int m=ans.length;
        int n=ans[0].length;
        for(int i=0;i<4;i++){
            int row=sr+drow[i];
            int col=sc+dcol[i];
            if(row>=0&&row<m&&col>=0&&col<n&&ans[row][col]=='1'&&!visited[row][col]){
                visited[row][col]=true;
                dfs(row,col,drow,dcol,visited,ans,grid);
            }
        }
    }
}