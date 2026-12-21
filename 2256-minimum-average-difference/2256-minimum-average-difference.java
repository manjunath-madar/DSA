class Solution {
    public int minimumAverageDifference(int[] nums) {

        int n = nums.length;

        long totalSum = 0;

        for(int i=0; i<n; i++) {

            totalSum = totalSum + nums[i];

        }

        long leftsum = 0;
        long middiff = Long.MAX_VALUE;

        int ans = 0;

        for(int i=0; i<n; i++) {

            leftsum = leftsum + nums[i];

            long leftavg = leftsum / (i + 1);

            long rightsum = totalSum - leftsum;

            long rightavg = 0;

            if(i != n - 1) {
                rightavg = rightsum / (n - i - 1);
            }

            long diff = Math.abs(leftavg - rightavg);

            if(diff < middiff) {

                middiff = diff;
                ans = i;

            }
        }

        return ans;
        
    }
}