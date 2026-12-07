class Solution {
    public List<Integer> getRow(int rowIndex) {
        List<Integer> res=new ArrayList<>();
        res.add(1);
        for(int i=1;i<=rowIndex;i++){
            List<Integer> currList=new ArrayList<>();
            currList.add(1);
            for(int j=1;j<res.size();j++){
                currList.add(res.get(j-1)+res.get(j));
            }
            currList.add(1);
            res=currList;
        }
        return res;
    }
}