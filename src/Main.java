import java.util.Random;
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        String input;
        String comp_input;
        int rand;
        String[] game = {"STONE", "PAPER", "SCISSORS"};

        while (true){

        System.out.print("Enter your input(STONE, PAPER, SCISSORS): ");
        input = scanner.nextLine();


            if(!(
                    (input.equalsIgnoreCase("STONE"))||
                    (input.equalsIgnoreCase("PAPER"))||
                    (input.equalsIgnoreCase("SCISSORS"))
            )) {
                System.out.println("INVALID CHOICE");
                continue;
            }
            rand = random.nextInt(0, 3);

            comp_input = game[rand];

            System.out.println("Computer input is: "+comp_input);
            if (comp_input.equalsIgnoreCase(input)) {
                System.out.println("it's a DRAW!!!");

            } else if ((comp_input.equals("STONE") && input.equalsIgnoreCase("PAPER")) ||
                    (comp_input.equals("PAPER") && input.equalsIgnoreCase("SCISSORS")) ||
                    (comp_input.equals("SCISSORS") && input.equalsIgnoreCase("STONE"))) {
                System.out.println("YOU WIN!!!");

            }  else {
                System.out.println("YOU LOSE!!");
            }
            System.out.println("Do you want to continue(y/n):");
            char choice=scanner.nextLine().toLowerCase().charAt(0);
            if(choice=='n'){
                break;
            }
        }

            System.out.println("GAME OVER!!!!");

    }
}