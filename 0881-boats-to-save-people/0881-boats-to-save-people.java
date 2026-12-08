class Solution {
    public int numRescueBoats(int[] people, int limit) {
        Arrays.sort(people);
        int boat = 0;
        int light = 0;
        int heavy = people.length -1;
        while(light <= heavy){
            if(people[light] + people[heavy] <= limit){
                light++;
            }
            heavy--;
            boat++;
        }
        return boat;
    }
}