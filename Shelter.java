public class Shelter{
    private String shelterName;
    private String city;
   public Shelter(String shelterName,String city){
       this.shelterName=shelterName;
       this.city=city;
   }


    public String getShelterName(){
        return shelterName;
    }

    public String getCity(){
        return city;
    }

    public void printInfo(){
        System.out.println("Shelter name;" + shelterName);
        System.out.println("City:" + city);
    }
}