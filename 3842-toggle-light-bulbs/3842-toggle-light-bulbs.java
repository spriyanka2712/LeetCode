class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        HashMap<Integer, Integer> map = new HashMap<>();
        int n = bulbs.size();
        for(int i = 0; i < n; i++){
            map.put(bulbs.get(i), map.getOrDefault(bulbs.get(i), 0)+1);
        }
        ArrayList<Integer> res = new ArrayList<>();
        for(int key : map.keySet()){
            if(map.get(key)%2 == 1){
                res.add(key);
            }
        }
        Collections.sort(res);
        return res;
    }
}