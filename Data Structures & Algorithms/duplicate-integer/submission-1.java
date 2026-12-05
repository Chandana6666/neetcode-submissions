class Solution {
    public boolean hasDuplicate(int[] nums) {
       














HashSet<Integers> seen = new HashSet<>();
for(int num:nums){
    if(seen.conatins(num)){
        return true;
    }
    seen.add(num);
}
return false;
}












}