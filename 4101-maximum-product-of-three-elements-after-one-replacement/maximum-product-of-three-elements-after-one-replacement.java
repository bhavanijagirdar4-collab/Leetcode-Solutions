class Solution {
    public long maxProduct(int[] nums) {
        long max1 = Long.MIN_VALUE;
        long max2 = Long.MIN_VALUE;

        int n = nums.length;

        for(int i=0;i<n;i++){
            int s = Math.abs(nums[i]);
            nums[i]=s;
        }

        for(int i=0;i<n;i++){
            if(nums[i]>max1){
                max2 = max1;
                max1 = nums[i];
            }else if(nums[i]>max2){
                max2 = nums[i];
            }
        }

        return max1*max2*100000;
        
    }
}