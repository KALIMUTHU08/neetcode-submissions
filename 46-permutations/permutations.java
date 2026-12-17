class Solution {
    public List<List<Integer>> permute(int[] arr) {
        List<List<Integer>> ans = new ArrayList<>();
        List<Integer> temp = new ArrayList<>();
        int[] visit = new int[arr.length];
        f(0,temp,visit,ans,arr);
        return ans;
    }
    public void f(int l,List<Integer> temp,int[] visit,List<List<Integer>> ans,int[] arr){
        if(l==arr.length){
            ans.add(new ArrayList<>(temp));
            return;
        }
        for(int i = 0;i<arr.length;i++){
            if(visit[i]==1) continue;
            visit[i]=1;
            temp.add(arr[i]);
            f(l+1,temp,visit,ans,arr);
            temp.remove(temp.size()-1);
            visit[i]=0;
        }
    }
}