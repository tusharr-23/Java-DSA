package MediumImportant;

public class TrappingRainwater {

    public static int trappedRainwater(int[] height) {
        int n = height.length;
        //Calculate left max boundary -- array
        int leftMax[] = new int [n];
        leftMax[0] = height[0];
        for(int i=1; i<n; i++) {
            leftMax[i] = Math.max(height[i], leftMax[i-1]);
        }

        //Calculate right max boundary -- array
        int rightMax[] = new int [n];
        rightMax[0] = height[n-1];
        for(int i=n-2; i>=0; i--) {
            rightMax[i] = Math.max(height[i], leftMax[i+1]);
        }

        int trappedWater = 0;

        //loop
        for(int i=0; i<height.length; i++) {

            //Waterlevel = min(left max bound - right max bound)
            int WaterLevel = Math.min(leftMax[i], rightMax[i]);

            //Trapped watre = waterlevel - height * width of building(bar) -- in this case it is 1, so we ignore it
            trappedWater += WaterLevel - height[i];
        }

        return trappedWater;
    }

    public static void main(String[] args) {
        int height[] = {4, 2, 0, 6, 3, 2, 5};
        System.out.println(trappedRainwater(height));
    }
}