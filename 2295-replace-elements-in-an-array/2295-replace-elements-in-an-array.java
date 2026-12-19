class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {

        HashMap<Integer, Integer> map = new HashMap<>();

        for(int i=0; i<nums.length; i++) {
            map.put(nums[i], i);
        }

        for(int i=0; i<operations.length; i++) {

            int c1 = operations[i][0];
            int c2 = operations[i][1];

            int index = map.get(c1);
            nums[index] = c2;

            map.remove(c1);
            map.put(c2, index);
        }

        return nums;
        
    }
}