
import java.util.Arrays;
import java.util.Scanner;

public class chese {

    public static void main (String[] args) {
        Scanner input = new Scanner(System.in);

        int[] inputArray = new int[6];
        for (int i = 0; i < 6; i ++) {
            inputArray[i] = input.nextInt();
        }

        input.close();


        int[] answer = {1, 1, 2, 2, 2, 8};

        int[] output = new int[6];

        for(int j = 0; j < answer.length; j ++) {
            if(answer[j] == inputArray[j]) {
                output[j] = 0;
            } else{
                output[j] = answer[j] - inputArray[j];
            }
            System.out.println(output[j]); 
        }


        // System.out.println(Arrays.toString(output));

    }

    }