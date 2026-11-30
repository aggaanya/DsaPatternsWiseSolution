package patterns.arrays.TwoPointers.runningFromBothSide;

public class SumSquareNumbers {
    public  static void main(String [] args){

    }
    public static int sum(int x, int y){
        return x*x + y*y;
    }
    public static boolean helper(int n){
        int start = 0, end = (int)Math.sqrt(n);

        while(start <= end){
            if(sum(start, end) == n){
                return true;
            }
            else if(sum(start, end) > n){
                end--;
            }
            else{
                start++;
            }
        }
        return false;
    }
}
