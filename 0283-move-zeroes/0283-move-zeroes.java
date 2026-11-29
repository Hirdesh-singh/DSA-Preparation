class Solution {
    public void moveZeroes(int[] nums) {
        int l=0;
        int n=nums.length;
        
        for(int i=0;i<n;i++){
            if(nums[i] !=0){
                nums[l]=nums[i];
                l++;
            }
            
        }
        while(l<n){
            nums[l]=0;
            l++;
        }
        
        
        
        
        
        
    }
}