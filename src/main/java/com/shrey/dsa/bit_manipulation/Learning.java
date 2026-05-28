package com.shrey.dsa.bit_manipulation;

public class Learning {
    static String decimalToBinary(int n) {
        // division by 2 and get reminder
        String res = "";

        while(n != 1) {
            if(n % 2 == 0) {
                res += '0';
            } else {
                res += '1';
            }
            n /= 2;
        }

        res += '1';

        // or 

        /*  while(n > 0) {
            if(n % 2 == 0) {
                res += '0';
            } else {
                res += '1';
            }
            n /= 2;
        }
        */

        // or

        /*
         while(n != 1) {
            res += (n % 2);
            n /= 2;
        }
         */
        return reverseString3(res);
    }  
    
    static int binaryToDecimal(String binary) {
        // start from rev and add power of 2 in increment order

        int sum = 0;        // result number
        int powerOf2 = 1;
        for(int i=binary.length() - 1; i>=0; i--) {
            if(binary.charAt(i) == '1') {
                sum += powerOf2;
            }

            powerOf2 *= 2;
        }

        return sum;
    }

    static int[] swapWithoutThirdVar(int a, int b) {
        a = a ^ b;
        b = a ^ b;
        a = a ^ b;

        return new int[]{a, b};
    }

    static boolean ithBitSet(int n, int i) {
        return ((1 << i) & n) != 0 ? true : false;  // left shift

        // ith bit => 1
        // remaining bit => 0
        // do AND operation   
        /*
         if ith bit of n after left shift by i is 1 
         then in the original n if ith bit of n is 1 => true
         else false
        */
    }

    static boolean ithBitSetRightShift(int n, int i) {
        // ithBitSet
        return ((n >> i) & 1) != 0 ? true : false;

        // move ith bit of n to extreme right and do AND with 1
    }

    static int setIthbit(int n, int i) {
        int mask = 1 << i;
        return mask | n;

        // 9 => 1001
        // mask => 0001 << 2 => 0100

        // mask | 9     => 1001 | 0100   => 1101
    }

    static int clearIthbit(int n, int i) {
        int mask = ~(1 << i);   
        /*
         n == 1101
         1 << i => 1 << 2 => 0001 << 2 => 0100

         ~(n << i) => 1011
         */
        return mask & n;    // 1011 & 1101 => 1001


        // mask => 0001 << 2 => 0100
        // n    => 1101 
        /*
         mask | n
           0100 
        |  1101
         */

         // 0001 << 2 => 0100
         // 0100 ^ 1001 => 1101
    }

    static int toggleIthbit(int n, int i) {
        int mask = 1 << i;
        return mask ^ n;
    }

    static int removeRightMostSetbit(int n) {
        return n & (n-1);
    }

    static int removeRightMostSetbitForLoop(int n) {
        for(int i=0; i<32; i++) {      
            // 0 based indexing 
            // starting from 0 to 32 bits for integer
            
            // if we found 1 => flip
            if(((1 << i) & n) != 0) {
                // we got 1
                // toggle 
                n = ((1 << i) ^ n);  // or n = (~(1 << i) & n) => clear
                break;
            }
        }

        return n;
    }

    static int removeRightMostSetbitWhileLoop(int n) {
        int i = 0;
        
        // just move while having 0 and change only when we reach at 1
        while(((1 << i) & n) == 0) {
            i++;
        }

        // clear the current bit(1)
        return ~(1 << i) & n; 
    }

    static boolean isPowerOf2(int n) {
        return (n & (n-1)) == 0;

        // 10000        => 16
        // 01111        => 15
        // AND
        // 00000
    }

    static int countNoOfSetBits(int n) {
        int res = 0;
        for(int i=0; i<31; i++) {
            if(((1 << i) & n) != 0) {
                res++;
            }
        }

        return res;
    }

    static int countNoOfSetBits2(int n) {
        int count = 0;
        while(n > 1) {
            if(n % 2 == 1) count += 1;
            n /= 2;
        }

        if(n == 1) count++;
        return count;
    }

    static int countSetBits3(int n) {
        int count = 0;
        while (n > 0) {
            /*
             * 1101 
             * 0001 
             * 
             * count every 1 that gives 1 as result by doing right shift
             */
            count += (n & 1); // last bit
            n >>= 1; // shift right     // n = n >> 1;
        }
        return count;
    }

    static int countSetBits4(int n) {
        // remove right most set bits 
        // no of times we will remove set bits => result will be increased

        int count = 0;
        while(n != 0) {
            n = (n & (n - 1)); 
            count++;
        }

        return count;
    }
    
    static boolean isEven(int n) {
        //return n % 2 == 0;
        // even => last bit == 0 
        // odd  => last bit == 1
        return (n & 1) == 0; 
        
        // check for the last bit by doing AND operation
        // if 1 then odd else even

        /*
         do n & 1
         if(res == 1) {
            return odd;
         } else {
            return even;
          }
         */
    }
    public static void main(String[] args) {
        int n = 32;
        // System.out.println(decimalToBinary(n));
        // System.out.println(binaryToDecimal(decimalToBinary(n)));

        //System.out.println(13 & 7);


        /*
        num << 1 == num x (2 ^ k) ( 2 raised to k)
        num >> 1 == num/ (2 ^ k) ( 2 raised to k)
        */
        
        int a = 9, b = 5;
        // int[] res = swapWithoutThirdVar(a, b);
        // System.out.println(" a " +  res[0] + " b " + res[1]);

        System.out.println(setIthbit(a, 2));
        System.out.println(clearIthbit(13, 2));

        // n & (n-1) => flips last 1 to 0 and remaining right
        //              side bits to reverse (0 -> 1 and visa versa)

        // 110101 & 110010 => 110000

        System.out.println(isEven(15));
    }
    
    static void reverseString(String str) {
        char[] arr = str.toCharArray();
        int i=0, j=arr.length - 1;

        while(i < j) {
            char temp = arr[i];
            arr[i] = arr[j];
            arr[j] = temp;
        }

        return;
    }

    static String reverseString2(String str) {
        String res = "";
        for(int i=str.length()-1; i>=0; i--) {
            res += str.charAt(i);
        }

        return res;
    }

    static String reverseString3(String str) {
        return new StringBuilder(str).reverse().toString();
    }
}


// 1101 => 1001(after toggling second indexed bit)
// 0001 << 2 => 0100 

// 1101
// 0100


// 1101 => 0101  (after clearing 3rd indexed bit)
// 0001 << 3 => 1000  => ~ => 0111

// 0111
// 1101



/*
 0  => 0
 2  => 10
 4  => 100
 6  => 110
 8  => 1000
 10 => 1010
 12 => 1100
 14 => 1110
 16 => 10000

 last bit is always 1 for odd number
 do & with 1 => if it is odd then 1 & 1 will give 1 => odd 
 else if it is even then 0 & 1 will give => even

 73 => 1001001
 */


