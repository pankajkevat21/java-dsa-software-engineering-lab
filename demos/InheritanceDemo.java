package demos;

class Inherit {
    public void mymethod(int m) {

            System.out.println("The value of n = 13");

    }
}
class Inherit2 extends Inherit{
    public void mymethod(int k){

        super.mymethod(12);
        System.out.println("The code is inside the base2 class");
    }
}
public class InheritanceDemo extends Inherit2 {

    public static void main(String[] args) {

        InheritanceDemo in = new InheritanceDemo();

        in.mymethod(1);
    }
}