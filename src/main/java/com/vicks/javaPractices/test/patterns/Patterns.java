package com.vicks.javaPractices.test.patterns;

public interface Patterns {
    static void printPatternsWithN(int n){
        for (int i = 0; i < n; i++){
            for(int j = 0; j < n; j++){
                System.out.print(n);
            }
            System.out.println();
        }
    }

    static void printPatternsWithCustomStr(int n, String str){
        for (int i = 0; i < n; i++){
            for(int j = 0; j < n; j++){
                System.out.print(str);
            }
            System.out.println();
        }
    }

    static void printPatternsWithIncreasingNWithX(int n){
        for (int i = 0; i < n; i++){
            for(int j = 0; j < n; j++){
                System.out.print(j+1);
            }
            System.out.println();
        }
    }

    static void printPatternsWithIncreasingNWithY(int n){
        for (int i = 0; i < n; i++){
            for(int j = 0; j < n; j++){
                System.out.print(i+1);
            }
            System.out.println();
        }
    }

    static void printCustomPatternsWithIncreasingXYFromStart(int n, String str){
        for (int i = 0; i < n; i++){
            for(int j = 0; j < i+1 ; j++){
                System.out.print(str);
            }
            System.out.println();
        }
    }

    static void printCustomPatternsWithDecreasingXYFromStart(int n, String str){
        for (int i = 0; i < n; i++){
            for(int j = 0; j < (n - i) ; j++){
                System.out.print(str);
            }
            System.out.println();
        }
    }

    static void printPatternNWithIncreasingXXYFromStart(int n){
        for (int i = 0; i < n; i++){
            for(int j = 0; j <= i ; j++){
                System.out.print(j+1);
            }
            System.out.println();
        }
    }

    static void printPatternNWithDecreasingXXYFromStart(int n){
        for (int i = 0; i < n; i++){
            for(int j = 0; j < (n-i) ; j++){
                System.out.print(j+1);
            }
            System.out.println();
        }
    }

    static void printPatternNWithIncreasingXXYFromLast(int n){
        for (int i = 0; i < n; i++){
            for(int j = 0; j < ((n - i) - 1) ; j++){
                System.out.print(" ");
            }
            for(int j = 0; j <= i ; j++){
                System.out.print(j+1);
            }
            System.out.println();
        }
    }

    static void printPatternCustomWithIncreasingXXYFromLast(int n, String str){
        for (int i = 0; i < n; i++){
            for(int j = 0; j < ((n - i) - 1) ; j++){
                System.out.print(" ");
            }
            for(int j = 0; j <= i ; j++){
                System.out.print(str);
            }
            System.out.println();
        }
    }

    static void printPatternCustomWithDecreasingXXYFromLast(int n, String str){
        for (int i = 0; i < n; i++){
            for(int j = 0; j < i ; j++){
                System.out.print(" ");
            }
            for(int j = 0; j < ((n - i)) ; j++){
                System.out.print("*");
            }

            System.out.println();
        }
    }

    static void printPatternNWithDecreasingXXYFromLast(int n){
        for (int i = 0; i < n; i++){
            for(int j = 0; j < i ; j++){
                System.out.print(" ");
            }
            for(int j = 0; j < ((n - i)) ; j++){
                System.out.print(j+1);
            }

            System.out.println();
        }
    }

    static void printPatternNWithIncreasingXXYFromStartAndLast(int n){
        for (int i = 0; i < n; i++){
            for(int j = 0; j < ((n - i)) ; j++){
                System.out.print(j+1);
            }
            for(int j = 0; j < i ; j++){
                System.out.print(j+1);
            }
            System.out.println();
        }
    }

    static void printPatternNWithIncreasingYYXFromStart(int n){
        for (int i = 0; i < n; i++){
            for(int j = 0; j <= i ; j++){
                System.out.print(i+1);
            }
            System.out.println();
        }
    }

    static void printPatternNWithDecreasingYYXFromStart(int n){
        for (int i = 0; i < n; i++){
            for(int j = 0; j < (n-i) ; j++){
                System.out.print(i+1);
            }
            System.out.println();
        }
    }

    static void printPatternNWithIncreasingYYXFromLast(int n){
        for (int i = 0; i < n; i++){
            for(int j = 0; j < ((n - i) - 1) ; j++){
                System.out.print(" ");
            }
            for(int j = 0; j <= i ; j++){
                System.out.print(i+1);
            }
            System.out.println();
        }
    }

    static void printPatternNWithDecreasingYYXFromLast(int n){
        for (int i = 0; i < n; i++){
            for(int j = 0; j < i ; j++){
                System.out.print(" ");
            }
            for(int j = 0; j < ((n - i)) ; j++){
                System.out.print(i+1);
            }

            System.out.println();
        }
    }

    static void printPatternPyramidNIncreasing(int n, String str){

        for (int i = 0; i < n; i++){
            for(int j = 0; j < (n-i-1) ; j++){
                System.out.print(" ");
            }
            for(int j = 0; j < (2*i+1) ; j++){
                System.out.print(str);
            }
            for(int j = 0; j < (n-i-1) ; j++){
                System.out.print(" ");
            }
            System.out.println();
        }
    }

    static void printPatternPyramidNDecreasing(int n, String str){

        for (int i = n - 1; i >= 0; i--){
            for(int j = 0; j < (n-i-1) ; j++){
                System.out.print(" ");
            }
            for(int j = 0; j < (2*i+1) ; j++){
                System.out.print(str);
            }
            for(int j = 0; j < (n-i-1) ; j++){
                System.out.print(" ");
            }
            System.out.println();
        }
    }
}
