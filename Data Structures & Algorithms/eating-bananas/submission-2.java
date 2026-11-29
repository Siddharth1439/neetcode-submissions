class Solution {
    public boolean check(int mid, int[] arr, int n,int h){
        int sum = 0;
        for(int num:arr){
            sum += (num+mid - 1)/mid;
        }
        if(sum > h) return false;
         else return true;
    }
    public int minEatingSpeed(int[] piles, int h) {
        int left = 1;
        Arrays.sort(piles);
        int n = piles.length;
        int right = piles[n-1];
        while(left < right){
            int mid = (right -left)/2 + left;
            if(check(mid,piles,n,h)){
                right = mid;
            } else left = mid+1;
        }
        return left;
    }
}
