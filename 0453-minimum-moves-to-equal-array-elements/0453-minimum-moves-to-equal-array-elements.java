class Solution {
    public int minMoves(int[] nums) {

        int min = nums[0];
        long sum = 0;

        for(int i=0; i<nums.length; i++) {

            sum = sum + nums[i];

            if(min > nums[i]) {
                min = nums[i];
            }

        }

        int minMove = (int)(sum - (long)min * nums.length);

        return minMove;
        
    }
}