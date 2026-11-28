class Solution {
    public int coinChange(int[] coins, int amount) {
        if(amount == 0) return 0;
        Arrays.sort(coins);
        int[] arr = new int[amount+1];
        Arrays.fill(arr, -1);
        arr[0] = 0;
        for(int i=0; i<coins.length; i++){
            int k = coins[i];
            if(k > amount) return arr[amount];
            arr[k] = 1;
            for(int j = k,l = 0; j<=amount; j++, l++){
                if(arr[l] !=  -1){
                    int temp = arr[k] + arr[l];
                    if(arr[j] != -1 && temp > arr[j]) continue;
                    else arr[j] = temp;
                }
            }
            //System.out.println(arr[amount]);

        }
        return arr[amount];
    }
}