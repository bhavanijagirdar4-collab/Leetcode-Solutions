class Solution {
    public String[] uncommonFromSentences(String s1, String s2) {
        String[] a = s1.split(" ");
        String[] b = s2.split(" ");
        List<String> list = new ArrayList<>();

        HashMap<String,Integer> map1 = new HashMap<>();
        for(String s : a){
            map1.put(s,map1.getOrDefault(s,0)+1);
        }

        HashMap<String,Integer> map2 = new HashMap<>();
        for(String s : b){
            map2.put(s,map2.getOrDefault(s,0)+1);
        }

        for(String s : map1.keySet()){
           if(map1.get(s)==1 && !map2.containsKey(s)){
           list.add(s);
           }
        }

        for(String s : map2.keySet()){
           if(map2.get(s)==1 && !map1.containsKey(s)){
           list.add(s);
           }
        }

        return list.toArray(new String[0]);
    }
}