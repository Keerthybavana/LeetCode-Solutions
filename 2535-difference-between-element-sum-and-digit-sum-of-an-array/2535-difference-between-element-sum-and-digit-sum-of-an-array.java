class Solution {
    public int differenceOfSum(int[] nums) {
        int el_sum=0;
        int digi_sum=0;

        for(int i=0;i<nums.length;i++){
            el_sum+=nums[i];
            while(nums[i]!=0){
            int rem=nums[i]%10;
            nums[i]/=10;
            digi_sum+=rem;
            }
        }
        return Math.abs(el_sum-digi_sum);
    }
}