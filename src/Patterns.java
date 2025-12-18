public class Patterns {
    public static void main(String[] args){
        System.out.println("14---------------------------------------------");
        pattern14(5);
        System.out.println("13---------------------------------------------");
        pattern13(5);
        System.out.println("12---------------------------------------------");
        pattern12(5);
        System.out.println("11---------------------------------------------");
        pattern11(5);
        System.out.println("10---------------------------------------------");
        pattern10(5);
        System.out.println("9---------------------------------------------");
        pattern9(5);
        System.out.println("8---------------------------------------------");
        pattern8(5);
        System.out.println("7---------------------------------------------");
        pattern7(5);
        System.out.println("6---------------------------------------------");
        pattern6(5);
//        System.out.println("---------------------------------------------");
//        pattern5(5);
        System.out.println("4---------------------------------------------");
        pattern4(5);
        System.out.println("3---------------------------------------------");
        pattern3(4);
        System.out.println("2---------------------------------------------");
        pattern2(4);
        System.out.println("1---------------------------------------------");
        pattern1(4);
    }

    public static void pattern14(int n){
        for(int i = n; i > 0; i--){
            //spaces
            for(int s = 0; s < n - i; s++){
                System.out.print(" ");
            }
            for(int j = 1; j <= 2 * i - 1; j++){
                String s = j == 1 || j == 2*i-1 || i==n ? "*" : " ";
                System.out.print(s);
            }
            System.out.println();
        }
    }

    public static void pattern13(int n){
        for(int i = 0; i < n; i++){
            //spaces
            for(int s = 0; s < n-i; s++){
                System.out.print(" ");
            }
            for(int j = 0; j < 2*i+1; j++){
                String s = (j == 0 || j == i*2 || i == n-1) ? "*" : " ";
                System.out.print(s);
            }
            System.out.println();
        }
    }

    public static void pattern12(int n){
        for(int i = 0; i < 2*n; i++){
            int c = i<5 ? n-i : (i-n) + 1;
            //spaces
            for(int s = 0; s < n-c; s++){
                System.out.print(" ");
            }
            for(int j = 0; j < c; j++){
                System.out.print("* ");
            }
            System.out.println();
        }
    }

    public static void pattern11(int n){
        for(int i = 0; i < n; i++){
            //spaces
            for(int s = 0; s < i; s++){
                System.out.print(" ");
            }
            for(int j = 0; j < n-i; j++){
                System.out.print("* ");
            }
            System.out.println();
        }
    }

    public static void pattern10(int n){
        for(int i = 1; i <= n; i++){
            //spaces
            for(int s = 0; s < n-i; s++){
                System.out.print(" ");
            }
            for(int j = 1; j <= i; j++){
                System.out.print("* ");
            }
            System.out.println();
        }
    }

    public static void pattern9(int n){
        for(int i = n; i > 0; i--){
            //spaces
            for(int s = 0; s < n - i; s++){
                System.out.print(" ");
            }
            for(int j = 1; j <= 2 * i - 1; j++){
                System.out.print("*");
            }
            System.out.println();
        }
    }

    public static void pattern8(int n){
        for(int i = 0; i < n; i++){
            //spaces
            for(int s = 0; s < n-i; s++){
                System.out.print(" ");
            }
            for(int j = 0; j < 2*i+1; j++){
                System.out.print("*");
            }
            System.out.println();
        }
    }


    public static void pattern7(int n){
        for(int i = 1; i <= n; i++){
            //spaces
            for(int s = 0; s < i; s++){
                System.out.print(" ");
            }
            for(int j = 1; j <= n-i; j++){
                System.out.print("*");
            }
            System.out.println();
        }
    }

    public static void pattern6(int n){
        for(int i = 1; i <= n; i++){
            //spaces
            for(int s = 0; s < n-i; s++){
                System.out.print(" ");
            }
            for(int j = 1; j <= i; j++){
                System.out.print("*");
            }
            System.out.println();
        }
    }

//    public static void pattern5(int n){
//        for(int i = 0; i < 2 * n - 1; i++){
//            for(int j = 0; j < (n - 1 - i ); j++){
//                System.out.print("*");
//            }
//            System.out.println();
//        }
//    }

    public static void pattern4(int n){
        for(int i = 1; i <= n; i++){
            for(int j = 1; j <= i; j++){
                System.out.print(j+" ");
            }
            System.out.println();
        }
    }

    public static void pattern3(int n){
        for(int i = 0; i < n; i++){
            for(int j = 0; j < n-i; j++){
                System.out.print("*");
            }
            System.out.println();
        }
    }

    public static void pattern2(int n){
        for(int i = 1; i <= n; i++){
            for(int j = 1; j <= i; j++){
                System.out.print("*");
            }
            System.out.println();
        }
    }

    public static void pattern1(int n){
        for(int i = 0; i < n; i++){
            for(int j = 0; j < n; j++){
                System.out.print("*");
            }
            System.out.println();
        }
    }

}
