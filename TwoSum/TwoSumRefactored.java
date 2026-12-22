import java.util.HashMap;
import java.util.Arrays;

public class TwoSumRefactored{

         public static void main(String [] args){
      
        
            int[] newArr = {1, 6, 8, 3, 6};
        
            System.out.println(Arrays.toString(Solution(newArr)));
        

        }

        public static int[] Solution(int[] userArray){

            HashMap<Integer, Integer> magicContainer = new HashMap<>();
                for(int index=0; index<=userArray.length-1; index++){

                    int target = 9;

                    int neededNumber = target - userArray[index];
                
                    if(magicContainer.containsKey(neededNumber)){

                        return new int[]{index, magicContainer.get(neededNumber)};
                    
                            

                        }else{
                            magicContainer.put(userArray[index], index);
                        }

                    }

            return new int[]{0,0};

        }
            
}



