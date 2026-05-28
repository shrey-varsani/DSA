package com.shrey.dsa.bit_manipulation;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class AdvancedMath {

    private static final int N = 10000;

    static int[] allFactors(int n) {
        int[] res = new int[n];
        int idx = 0;

        for(int i=1; i<=n; i++) {
            if(n % i == 0) {
                res[idx++] = i;
            }
        }

        int[] ans = Arrays.copyOf(res, idx);
        return ans;
    }

    static List<Integer> printPrimeFactors(int n) {
        List<Integer> res = new ArrayList<>();
        for(int i=2; i*i<=n; i++) {
            if(n % i == 0) {
                
                // res.add(i);      // to print distinct numbers
                while(n % i == 0) {
                    res.add(i);     // to print repeatative numbers
                    n /= i;
                }
            }
        }

        if(n != 1) res.add(n);
        return res;
    }
    static boolean isPrime(int n) {
        if(n <= 1) return false;
        if(n == 2 || n == 3) return true;

        if(n % 2 == 0 || n % 3 == 0) return false;

        for(int i=5; i*i<=n; i+=6) {
            if(n % i == 0 || n % (i + 2) == 0) {
                return false;
            }
        }

        return true;
    } 

    static void printAllPrimeNumbers(int n) {       // TC => O(n)
        int[] res = preComputation(n);
        for(int i=0; i<res.length; i++) {
            if(res[i] == 1) {
                System.out.print(i + " ");      // i the index representing the number
            }
        }
        System.out.println();

        // TC => O(n) + O(n*log(log(n)))
        // SC => O(n)
    }

    static int[] preComputation(int n) {            // TC => O(n * log(log(n)))
        // sieve of eratosthenes
        int[] res = new int[n+1];

        Arrays.fill(res, 1);        // initially all are prime
        res[0] = res[1] = 0;

        for(int i=2; i*i<=n; i++) {         // int i=2; i*i<=n; i++    <- Naive
            if(res[i] == 1) {
                for(int j=i*i; j<=n; j+=i) {        //int j=2*i; j<=n; j+=i <- Naive
                    res[j] = 0;         // mark multiples of i as 0
                }
            }
        }

        return res;
    }

    static void allFactors(int[] queries) {
        int[] spf = factorization(queries);

        for(int i=0; i<queries.length; i++) {
            // O(q) -> q = queries.length
            // if(queries[i] != 1) {
            //     // 2, 3, 4, .... (anything)
            //     System.out.print(spf[queries[i]] + " ");
            //     queries[i] /= spf[queries[i]];   //O(log(n))
            //         // divsion by 2 -> log(n)
            //     // queries[i] == 16
            //     /*
            //      * spf[i] = 2(for 16)
            //      * 16 /= 2 -> 8
            //      * 8 /= 2  -> 4
            //      * 4 /= 2  -> 2
            //      * 2 /= 2  -> 1
            //      */
            // }

            /*
             * // TC -> O(q * log(n))  (n is spf[i])   
              // n -> current number from spf array
             */

            // better written code
            for(int num: queries) {
                if(num != 1) {
                    // go in spf at num index => as spf has number as index itself
                    System.out.print(spf[num] + " ");
                    num /= spf[num];        // divide by prime factor ( as we want all factors not distinct )
                    // for example num == 16
                }
            }
        }  
    } 

    static int[] factorization(int[] n) {
        int[] spf = new int[N + 1];

        for(int i=2; i<=N; i++) Arrays.fill(spf, i);
        spf[0] = spf[1] = 0;        // we won't use this 

        for(int i=2; i*i<=N; i++) {     // index will represent the number itself
            if(spf[i] == i) {
                // mark multiples as i
                for(int j=i*i; j<=N; j+=i) {
                    spf[j] = i;
                }
            }
        }

        // O(n * log(log(n)))
        return spf;
    }

    static double powerBrute(double x, int n) {
        if(x == 1.0 || n == 0) return 1.0;

        double ans = 1;
        long temp = n;

        if(n < 0) {
            x = 1/x;
            temp = -1L * n;     // as we taken temp as long
        }
        for(int i=0; i<temp; i++) {
            ans *= x;
        }

        return ans;
    }

    static double power(double x, int n) {
        if(x == 1.0 || n == 0) return 1.0;
        if(n == 1) return x;

        if(n % 2 == 0) {
            return power(x * x, n / 2);
        }
        return x * power(x, n - 1);
    }

    public static void main(String[] args) {
        //System.out.println(isPrime(18));

        // for(int num: printPrimeFactors(99)) {
        //     System.out.print(num + " ");
        // }

        printAllPrimeNumbers(30);
    }
}