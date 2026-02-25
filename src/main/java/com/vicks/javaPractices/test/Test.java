package com.vicks.javaPractices.test;

import static com.vicks.javaPractices.test.patterns.Patterns.*;

public class Test {
    public static void main(String[] args) {

        /*
            55555
            55555
            55555
            55555
            55555
        */
        printPatternsWithN(5);
        System.out.println();

        /*
             *****
             *****
             *****
             *****
             *****
        */
        printPatternsWithCustomStr(5, "*");
        System.out.println();

        /*
            12345
            12345
            12345
            12345
            12345
        */
        printPatternsWithIncreasingNWithX(5);
        System.out.println();

        /*
            11111
            22222
            33333
            44444
            55555
        */
        printPatternsWithIncreasingNWithY(5);
        System.out.println();

        /*
             *
             **
             ***
             ****
        */
        printCustomPatternsWithIncreasingXYFromStart(5, "*");
        System.out.println();

        /*
             ****
             ***
             **
             *
        */
        printCustomPatternsWithDecreasingXYFromStart(5, "*");
        System.out.println();

        /*
            1
            12
            123
            1234
        */

        printPatternNWithIncreasingXXYFromStart(5);
        System.out.println();


        /*
            1234
            123
            12
            1
        */
        printPatternNWithDecreasingXXYFromStart(4);
        System.out.println();


        /*
            1
          12
         123
        1234
        */
        printPatternNWithIncreasingXXYFromLast(4);
        System.out.println();


        /*
            *
           **
          ***
         ****
        */
        printPatternCustomWithIncreasingXXYFromLast(4, "*");
        System.out.println();


        /*
         ****
          ***
           **
            *
        */
        printPatternCustomWithDecreasingXXYFromLast(4, "*");
        System.out.println();


        /*
         1234
          123
           12
            1
         */
        printPatternNWithDecreasingXXYFromLast(4);
        System.out.println();


        /*
         1
         22
         333
         4444
         */
        printPatternNWithIncreasingYYXFromStart(4);
        System.out.println();


        /*
         1111
         222
         33
         4
         */
        printPatternNWithDecreasingYYXFromStart(4);
        System.out.println();


        /*
             1
            22
           333
          4444
         55555
         */
        printPatternNWithIncreasingYYXFromLast(5);
        System.out.println();


                /*
         11111
          2222
           333
            44
             5
         */
        printPatternNWithDecreasingYYXFromLast(5);
        System.out.println();

        /*
            *
           ***
          *****
         *******
         */
        printPatternPyramidNIncreasing(4, "*");
        System.out.println();

        /*
            *
           ***
          *****
         *******
         */
        printPatternPyramidNDecreasing(4, "*");
        System.out.println();

        printPatternNWithIncreasingXXYFromStartAndLast(4);
    }
}
