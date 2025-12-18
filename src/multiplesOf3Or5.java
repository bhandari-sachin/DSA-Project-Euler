/*Find the sum of all the multiples of 3 or 5 below the provided parameter value number.*/

public class multiplesOf3Or5 {

    public static int multiplesOf3Or5(int number) {
        int sum = 0;
        for (int i = 1; i < number; i++) {
            if (number % 3 == 0 || number % 5 == 0) {
                sum += i;
            }
        }
        return sum;
    }
    public static void main(String[] args) {
        int result =  multiplesOf3Or5(10000);
        System.out.println(result);
    }

}
