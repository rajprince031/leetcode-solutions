class Solution {
    public int change(int amount, int[] coins) {
        //if(amount == 0) return 0;
        int n = coins.length;
        int[] arr = new int[amount+1];
        int count = 0;
        arr[0] = 1;
        Arrays.sort(coins);
        for(int i=0; i<n; i++){
            int k = coins[i];
            if(k > amount) return arr[amount];
            for(int j=k,l=0; j<=amount; j++,l++){
                arr[j] = arr[j] + arr[l];
            }
            //System.out.println(Arrays.toString(arr));
        }
        //System.out.println(Arrays.toString(arr));

        return arr[amount];
    }
}