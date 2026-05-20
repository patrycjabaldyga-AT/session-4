import java.util.ArrayList;

public class Fibonacci {
    static void main() {
        int i = 0;
        int a = 0;
        int b = 1;
        ArrayList<Integer> fibonacciResult = new ArrayList<Integer>();
        fibonacciResult.add(a);
        fibonacciResult.add(b);

        while (i <= 10) {

            int sumFibonacci = calculateFibonacci(a, b); //1
            fibonacciResult.add(sumFibonacci);

            a = b;
            b = sumFibonacci;

            i++;
        }

        System.out.println(fibonacciResult);
    }


    static int calculateFibonacci(int currentNumber, int nextNumber) {

        return currentNumber + nextNumber; //nextNumber
    }
}