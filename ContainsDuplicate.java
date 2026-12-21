class Solution {
    int count = 0;
    boolean result = false;
    public boolean containsDuplicate(int[] nums) {

        for(int index = 0; index <= nums.length-1; index++){

            for(int indexTwo = index + 1; indexTwo <= nums.length-1; indexTwo++){

                if(nums[index] == nums[indexTwo]){
                    count++;
                };

            };

        };
            
        if(count > 0){

            result = true;

        };

        return result;

    };
}
