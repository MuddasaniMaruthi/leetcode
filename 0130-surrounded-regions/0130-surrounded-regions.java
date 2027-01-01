class Solution {
    public void solve(char[][] board) {
        int m=board.length;
        int n=board[0].length;
        boolean[][] visited=new boolean[m][n];
        int [] drow={-1,0,1,0};
        int [] dcol={0,1,0,-1};
        for(int i=0;i<board.length;i++){
            for(int j=0;j<board[0].length;j++){
                if((i==0||j==0||i==m-1||j==n-1)&&board[i][j]=='O'&&!visited[i][j]){
                    visited[i][j]=true;
                    dfs(i,j,drow,dcol,board,visited);

                }
            }
        }
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                if(board[i][j]=='O' && !visited[i][j]){
                    board[i][j]='X';
                }
            }
        }
    }

    
    static void dfs(int sr,int sc,int[] drow,int[] dcol,char[][] board,boolean[][] visited){
        int m=board.length;
        int n=board[0].length;
        for(int i=0;i<4;i++){
            int row=sr+drow[i];
            int col=sc+dcol[i];
            if(row>=0&&row<m&&col>=0&&col<n&&board[row][col]=='O'&&!visited[row][col]){
                visited[row][col]=true;
                dfs(row,col,drow,dcol,board,visited);
            }
        }
    }
}