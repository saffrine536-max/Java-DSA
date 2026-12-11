class Solution {
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        List<List<Integer>> result = new ArrayList<>();
        backtrack(candidates,target,0,new ArrayList<>(),result);
        return result;
    }
    void backtrack(int[] a,int target,int start,List<Integer> current,List<List<Integer>> result){
        if(target==0){
            result.add(new ArrayList<>(current));
            return;
        }
        for(int i=start;i<a.length;i++){
            if(a[i]>target){
                continue;
            }
            current.add(a[i]);
            backtrack(a,target-a[i],i,current,result);
            current.remove(current.size()-1);
            
        }
    }
}
