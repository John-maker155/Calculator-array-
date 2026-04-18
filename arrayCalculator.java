import java.util.Scanner;
public class arrayCalculator{
  public static void main(String[] args){
    Scanner sc = new Scanner(System.in);
    double[] nums = new double[2];
    int choiceSelection;
    double result;
    do{
      System.out.println("==[Selection Menu ]==");
      System.out.println("1. addition");
      System.out.println("2. subtraction");
      System.out.println("3. multiplication");
      System.out.println("4. division");
      System.out.println("5. EXIT");
      System.out.print("Enter Choice: ");
      choiceSelection = sc.nextInt();
      System.out.println("");
      switch (choiceSelection){
        case 1: // addition
        System.out.print("Enter first number: ");
        nums[0] = sc.nextDouble();
        System.out.print("Enter second number: ");
        nums[1] = sc.nextDouble();
        result = nums[0] + nums[1];
        System.out.printf("Result: %f\n", result);
        System.out.println("");
        break;

        case 2: // subtraction
        System.out.print("Enter first number: ");
        nums[0] = sc.nextDouble();
        System.out.print("Enter second number: ");
        nums[1] = sc.nextDouble();
        result = nums[0] - nums[1];
        System.out.printf("Result: %f\n", result);
        System.out.println("");
        break;

        case 3: // multiplication
        System.out.print("Enter first Number: ");
        nums[0] = sc.nextDouble();
        System.out.print("Enter second number: ");
        nums[1] = sc.nextDouble();
        result = nums[0] * nums[1];
        System.out.printf("Result: %f\n", result);
        System.out.println("");
        break;

        case 4: // division
        do{
          System.out.print("Enter first number: ");
          nums[0] = sc.nextDouble();
          System.out.print("Enter second number: ");
          nums[1] = sc.nextDouble();
          result = nums[0] / nums[1];
          if(nums[0] == 0 && nums[1] == 0){
            System.out.println("Cannot Proceed, Please try Again");
          }else{
          System.out.printf("Result: %f\n", result);
          System.out.println("");
          }
        }while (nums[0] == 0 && nums[1] == 0);
        break;
        
        case 5: // EXIT
        System.out.println("Thank you for using Calculator!");
        break;
        default:
        System.out.println("Please Try again");
      }
    }while(choiceSelection != 5);
  }
}
