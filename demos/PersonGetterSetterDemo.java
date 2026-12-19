package demos;

public class PersonGetterSetterDemo {
    static class Pankaj{
       private int age;
       private String name;
       public void setName(String s){
           name = s;
       }
       public String getName(){
           return  name;
       }
       public void setAge(int age)
       {
           this.age = age;
       }
       public int getAge(){
           return age;
        }

    }
    public static void main(String[] args){
        Pankaj info = new Pankaj();
        info.setName("Pankaj Kevat");
        System.out.println(info.getName());
        info.setAge(22);
        System.out.println(info.getAge());
    }

}
