import java.util.Scanner;

public class NumberPyramid{
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String[] lsPyramids = {"Left-angled Pyramid(numbers)"};

        for(int i = 0; i < lsPyramids.length; i++){
            System.out.println((i + 1) + lsPyramids[i]);
        }
        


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
