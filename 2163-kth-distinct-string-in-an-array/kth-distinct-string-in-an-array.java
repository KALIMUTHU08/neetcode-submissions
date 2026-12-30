class Solution {
    public String kthDistinct(String[] arr, int k) {
        HashMap<String , Integer> mp = new HashMap<>();
        for(int i = 0;i<arr.length;i++){
            mp.put(arr[i],mp.getOrDefault(arr[i],0)+1);
        }
        String ans = arr[0];
        int t =0;
        int i =0;
        while(t<k&&i<arr.length){
            if(mp.get(arr[i])==1){
                ans = arr[i];
                t++;
                if(t==k) return arr[i];
            }
            i++;
        }
        
         return "";
    }
}