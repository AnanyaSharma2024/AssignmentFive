package assignmentFive;

import java.util.Scanner;

public class stringCompression {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        String str = in.nextLine();
        String result = "";
        int count = 1;//we are starting from the 1st char thats why 
        for(int i = 1 ; i < str.length() ; i++){
            if(str.charAt(i) == str.charAt(i - 1)){
                count++;
            }
            else{
                result = result + str.charAt(i - 1) + count;
                count = 1;
            }
        }
        result = result + str.charAt(str.length() - 1) + count;

System.out.println(result);
    }
}
