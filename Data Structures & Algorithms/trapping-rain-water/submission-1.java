class Solution {
    public int trap(int[] height) {
        int res = 0;
        int lmax = height[0];
        int rmax = 0;
        int[] rmaxArray = new int[height.length];
        
        for (int i= height.length-1;i>-0;i--){
            rmax = Math.max(rmax,height[i]);
            rmaxArray[i] = rmax;
        }
        for (int i= 1;i< height.length-1;i++){
            lmax = Math.max(lmax,height[i]);
            int water = Math.min(lmax,rmaxArray[i])-height[i];
            if(water>0)
                res = res + water;
        }

        return res;
    }
}
