class Solution {
    public int[] twoSum(int[] numbers, int target) {
        Map<Integer,Integer> map=new HashMap<>();

        int n=numbers.length;

        for(int i=0;i<n;i++){
            if(map.containsKey(target-numbers[i])){
                return new int[]{map.get(target-numbers[i]),i+1};
            }

            map.put(numbers[i],i+1);
        }

        return new int[]{};
    }
}