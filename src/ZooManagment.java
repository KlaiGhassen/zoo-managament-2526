import java.util.Scanner;

public class ZooManagment {

    public static void main(String[] args) {
       /* int nbrcCges=20;
        String zooName="My zooo";
        System.out.println("Zoo Name: "+zooName + " nbrCage : "+ zooName);
        Scanner input = new Scanner(System.in);
        System.out.println("Enter Your Zoo Name: ");
        zooName=input.nextLine();
        System.out.println("enter nbr cages: ");
        nbrcCges=input.nextInt();
        System.out.println("Zoo Name: "+zooName + " nbrCage : "+ nbrcCges);
*/
        Animal lyon = new Animal();
        lyon.name = "simba";
        lyon.age = 18;
        lyon.isMammal = true;
        Zoo myZoo = new Zoo();
        myZoo.name = "belvidere";
        myZoo.city = "tunis";
        myZoo.nbrCages = 25;
        myZoo.animals = new Animal[25];
        System.out.println("Welcome to the Zoo Management system");
        System.out.println("zoo" + myZoo.name);
        Animal tiger = new Animal("tiger", "bagira", 19, true);

    }


}
