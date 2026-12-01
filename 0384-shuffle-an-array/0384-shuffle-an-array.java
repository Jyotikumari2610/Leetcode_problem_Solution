class Solution {
    int[] original;
    int[] nums;
    Random r=new Random();
    public Solution(int[] nums) {
        this.original=nums.clone();//clone used to create a separate copy of the array
        this.nums=nums.clone();
    }
    
    public int[] reset() {
        nums=original.clone();
        return nums;
    }
    
    public int[] shuffle() {
        for(int i=nums.length-1;i>0;i--){
            int j=r.nextInt(i+1);//generate a random index bw 0 and i
            //swap with those index
            int temp=nums[i];
            nums[i]=nums[j];
            nums[j]=temp;
        }
        return nums;
    }
}

/**
 * Your Solution object will be instantiated and called as such:
 * Solution obj = new Solution(nums);
 * int[] param_1 = obj.reset();
 * int[] param_2 = obj.shuffle();
 */