package Week1;

import java.util.ArrayDeque;
import java.util.Deque;

public class LargestRectangle {
    static int[] rightLen, leftLen;
    static Deque<Integer> stack;

    public int largestRectangleArea(int[] heights) {
        int arrSize = heights.length - 1;
        leftLen = new int[arrSize + 1];
        rightLen = new int[arrSize + 1];

        for (int i = 1; i <= arrSize; i++) rightLen[i] = leftLen[i] = 0;

        stack = new ArrayDeque<>();
        for (int i = 0; i <= arrSize; i++){
            while(!stack.isEmpty() && heights[stack.peek()] >= heights[i]) stack.pop();
            if (stack.isEmpty()) leftLen[i] = i + 1;
            else leftLen[i] = (i - stack.peek());
            stack.push(i);
        }

        while(!stack.isEmpty())stack.pop();

        for (int i = arrSize; i >= 0; i--){
            while(!stack.isEmpty() && heights[stack.peek()] >= heights[i]) stack.pop();
            if (stack.isEmpty()) rightLen[i] = (arrSize - i) + 1;
            else rightLen[i] = (stack.peek() - i);
            stack.push(i);
        }
        int ans = 0;
        for (int i = 0; i <= arrSize; i++){
            //out.println(rightLen[i] + " " + leftLen[i] + " " + heights[i]);
            ans = Math.max(ans, (rightLen[i] + leftLen[i] - 1) *  heights[i]);
        }
        return ans;
    }
}
