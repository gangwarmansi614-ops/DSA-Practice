class Solution {
    public ArrayList<Integer> getMinMax(int[] arr) {
        int max = arr[0];
        int min = arr[0];

        ArrayList<Integer> res = new ArrayList<>();

        for(int i = 1; i < arr.length; i++) {
            int cv = arr[i];

            if(cv > max) {
                max = cv;
            }

            if(cv < min) {
                min = cv;
            }
        }

        res.add(min);
        res.add(max);

        return res;
    }
}
