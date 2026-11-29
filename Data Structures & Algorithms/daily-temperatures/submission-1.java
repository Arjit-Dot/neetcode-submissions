class Solution {
    public int[] dailyTemperatures(int[] temperatures) {
        int [] gap=new int[temperatures.length];
        for(int i=0;i<temperatures.length;i++){
            for(int j=i+1;j<gap.length;j++){
                if(temperatures[j]>temperatures[i])
                {
                    gap[i]=j-i;
                    break;
                }
            }
        }
        return gap;
    }
}
