    public class Main{
    public static void main(String[] args) {
        Pet pet1=new Pet("Aktos","Dog",3);
        Pet pet2=new Pet("Leo","Cat",4);
        Adopter adopter =new Adopter("Aisha Kairolda",7);
        Shelter shelter=new Shelter("Help TLT","Almaty");

        System.out.println("Pet 1");
        pet1.printInfo();

        System.out.println("\n Pet 2");
        pet2.printInfo();

        System.out.println("\n Adopter");
        adopter.printInfo();

        System.out.println("\n Shelter");
        shelter.printInfo();

        System.out.println("\n Comparison");
        if (pet1.getAge() > pet2.getAge()){
            System.out.println(pet1.getName() + " is older than" + pet2.getName());
        }
        else{
            System.out.println(pet2.getName() + " is older than" + pet1.getName());
        }

    }
}