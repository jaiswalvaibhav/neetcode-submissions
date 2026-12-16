class Solution {
    public List<List<String>> solveNQueens(int n) {
        boolean[] ld = new boolean[2 * n - 1]; // leftDiagonal
        boolean[] rd = new boolean[2 * n - 1]; // rightDiagonal
        boolean[] col = new boolean[n]; // column
        List<String> curr = new ArrayList<>();
        List<List<String>> ans = new ArrayList<>();

        List<String> chooseOption = new ArrayList<>();
        StringBuilder temp = new StringBuilder();
        for(int i =0;i<n;i++){
            temp.setLength(0);
            for(int j =0; j<n;j++){
                if(i!=j)
                    temp.append('.');
                else{
                    temp.append('Q');
                }
            }
            chooseOption.add(temp.toString());
        }
        recurse(0, n, ld, rd, col, curr, ans, chooseOption);

        return ans;
    }

    private void recurse(int i, int n, boolean[] ld, boolean[] rd, boolean[] col, List<String> curr, List<List<String>> ans, List<String> chooseOption){

        //base case: when if index = n, store the ans
        if(i==n){
            ans.add(new ArrayList<>(curr));
            return;
        }

        // iterate from i =0 to n for each row, mark the 3 arrays if a valid coordinate
        for(int j =0; j< n; j++){
            if(!col[j] && !ld[i+j] && !rd[i-j+n-1]){
                col[j] = true;
                ld[i+j] = true;
                rd[i-j+n-1] = true;
                curr.add(chooseOption.get(j));
                recurse(i+1, n, ld, rd, col, curr, ans, chooseOption);
                // backtrack by unmarking the values in each array
                curr.remove(curr.size()-1);
                col[j] = false;
                ld[i+j] = false;
                rd[i-j+n-1] = false;
            }
        }

    }
}