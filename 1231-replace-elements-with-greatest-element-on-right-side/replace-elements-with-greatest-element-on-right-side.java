class Solution {
    public int[] replaceElements(int[] arr) {
        int ans[]=new int[arr.length];
        int i=0;
        while(i<arr.length){
            int s=-1;
            for(int j=i+1;j<arr.length;j++){
                if(arr[j]>s){
                    s=arr[j];
                }
            }
            ans[i]=s;
            i++;
        }
        return ans;
        
    }
}