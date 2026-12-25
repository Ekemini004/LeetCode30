class Solution {
    public boolean isAnagram(String s, String t) {
        int count = 0;
        boolean result = false;
        
        HashMap<Integer, Character> magicContainer = new HashMap<>();
        
        for(int index = 0; index<=s.length()-1; index++){

            magicContainer.put(index, s.charAt(index));
          
        }


         for(int indexTwo = 0; indexTwo<=t.length()-1; indexTwo++){

            if(magicContainer.containsValue(t.charAt(indexTwo))){
                count++;
                magicContainer.remove(indexTwo);
            }
          
        }




        if(count == s.length() && count==t.length()){
            result = true;
        }
        return result;
    }
}
