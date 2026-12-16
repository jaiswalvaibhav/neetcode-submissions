class Solution {
    public List<List<String>> solveNQueens(int n) {
        Set<Integer> ld = new HashSet<>(); // leftDiagonal
        Set<Integer> rd = new HashSet<>(); // rightDiagonal
        Set<Integer> col = new HashSet<>(); // column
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

    private void recurse(int i, int n, Set<Integer> ld, Set<Integer> rd, Set<Integer> col, List<String> curr, List<List<String>> ans, List<String> chooseOption){

        //base case: when if index = n, store the ans
        if(i==n){
            ans.add(new ArrayList<>(curr));
            return;
        }

        // iterate from i =0 to n for each row, add in the 3 sets if a valid coordinate
        for(int j =0; j< n; j++){
            if(!col.contains(j) && !ld.contains(i+j) && !rd.contains(i-j)){
                col.add(j);
                ld.add(i+j);
                rd.add(i-j);
                curr.add(chooseOption.get(j));
                recurse(i+1, n, ld, rd, col, curr, ans, chooseOption);
                // backtrack by removing the values from each set
                curr.remove(curr.size()-1);
                col.remove(j);
                ld.remove(i+j);
                rd.remove(i-j);
            }
        }
        
    }
}
