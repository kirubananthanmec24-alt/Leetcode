class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        int [] a=new int[101];
        for(int i=0;i<bulbs.size();i++){
            int x=bulbs.get(i);
            a[x]=1-a[x];}
            List<Integer> b=new ArrayList<>();
            for(int i=0;i<=100;i++){
                if(a[i]==1){
                 b.add(i);
                }
            }
            return b;
            
            
            
            

        
        
    }
}