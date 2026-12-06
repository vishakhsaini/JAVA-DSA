class Solution {
    public int findJudge(int n, int[][] trust) {
        if(trust.length<n-1){
            return -1;
        }
        int[] score=new int[n+1];
        for (int[] relation:trust) {
            int truster = relation[0];
            int trusted = relation[1];
            score[truster]--;
            score[trusted]++;
        }
        for(int i=1;i<=n;i++){
            if(score[i]==n-1){
                return i;
            }
        }
        return -1;
    }
}
