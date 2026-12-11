class Solution {
    public List<List<Integer>> permute(int[] nums) {
        List<List<Integer>> result = new ArrayList<>();
        boolean[] used = new boolean[nums.length];
        backtrack(nums,new ArrayList<>(),result);
        return result;
    }

    void backtrack(int[] a,List<Integer> current,List<List<Integer>> result){
        if(current.size()==a.length){
            result.add(new ArrayList<>(current));
            return;
        }
        for(int i=0;i<a.length;i++){
            if(current.contains(a[i])){
                continue;
            }
            current.add(a[i]);
            backtrack(a,current,result);
            current.remove(current.size()-1);
            
        }
    
    }
}
