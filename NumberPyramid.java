import java.util.Scanner;

public class NumberPyramid{
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String[] lsPyramids = {"Left-angled Pyramid(numbers)"};



        System.out.print("Enter length: ");
        int length = sc.nextInt();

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
}
