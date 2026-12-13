class Solution {
    public int maxArea(int[] height) {
        int area = -1 , largestArea = -1; 
        int low = 0, high = height.length-1;

        while(low < high){
            area = (high-low) * Math.min(height[high],height[low]);
            largestArea = Math.max(area, largestArea);

            if(height[low] < height[high])  
                low++;
            else
                high--;
        }
        return largestArea;
    }
}