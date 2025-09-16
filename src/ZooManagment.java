import java.util.Scanner;

public class ZooManagment {

    public static void main(String[] args) {
        int nbrcCges=20;
        String zooName="My zooo";
        System.out.println("Zoo Name: "+zooName + " nbrCage : "+ zooName);
        Scanner input = new Scanner(System.in);
        System.out.println("Enter Your Zoo Name: ");
        zooName=input.nextLine();
        System.out.println("enter nbr cages: ");
        nbrcCges=input.nextInt();
        System.out.println("Zoo Name: "+zooName + " nbrCage : "+ nbrcCges);





    }


}
