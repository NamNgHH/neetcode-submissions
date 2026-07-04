class Solution {
    public int[] twoSum(int[] nums, int target) {
        int difference = target;
        int curr = 0;
        for (int i = 0; i < nums.length; i++)
        {
            difference = target - nums[i];
            for (int j = i+1; j < nums.length; j++)
            {
                curr = nums[j];
                if (difference - curr == 0){
                    return new int[]{i,j};
                }
            }
        } 
        return new int[]{};
    }
}
