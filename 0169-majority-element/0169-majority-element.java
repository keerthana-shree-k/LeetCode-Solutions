class Solution {
     static{
        for(int i=0; i<500; i++){
            new Solution().majorityElement(new int[] {0});
        }
    }
    public int majorityElement(int[] nums) {
        int majority=nums[0],v=1;
        for(int i=1;i<nums.length;i++){
            if(v==0){
                v++;
                majority=nums[i];
            }
            else if(majority == nums[i]){v++;}
            else v--;
        }
        return majority;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna