package OOP;
// Nạp chồng phương thức.
public class Napchong {
    public static int mOfArray(int arr[]){
        int sum = 0;
        for (int i   = 0; i < arr.length; i ++ ){
            sum += arr[i];
        }
        return sum;
    }
    
    public static double mOfArray(double arr[]){
        double sum = 0;
        for (int i  = 0; i < arr.length; i ++ ){
            sum += arr[i];
        }
        return sum;
    }
}
