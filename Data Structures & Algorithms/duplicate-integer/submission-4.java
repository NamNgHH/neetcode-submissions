class Solution {
    public boolean hasDuplicate(int[] nums) {
        ArrayList<Integer> set = new ArrayList<Integer>();
        int target = 0;
        for (int i = 0; i < nums.length; i ++){
            target = nums[i];
            if (!set.contains(target))
                set.add(target);
            else 
                return true;
        }
        return false;
    }
}