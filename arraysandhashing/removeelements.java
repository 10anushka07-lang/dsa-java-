class Solution {
    public int removeElement(int[] nums, int val) {
        // integer array nums 
        // integer val 
        // return no of elements  not equal to val 
        int index = 0;
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] != val) {
                nums[index] = nums[i];

                index++;
            }
        }
        return index; 
    }
}