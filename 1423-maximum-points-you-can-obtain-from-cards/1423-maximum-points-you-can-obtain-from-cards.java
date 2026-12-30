class Solution {
    public int maxScore(int[] cardPoints, int k) {
        int lsum=0;
        int n=cardPoints.length;
        for(int i=0;i<k;i++){
             lsum=lsum+cardPoints[i];
        }
        int l=n-1;
        int rsum=0;
        int max=lsum;
        for(int j=k-1;j>=0;j--){
            lsum=lsum-cardPoints[j];
            rsum=rsum+cardPoints[l];
            max=Math.max(max,lsum+rsum);
            l--;
        }
        return max;
    }
}