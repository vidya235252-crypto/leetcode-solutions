class Solution {
    int[] x;                            
    List<List<String>> res;
    int n;
    public List<List<String>> solveNQueens(int n) {
        this.n=n;
        x=new int[n];
        res=new ArrayList<>();
        solve(0);
        return res;
    }
    private boolean place(int k, int c){
        for(int j=0;j<k;j++){
            if(x[j]==c||Math.abs(x[j]-c)==k-j)
                return false;
        }
        return true;                    
    }
    private void solve(int k){
        if(k==n){                   
            List<String> board=new ArrayList<>();
            for(int r=0;r<n;r++){
                char[] row=new char[n];
                Arrays.fill(row,'.');
                row[x[r]]='Q';
                board.add(new String(row));
            }
            res.add(board);
            return;
        }
        for (int c=0;c<n;c++){   
            if(place(k,c)){
                x[k]=c;
                solve(k+1);
            }
        }
    }
}