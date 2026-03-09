class Solution {
    public boolean hasDuplicate(int[] nums) {
        int n=nums.length;
        int count =1;
        for(int i=0;i<n;i++){
            for(int j=i+1;j<n;j++){
                if(nums[i]==nums[j]){
                    count++;
                }
                if(count>1){
                    return true;
                    
                }
            

            }
        }return false;
        
    }
}
