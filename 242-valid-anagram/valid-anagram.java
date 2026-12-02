class Solution {
    public boolean isAnagram(String s, String t) {
        if(s.length()!=t.length())  return false;
        int[] arr=new int[26];
        Arrays.fill(arr,0);
        for(int i=0;i<s.length();i++){
            char c1=s.charAt(i);
            char c2=t.charAt(i);
            arr[c1-'a']+=1;
            arr[c2-'a']-=1;
        }
        for(int val:arr){
            if(val!=0)return false;
        }
        return true;
    }
}