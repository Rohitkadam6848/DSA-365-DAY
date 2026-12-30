class Solution {
    public int maxArea(int[] height) {
        int maxArea=Integer.MIN_VALUE;
        

        int st=0;
        int end=height.length-1;

        while(st<end){
            int m=Math.min(height[st],height[end]);

            maxArea=Math.max(maxArea,m*(end-st));

            if(height[st]<height[end]){
                st++;
            }else{
                end--;
            }


        }

        return maxArea;
    }
}