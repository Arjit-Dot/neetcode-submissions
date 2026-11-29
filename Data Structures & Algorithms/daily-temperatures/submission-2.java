class Solution {
    public int[] dailyTemperatures(int[] temperatures) {
        Deque<Integer>monoStack=new ArrayDeque<>();
        int []gap=new int[temperatures.length];
        for(int i=0;i<temperatures.length;i++){
            if(monoStack.isEmpty()) monoStack.push(i);
            while(!monoStack.isEmpty() && temperatures[i]>temperatures[monoStack.peek()]){
                gap[monoStack.peek()]=i-monoStack.peek();
                monoStack.pop();
            }
            monoStack.push(i);
        }
        return gap;
    }
}
