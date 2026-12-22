class Solution {
   
    public boolean containsDuplicateRefactored(int[] nums) {

       HashSet <Integer> magicContainer = new HashSet<>();     

        for(int index =0; index <= nums.length-1; index++){
            if(magicContainer.add(nums[index])==false){
                return true;
            }
        }
       
            
      return false;
    }
}
