class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        int leftTime = 1; 
        int rightTime = Arrays.stream(piles).max().getAsInt();
        int minTime = rightTime;

        while(leftTime <= rightTime) {
            int curTime = leftTime + (rightTime-leftTime)/2;

            long time = 0; 

            for(int p : piles) {
                time += Math.ceil((double) p/curTime);
            }

            if(time <= h) {
                minTime = curTime;
                rightTime = curTime - 1;
            } else {
                leftTime = curTime + 1;
            }
        }

        return minTime; 
    }
}
