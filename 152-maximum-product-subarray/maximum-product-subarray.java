class Solution {
    public int maxProduct(int[] nums) {
        if(nums.length==0){
            return 0;
        }
        int min=nums[0];
        int max=nums[0];
        int result=max;
        
        for(int i=1;i<nums.length;i++){
            int c=nums[i];
            int temp=Math.max(c,Math.max(c*max,c*min));
            min=Math.min(c,Math.min(c*min,c*max));
            max=temp;

            result=Math.max(result,max);
        }
        return result;
    }
}