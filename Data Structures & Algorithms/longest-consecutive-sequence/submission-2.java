class Solution {
    public int longestConsecutive(int[] nums) {
     if(nums.length == 0){
        return 0;
     }

     Arrays.sort(nums);
     int currentCount = 1;
     int maxCount = 1;
     for(int i=1;i<nums.length;i++){
        if(nums[i]==nums[i-1]){
            continue;
        }
        if(nums[i] == nums[i-1] + 1){
            currentCount++;
        }else{
            maxCount = Math.max(maxCount, currentCount);
            currentCount=1;
        }
     }
     return Math.max(maxCount, currentCount);
    }
}
