class Solution {
    public int majorityElement(int[] nums) {

        int candidate = 0;
        int count = 0;

        for (int i = 0; i < nums.length; i++) {

            // Select a new candidate when count becomes zero
            if (count == 0) {
                candidate = nums[i];
            }

            // Increase or decrease the vote count
            if (nums[i] == candidate) {
                count++;
            } else {
                count--;
            }
        }

        return candidate;
    }
}