import java.util.Scanner;

public class NumberPyramid{

    static int length;

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String[] lsPyramids = {"Descending Right-aligned Number Triangle",
                               "Right-angled Triangle",
                               "Inverted Right Triangle",
                               "Left-aligned Inverted Triangle",
                               "Centered Pyramid",
                               "Inverted Centered Pyramid",
                               "Diamond",
                               "Ascending left-aligned Number Triangle",
                               "Repeated Number Triangle",
                               "Floyd's Triangle",
                               "Hollow Pyramid"};

        System.out.println("Please choose the type of pyramid you want.");
        for(int i = 0; i < lsPyramids.length; i++){
            System.out.println((i + 1) + " " + lsPyramids[i]);
        }
        System.out.print("Input: ");
        int typeOfPyr = sc.nextInt();

        System.out.print("\nEnter length: ");
        length = sc.nextInt();

        switch(typeOfPyr){
            case 1:
                right_angleNum();
                break;
            case 2:
                right_angle();
                break;
            case 3:
                inv_rightTriangle();
                break;
            case 4:
                left_aliInvTri();
                break;
            case 5:
                centerPyramid();
                break;
            case 6:
                invCenterPyramid();
                break;
            case 7:
                diamond();
                break;
            case 8:
                ascLeftAlgNumTri();
                break;
            case 9:
                repeatNumTri();
                break;
            case 10:
                floydTri();
                break;
            case 11:
                hollowPyramid();
                break;                               
            default:
                System.out.println("Invalid Input.");
        }
    }


    public static void right_angleNum(){
        for (int i = length; i >= 1; i--) {
            for (int j = 1; j < i; j++) {
                System.out.print("  ");
            }
            for (int k = length; k >= i; k--){
                System.out.print(" "+i);
            }

            System.out.println();
        }
    }

    public static void right_angle(){
        for (int i = 1; i <= length; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }
                       
    public static void inv_rightTriangle(){
        for (int i = length; i >= 1; i--) {
            for (int j = 1; j <= i; j++) {
                System.out.print("*");
            }
            System.out.println();
        }                       
    }
                       
    public static void left_aliInvTri(){
        for (int i = length; i >= 1; i--) {
            for (int j = length; j > i; j--) {
                System.out.print(" ");
            }
            for (int j = 1; j <= i; j++) {
                System.out.print("*");
            }
            System.out.println();
        }                   
    }
                       
    public static void centerPyramid(){
        for (int i = 1; i <= length; i++) {
            for (int j = 1; j <= length - i; j++) {
                System.out.print(" ");
            }
            for (int j = 1; j <= 2 * i - 1; j++) {
                System.out.print("*");
            }
            System.out.println();
        }                       
    }
                       
    public static void invCenterPyramid(){
        for (int i = length; i >= 1; i--) {
            for (int j = 1; j <= length - i; j++) {
                System.out.print(" ");
            }
            for (int j = 1; j <= 2 * i - 1; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }
                       
    public static void diamond(){
        for (int i = 1; i <= length; i++) {
            for (int j = 1; j <= length - i; j++) {
                System.out.print(" ");
            }
            for (int j = 1; j <= 2 * i - 1; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
        
        for (int i = length - 1; i >= 1; i--) {
            for (int j = 1; j <= length - i; j++) {
                System.out.print(" ");
            }
            for (int j = 1; j <= 2 * i - 1; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }
                       
    public static void ascLeftAlgNumTri(){
        for (int i = 1; i <= length; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print(j);
            }
            System.out.println();
        }                       
    }
                       
    public static void repeatNumTri(){
        for (int i = 1; i <= length; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print(i);
            }
            System.out.println();
        }
    }
                       
    public static void floydTri(){
        int num = 1;
        
        for (int i = 1; i <= length; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print(num + " ");
                num++;
            }
            System.out.println();
        }                       
    }
                       
    public static void hollowPyramid(){
        for (int i = 1; i <= length; i++) {
            for (int j = 1; j <= length - i; j++) {
                System.out.print(" ");
            }
        
            for (int j = 1; j <= 2 * i - 1; j++) {
                if (i == length || j == 1 || j == 2 * i - 1) {
                    System.out.print("*");
                } else {
                    System.out.print(" ");
                }
            }
        
            System.out.println();
        }
    }                   
}
