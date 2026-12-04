class Solution {
    public boolean isVaild(int[][] grid,int row,int col){
       int n=grid.length;
       int m=grid[0].length;

       //left-->right
        for(int i=row+1;i<n;i++){
            if(grid[i][col]==1){
                return true;
            }
        }

       //top-->bottam
        for(int i=col+1;i<m;i++){
            if(grid[row][i]==1){
                return true;
            }
        }

        //down-->up
        for(int i=row-1;i>=0;i--){
            if(grid[i][col]==1){
                return true;
            }
        }

        //right-->left
        for(int i=col-1;i>=0;i--){
            if(grid[row][i]==1){
                return true;
            }
        }

        return false;


    }

    public int countServers(int[][] grid) {
        int n=grid.length;
        int m=grid[0].length;
        int ans=0;

        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                if(grid[i][j]==1){
                    if(isVaild(grid,i,j)){
                        ans++;
                    }
                }
            }
        }

        return ans;
    }
}