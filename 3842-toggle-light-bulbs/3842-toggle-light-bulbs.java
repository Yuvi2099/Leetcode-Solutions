class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        HashMap<Integer,Integer>m=new HashMap<>();
        for(int i=0;i<bulbs.size();i++){
            int v=bulbs.get(i);
            m.put(v,m.getOrDefault(v,0)+1);
        }
        List<Integer>l=new ArrayList<>();
        for(int i:m.keySet()){
            if(m.get(i)%2==1) l.add(i);
        }
        Collections.sort(l);
        return l;
    }
}