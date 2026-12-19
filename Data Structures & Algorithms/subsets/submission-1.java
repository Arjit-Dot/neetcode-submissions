class Solution {
    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> out=new ArrayList<>();
        recur(out,new ArrayList<Integer>(),nums,0);
        return out;
    }
    public void recur(List<List<Integer>> out,List<Integer>temp,int []nums,int index){
        if(index==nums.length){
            out.add(new ArrayList<>(temp));
            return;
        }
        temp.add(nums[index]);
        recur(out,temp,nums,index+1);
        temp.remove(temp.size()-1);
        recur(out,temp,nums,index+1);
    }
}
