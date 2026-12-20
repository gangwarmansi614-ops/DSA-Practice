class Solution {
    public static int findSum(String s) {
        int curr_sum = 0;
        int final_sum = 0;

        for(int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);

            if(ch >= '0' && ch <= '9') {
                curr_sum = curr_sum * 10 + (ch - '0');
            }
            else {
                final_sum += curr_sum;
                curr_sum = 0;
            }
        }

        return curr_sum + final_sum;
    }
}
