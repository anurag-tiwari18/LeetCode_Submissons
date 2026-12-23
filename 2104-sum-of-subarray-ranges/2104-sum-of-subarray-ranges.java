class Solution {
    public long subArrayRanges(int[] nums) {
        int n = nums.length;
        // long sum = 0;
        // for(int i = 0 ; i < n ; i++){
        //     int max = nums[i];
        //     int min = nums[i];

        //     for(int j = i ; j < n ;j++){
        //         max = Math.max(max , nums[j]);
        //         min = Math.min(min , nums[j]);

        //         sum += (long)(max - min);
        //     }
        // }
        // return sum;



        //optimal
        //Sum of subArray maximum - sum of subArray minimums
        int[] NSR = getNSR(nums);
        int[] NGR = getNGR(nums);
        int[] NSL = getNSL(nums);
        int[] NGL = getNGL(nums);

        long sum1 = 0;
        long sum2 = 0;


        for(int i = 0; i < n; i++) {
            long nl = i - NSL[i];
            long nr = NSR[i] - i;

            sum1 +=(nl * nr * nums[i]); 
        }        
        for(int i = 0; i < n; i++) {
            long nl = i - NGL[i];
            long nr = NGR[i] - i;

            sum2 +=(nl * nr * nums[i]); 
        } 

        return sum2 - sum1;       
    }
 static int[] getNSR(int[] nums) {
        int n = nums.length;
        int[] NSR = new int[n];

        Stack<Integer> st = new Stack<>();

        for(int i = n - 1; i >= 0; i--) {

            while(!st.isEmpty() && nums[st.peek()] >= nums[i]) {
                st.pop();
            }

            if(st.isEmpty()) NSR[i] = n;
            else NSR[i] = st.peek();

            st.push(i);
        }

        return NSR;
    }

    static int[] getNSL(int[] nums) {
        int n = nums.length; 
        int[] NSL = new int[n];

        Stack<Integer> st = new Stack<>();

        for(int i = 0; i < n; i++) {

            while(!st.isEmpty() && nums[st.peek()] > nums[i]) {
                st.pop();
            }

            if(st.isEmpty()) NSL[i] = -1;
            else NSL[i] = st.peek();

            st.push(i);
        }
        return NSL;
    } 
    static int[] getNGR(int[] nums) {
        int n = nums.length;
        int[] NGR = new int[n];

        Stack<Integer> st = new Stack<>();

        for(int i = n - 1; i >= 0; i--) {

            while(!st.isEmpty() && nums[st.peek()] <= nums[i]) {
                st.pop();
            }

            if(st.isEmpty()) NGR[i] = n;
            else NGR[i] = st.peek();

            st.push(i);
        }

        return NGR;
    }

    static int[] getNGL(int[] nums) {
        int n = nums.length; 
        int[] NGL = new int[n];

        Stack<Integer> st = new Stack<>();

        for(int i = 0; i < n; i++) {

            while(!st.isEmpty() && nums[st.peek()] < nums[i]) {
                st.pop();
            }

            if(st.isEmpty()) NGL[i] = -1;
            else NGL[i] = st.peek();

            st.push(i);
        }

        return NGL;
    }    
}