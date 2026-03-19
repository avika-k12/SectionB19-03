import java.util.*;

public class Main {
    public static void main(String[] args) {
        int userNumber = 0;
        Scanner scanner = new Scanner(System.in);
        boolean isSpikeNumber = false;
        boolean isValleyNumber = false;

        while (userNumber <= 0) {
            System.out.println("Enter your number: ");
            userNumber = scanner.nextInt();
        }

        String userNumberString = Integer.toString(userNumber);

        if (userNumberString.length() > 2){
            //Spike number
            for (int i = 1; i < userNumberString.length(); i++){
                try{
                    if (userNumberString.charAt(i) > userNumberString.charAt(i+1) && userNumberString.charAt(i) > userNumberString.charAt(i-1)){
                        isSpikeNumber = true;
                        break;
                    }
                } catch (Exception e){
                    System.out.println("Your number is not a spike number");
                }
            }

            //Valley number
            for (int i = 1; i < userNumberString.length(); i++){
                try{
                    if (userNumberString.charAt(i) < userNumberString.charAt(i+1) && userNumberString.charAt(i) < userNumberString.charAt(i-1)){
                        isValleyNumber = true;
                        break;
                    }
                } catch (Exception e){
                    System.out.println("Your number is not a valley number");
                }
            }
        }
        else {
            System.out.println("Your number is not a valley number or a spike number");
        }

        if(isSpikeNumber){
            System.out.println("The number " + userNumberString + " is a spike number");
        }
        if(isValleyNumber){
            System.out.println("The number " + userNumberString + " is a valley number");
        }
    }
}
