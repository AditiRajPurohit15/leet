class Solution {
    public int numPairsDivisibleBy60(int[] time) {
        Map<Integer,Integer>map=new HashMap<>();
        int ans=0;

        for(int i=0;i<time.length;i++){
            int real=time[i]%60;
            int r=60-real;
            r=r%60;

            if(map.containsKey(r)){
                ans+=map.get(r);
            }

            map.put(real,map.getOrDefault(real,0)+1);
        }
        return ans;
    }
}