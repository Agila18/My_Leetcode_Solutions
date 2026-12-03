class Solution {
    public int numJewelsInStones(String jewels, String stones) {
        int cnt=0;
        HashMap<Character,Integer> map=new HashMap<>();
        for(char c : stones.toCharArray()){
            map.put(c,map.getOrDefault(c,0)+1);
        }
        for(char ch:jewels.toCharArray()){
            if(map.containsKey(ch)) cnt+=map.get(ch);
        }
        return cnt;
    }
}