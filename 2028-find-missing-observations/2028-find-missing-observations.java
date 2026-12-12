class Solution {
    public int[] missingRolls(int[] rolls, int mean, int n) {
        int sum=0;
        for(int roll:rolls){
            sum=sum+roll;
        }
        int remain=mean*(n+rolls.length)-sum;
        if(remain>6*n||remain<n){
            return new int[0];
        }
        int dismean=remain/n;
        int mod=remain%n;
        int[] nelements=new int[n];
        Arrays.fill(nelements,dismean);
        for(int i=0;i<mod;i++){
            nelements[i]++;
        }
        return nelements;
    }
}