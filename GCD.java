/**
 * Class comparing different algorithms for computing the greatest common divisor (GCD)
 * @author: Lucas Yang
 */
public class GCD{
    public static int count = 0;

    /**
     * Brute force GCD algorithm that checks all possible divisors
     * Time complexity: O(min(m, n))
     * @param m first integer
     * @param n second integer
     * @return the greatest common divisor of m and n
     */
    public static int gcd_1(int m, int n){
        int divisor = 1;
        // O(min(m, n))
        for(int i=2; i<m && i<n; i++){ // Inside of loop is O(1) 
            count++;
            if(m%i == 0 && n%i == 0)
                divisor = i;
        }
        return divisor;
    }

    /**
     * GCD algorithm that searches from n down to 1 for common divisors
     * Time complexity: O(n)
     * @param m first integer
     * @param n second integer
     * @return the greatest common divisor of m and n
     */
    public static int gcd_2(int m, int n){
        int divisor = 1;
        // O(n)
        for(int i=n; i>=1; i--){ // Inside of loop is O(1)
            count++;
            if(m%i == 0 && n%i == 0){
                divisor = i; 
                break;
            }
        }
        return divisor;
    }

    /**
     * Optimized GCD algorithm that starts from n/2 and searches downward
     * Time complexity: O(n)
     * @param m first integer
     * @param n second integer
     * @return the greatest common divisor of m and n
     */
    public static int gcd_3(int m, int n) {
        int divisor = 1;
        if(m%n == 0) 
            return n;
        // O(n)
        for(int i = n/2; i >= 1; i--){ // Inside of loop is O(1)
            count++;
            if(m%i == 0 && n%i == 0){
                divisor=i; 
                break;
            }
        }
        return divisor;
    }

    /**
     * Euclidean algorithm for computing GCD using recursion
     * Time complexity: O(log(min(m, n)))
     * @param m first integer
     * @param n second integer
     * @return the greatest common divisor of m and n
     */
    public static int gcd_4(int m, int n){
        count++;
        if(m%n == 0) 
            return n;
        // above is all O(1)
        else
            return gcd_4(n, m%n);
        // T(m, n) = c*k, where k is the number of iterations
        // The worst case situation is a pair of consecutive fibonacci numbers,
        // where the fibbonacci number is the kth term in the sequence.
        // The size of the number scales at roughly sqrt(5)^n, so
        // k is approximately log(min(m, n))
    }

    /**
     * Main method to compare performance of different GCD algorithms
     * @param args command line arguments (not used)
     */
    public static void main(String[] args){
        System.out.println("Comparing the gcd methods using the execution time");
        System.out.printf("%-16s%-16s%-16s%-16s%-16s%-16s\n", "Number1", "Number2", "gcd_1", "gcd_2", "gcd_3", "gcd_4");
        for(int i = 0; i < 20; i++){
            int num1 = (int) (Math.random() * 1000000);
            int num2 = (int) (Math.random() * 1000000);

            long startTime = System.nanoTime();
            gcd_1(num1, num2);
            long gcd_1_time = System.nanoTime() - startTime;

            startTime = System.nanoTime();
            gcd_2(num1, num2);
            long gcd_2_time = System.nanoTime() - startTime;

            startTime = System.nanoTime();
            gcd_3(num1, num2);
            long gcd_3_time = System.nanoTime() - startTime;

            startTime = System.nanoTime();
            gcd_4(num1, num2);
            long gcd_4_time = System.nanoTime() - startTime;

            System.out.printf("%-16d%-16d%-16d%-16d%-16d%-16d\n", num1, num2, gcd_1_time, gcd_2_time, gcd_3_time, gcd_4_time);
        }

        
        System.out.println("\nComparing the gcd methods using the number of iterations");
        System.out.printf("%-16s%-16s%-16s%-16s%-16s%-16s\n", "Number1", "Number2", "gcd_1", "gcd_2", "gcd_3", "gcd_4");
        for(int i = 0; i < 20; i++){
            int num1 = (int) (Math.random() * 1000000);
            int num2 = (int) (Math.random() * 1000000);

            count = 0;
            gcd_1(num1, num2);
            int gcd_1_cnt = count;

            count = 0;
            gcd_2(num1, num2);
            int gcd_2_cnt = count;

            count = 0;
            gcd_3(num1, num2);
            int gcd_3_cnt = count;

            count = 0;
            gcd_4(num1, num2);
            int gcd_4_cnt = count;

            System.out.printf("%-16d%-16d%-16d%-16d%-16d%-16d\n", num1, num2, gcd_1_cnt, gcd_2_cnt, gcd_3_cnt, gcd_4_cnt);
        }
    }
}
/**
* Overall, the execution time seems to mimic the theoretical analysis.
* For the 1st, 2nd and 3rd algotithm, they were all linear time, while
* the Euclidean algorithm was logarithmic time. The execution time shows
* the difference by orders of magnitude. The number of iterations
* matches even closer to the analysis. The logaritm of the number of 
* iterations from the first three algorithms are roughly the same 
* magnitude as the number of iterations from the fourth. The reason
* the number of iterations matches more is because it leaves out the
* same constants left out of big-O notation.
*/