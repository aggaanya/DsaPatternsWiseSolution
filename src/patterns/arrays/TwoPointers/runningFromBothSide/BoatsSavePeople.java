package patterns.arrays.TwoPointers.runningFromBothSide;


//https://leetcode.com/problems/boats-to-save-people/


import java.util.Arrays;

public class BoatsSavePeople {
    public  static void main(String [] args){

    }
    public static int numRescueBoats(int[] people, int limit) {
        Arrays.sort(people);
        int start = 0, end = people.length - 1, ans = 0;
        while(start <= end){
            if(people[start] + people[end] <= limit){
                ans++;
                start++;
                end--;
            }
            else if(people[start] + people[end] >  limit && people[end] <= limit){
                ans++;
                end--;
            }
        }
        return ans;
    }
}
