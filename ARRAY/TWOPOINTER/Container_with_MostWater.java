package ARRAY.TWOPOINTER;

public class Container_with_MostWater {
    
    public int maxArea(int[] height) {
        int s=0;
        int e=height.length-1;
        int maxArea=0;
        while(s<e){
            int width=e-s;
            int h=Math.min(height[s],height[e]);
            int area=width*h;
            maxArea=Math.max(maxArea,area);
            if(height[s]<height[e]){
                s++;
            }else{
                e--;
            }
        }
    return maxArea;
        
    }
    
}
