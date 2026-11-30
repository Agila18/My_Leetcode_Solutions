class Solution {
    public List<List<String>> partition(String s) {
        List<List<String>> ans=new ArrayList<>();
        func(s,0,new ArrayList<>(),ans);
        return ans;
    }
    private void func(String s,int index,List<String> path,List<List<String>> ans){
        //BASE CASE
        if(index==s.length()){
            ans.add(new ArrayList<>(path));
            return;
        }
        //Loop from index to n-1, Check isPalindrome from index to i(before each reursion call)
        for(int i=index;i<s.length();i++){
            if(isPalindrome(s,index,i)){
                //RECURSION
                path.add(s.substring(index,i+1));
                func(s,i+1,path,ans);
                //BACKTRACKING
                path.remove(path.size()-1);
            }
        }
    }
    private boolean isPalindrome(String s,int start,int end){
        while(start<=end){
            if(s.charAt(start++)!=s.charAt(end--))  return false;
        }
        return true;
    }
}