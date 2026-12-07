class Solution {
    public int minimumBuckets(String ham) {
        if(ham.length()==1)
         {
            if(ham.charAt(0)=='H') return -1;
            else return 0;
         }
            HashSet<Integer> set = new HashSet<>();
        for(int i=0; i<ham.length();i++){

            char ch  = ham.charAt(i);
           if(ch=='.') continue;
            if(i==0){
              if(ham.charAt(i+1)=='.'){
                set.add(i+1);
              
              }
              else{
                return -1;
              }
            }
            else if(i==ham.length()-1){
                if(ham.charAt(i-1)=='.'){
                    if(!set.contains(i-1)){
                        set.add(i-1);
                    }
                   
                }else{
                    return -1;
                }
            }
            else{
                if(ham.charAt(i+1)=='.' && ham.charAt(i-1)=='.'){
                    if(!set.contains(i-1)){
                    set.add(i+1);
                    }
                }
                else if(ham.charAt(i-1)=='.'){
                    set.add(i-1);
                }
                else if(ham.charAt(i+1)=='.'){
                    set.add(i+1);
                }
                else{
                    return -1;
                }
            }

        }

        return set.size();
    }
}