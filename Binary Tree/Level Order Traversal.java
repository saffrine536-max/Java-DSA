class Solution {
    public List<List<Integer>> levelOrder(TreeNode root) {
        List<List<Integer>> list = new ArrayList<>();
        if(root==null){
            return list;
        }
        Queue<TreeNode> queue = new LinkedList<>();
        queue.add(root);
        while(!queue.isEmpty()){
            int size=queue.size();
            ArrayList<Integer> level = new ArrayList<>();
            for(int i=0;i<size;i++){
                TreeNode value=queue.poll();
                level.add(value.val);
                if(value.left!=null){
                    queue.add(value.left);
                }
                if(value.right!=null){
                    queue.add(value.right);
                }
            }
            list.add(level);
        }
        return list;
        
    }
}
