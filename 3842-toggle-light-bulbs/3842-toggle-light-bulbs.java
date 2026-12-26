class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        HashMap<Integer,Integer> hs = new HashMap<>();
        for(int i: bulbs){
            if(hs.containsKey(i)){
                int val = hs.get(i) == 0? 1: 0;
                hs.put(i, val);
            }else{
                hs.put(i, 1);
            }
        }
        List<Integer> arr = new ArrayList<>();
        for(Map.Entry<Integer, Integer> entry : hs.entrySet()){
            if(entry.getValue() == 1){
                arr.add(entry.getKey());
            }
        }
        Collections.sort(arr);
        return arr;
    }
}