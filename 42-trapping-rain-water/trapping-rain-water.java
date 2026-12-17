class Solution {
    public int trap(int[] height) {
        int n=height.length;
        int[] suffixmax=new int[n];
        suffixmax[n-1]=height[n-1];
        for(int i=n-2;i>=0;i--){
            suffixmax[i]=Math.max(suffixmax[i+1],height[i]);
        }
        int total=0;
        int leftmax=height[0];
        for(int i=0;i<n;i++){
            leftmax=Math.max(leftmax,height[i]);
            int rightmax=suffixmax[i];
            if(leftmax>height[i] && rightmax>height[i]){
                total+=Math.min(leftmax,rightmax)-height[i];
            }
        }
        return total;
    }
}