class Solution {
    public List<Integer> spiralOrder(int[][] mat) {
        int m = mat.length ,n=mat[0].length;
        List<Integer> ans = new ArrayList<>();
        int cnt = 0 ,i=0,j=0 , it=0;
        for(;cnt<m*n;){
            i=j=it;
          while(cnt<m*n && j<n-it){ans.add(mat[i][j++]); cnt++;}
          j=n-1-it;
          i=it+1;
          while(cnt<m*n && i<m-1-it){ans.add(mat[i++][j]);cnt++;}
          i=m-1-it;
          while(cnt<m*n && j>it){ans.add(mat[i][j--]);cnt++;}
          j=it;
          while(cnt<m*n && i>it){ans.add(mat[i--][j]);cnt++;}
          it++;
        }
        return ans;
    }
}