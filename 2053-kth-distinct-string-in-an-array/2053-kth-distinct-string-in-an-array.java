class Solution {
    public String kthDistinct(String[] arr, int k) {
        HashMap<String,Integer>m=new HashMap<>();
        for(String x:arr){
            m.put(x,m.getOrDefault(x,0)+1);
        }
        List<String>l=new ArrayList<>();
        for(int i=0;i<arr.length;i++){
            if(m.get(arr[i])==1) l.add(arr[i]);
        }
        if(l.size()<k) return "";
        return l.get(k-1);
    }
}