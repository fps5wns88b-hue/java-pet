public class Pet {
    private String name;
    private String type;
    private int age;
    public Pet(String name,String type,int age){
        this.name=name;
        this.type=type;
        this.age=age;

    }

    public String getName(){
        return name;
    }

    public String getType(){
        return type;
    }

    public int getAge(){
        return age;
    }

    public void printInfo(){
        System.out.println("Pet name:" + name);
        System.out.println("Pet type:" + type);
        System.out.println("Pet age:" + age);
    }
}







