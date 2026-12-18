class Solution {
    public int nextGreaterElement(int n) {
        char[]arr=String.valueOf(n).toCharArray();
        int l=arr.length;
        int i=l-2;
        while(i>=0 && arr[i]>=arr[i+1]) i--;
        if(i<0) return -1;
        int j=l-1;
        while(arr[j]<=arr[i]) j--;
        char temp=arr[i];
        arr[i]=arr[j];
        arr[j]=temp;
        Arrays.sort(arr,i+1,l);
        long m=Long.parseLong(new String(arr));
        if(m>Integer.MAX_VALUE) return -1;
        return (int)m;
    }
}