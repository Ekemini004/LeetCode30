class Solution {
    public int[] twoSum(int[] nums, int target) {

        int[] result = new int[2];
        
        for(int index = 0; index <= nums.length-1; index++){
            for(int indexTwo = index + 1; indexTwo <= nums.length-1; indexTwo++){

                if(nums[index] + nums[indexTwo] == target){
                    
                    result[0] = index;
                    result[1] = indexTwo;

                     break;

                }

               
            }
        }

         
        return result;

    }

  
}
