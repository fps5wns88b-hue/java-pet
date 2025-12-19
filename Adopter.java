public class Adopter{
    private String fullName;
    private int experienceYears;
    public Adopter(String fullName,int experienceYears){
        this.fullName=fullName;
        this.experienceYears=experienceYears;
    }

    public String getFullName(){
        return fullName;
    }

    public int getExperienceYears(){
        return experienceYears;
    }

    public void printInfo(){
        System.out.println("Adopter name:" + fullName);
        System.out.println("Experience:" + experienceYears);
    }

}