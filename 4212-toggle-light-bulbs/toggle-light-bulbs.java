class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        HashMap<Integer,Integer> hmap = new HashMap<>();
        List<Integer> li = new ArrayList<>();

        
        for (Integer i : bulbs) {
            if (!hmap.containsKey(i) || hmap.get(i) == 0) {
                hmap.put(i, 1);
            } else {
                hmap.put(i, 0);
            }
        }
       for (Map.Entry<Integer, Integer> entry : hmap.entrySet()) {

            if(entry.getValue()==1){
                li.add(entry.getKey());
            }

    }
 Collections.sort(li);
 return li;
   
}
}