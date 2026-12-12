class Solution {
    public long maxProduct(int[] nums) {
        Arrays.sort(nums);
        int n=nums.length;
        long pro1=(long)nums[n-2]*nums[n-1];
        long pro2=(long)nums[0]*nums[1];
        long pro3=(long)nums[0]*nums[n-1];
        long max=Math.max(Math.abs(pro1),Math.max(Math.abs(pro2),Math.abs(pro3)));
        return max*100000;
    }
}