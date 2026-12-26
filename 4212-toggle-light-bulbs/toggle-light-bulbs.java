class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        int[] c=new int[101];
        for(int x:bulbs) c[x]++;
        List<Integer> ans=new ArrayList<>();
        for(int i=1;i<=100;i++){
            if((c[i]&1)==1) ans.add(i);
        }
        return ans;
    }
}