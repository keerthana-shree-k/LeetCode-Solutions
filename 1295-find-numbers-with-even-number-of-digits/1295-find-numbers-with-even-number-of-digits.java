class Solution {
    public int findNumbers(int[] nums) {
        if(nums.length == 0){
            return 0;
        }
        return findNumbersSolution(nums,0,0);

    }

    public int findNumbersSolution(int[] nums, int i, int count){
        if(i>=nums.length){
            return count;
        }

        int nCount=0;
        while(nums[i]!= 0 ){
            nums[i]=nums[i]/10;
            nCount++;
        }
        if(nCount%2==0){
            count++;
        }
        i++;
        return findNumbersSolution(nums,i,count);
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna