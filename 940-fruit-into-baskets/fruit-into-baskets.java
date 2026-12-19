class Solution {
    public int totalFruit(int[] fruits) {
        int n=fruits.length,l=0,r=0,maxLen=0;
        HashMap<Integer,Integer> map=new HashMap<>();
        while(r<n){
            map.put(fruits[r],map.getOrDefault(fruits[r],0)+1);
            //Invalid
            while(map.size()>2){
                //Shrink from left
                map.put(fruits[l],map.get(fruits[l])-1);
                if(map.get(fruits[l])==0) map.remove(fruits[l]);
                l++;
            }
            //Valid-update maxLength
            if(map.size()<=2){
                maxLen=Math.max(maxLen,r-l+1);
            }
            //Expand from right
            r++;
        }
        return maxLen;
    }
}