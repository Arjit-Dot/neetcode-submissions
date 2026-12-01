class Solution {
    public int carFleet(int target, int[] position, int[] speed) {
        Deque<Double>stack=new ArrayDeque<>();
        int fleet=0;
        int n=speed.length;
        int cars[][]=new int[n][2];
        for(int i=0;i<n;i++){
            cars[i][0]=position[i];
            cars[i][1]=speed[i];
        }
        Arrays.sort(cars,(a,b)->Integer.compare(b[0],a[0]));
        for(int i=0;i<position.length;i++){
            double step=(double) (target-cars[i][0])/cars[i][1];
            if(stack.isEmpty() || step>stack.peek()){
                stack.push(step);
            }
        }
        return stack.size();
}
}
            
       
