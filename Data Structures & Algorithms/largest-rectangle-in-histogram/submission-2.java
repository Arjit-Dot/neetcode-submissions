class Solution {
    public int largestRectangleArea(int[] heights) {
        Deque<Integer> stack=new ArrayDeque<>();
        int maxArea=0;
        for(int i=0;i<heights.length;i++){
            if(stack.isEmpty()){
                stack.push(i);
            }
            else{
                while (!stack.isEmpty() && heights[stack.peek()]>heights[i]){
                    int pop=stack.pop();
                    int prev=(stack.isEmpty()? -1:stack.peek());
                    maxArea=Math.max(maxArea,(i-prev-1)*heights[pop]);
                }
                stack.push(i);
            }
        }
        int endIndex = heights.length;
        while (!stack.isEmpty()) {
            int poppedIndex = stack.pop();
            int leftBoundary = stack.isEmpty() ? -1 : stack.peek();
            int width = endIndex - leftBoundary - 1;
            maxArea = Math.max(maxArea, width * heights[poppedIndex]);
        }
        return maxArea;
    }
}
