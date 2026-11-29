class Solution {
    public boolean exist(char[][] board, String word) {
        int n=board.length;
        int m=board[0].length;
        boolean[][] vis=new boolean[n][m];
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                if(solve(i,j,board,n,m,"",word,vis))    return true;
            }
        }
        return false;
    }
    private boolean solve(int i,int j,char[][] mat,int n,int m,String move,String word,boolean[][] vis){
        //Check 1) out of boundaries  2) Already visited?
        if(i<0 ||j<0 || i>=n || j>=m || vis[i][j])  return false;
        move+=mat[i][j];
        if(!word.startsWith(move))  return false;
        if(word.equals(move))   return true;

        vis[i][j]=true;
        //Down- same col,row+1
        if(solve(i+1,j,mat,n,m,move,word,vis))  return true;
        //Left- same row,col-1
        if(solve(i,j-1,mat,n,m,move,word,vis))  return true;
        //Right- same row,col+1
        if(solve(i,j+1,mat,n,m,move,word,vis))  return true;
        //Up- same col,row-1
        if(solve(i-1,j,mat,n,m,move,word,vis))  return true;

        //Backtrack
        vis[i][j]=false;
        return false;
    }
}