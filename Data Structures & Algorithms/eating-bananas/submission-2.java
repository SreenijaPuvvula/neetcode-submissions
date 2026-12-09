class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        int maxSpeed = -1;
        for(int pile: piles){
           if(pile>maxSpeed){
             maxSpeed = pile;
           }
        }
        
        int minSpeed = 1;
        int result= Integer.MAX_VALUE;

        while(minSpeed <= maxSpeed){
            long totalHours = 0;
            int mid = (maxSpeed+minSpeed)/2;

            for(int i=0; i<piles.length; i++){
               totalHours+= piles[i]/mid;
               if(piles[i]%mid!=0){
                  totalHours+=1;
               }
            }

            if(totalHours <= h){
               result = Math.min(mid, result);
               maxSpeed = mid-1;
            }
            else{
               minSpeed = mid+1;
            }
        }

        return result;
    }
}
