
class Solution {
    public boolean exist(char[][] board, String word) {
        int n = board.length;
        int m = board[0].length;

        boolean[][] vis = new boolean[n][m];

        for(int i=0; i<n; i++) {
            for(int j=0; j<m; j++) {
                if(solve(i,j,board,n,m,0,vis,word))
                    return true;
            }
        }
        return false;
    }

    private boolean solve(int i,int j,char[][] mat,
                          int n,int m,int idx,
                          boolean[][] vis,String word) {

        if(i<0 || j<0 || i>=n || j>=m ||
           vis[i][j] || mat[i][j] != word.charAt(idx))
            return false;

        if(idx == word.length()-1)
            return true;

        vis[i][j] = true;

        // Down
        if(solve(i+1,j,mat,n,m,idx+1,vis,word))
            return true;

        // Left
        if(solve(i,j-1,mat,n,m,idx+1,vis,word))
            return true;

        // Right
        if(solve(i,j+1,mat,n,m,idx+1,vis,word))
            return true;

        // Up
        if(solve(i-1,j,mat,n,m,idx+1,vis,word))
            return true;

        vis[i][j] = false;
        return false;
    }
}
