package Multithreading;
//perfect example of shallow copy

public class ShallowCpy {
    public static void main(String[] args) throws CloneNotSupportedException {
        Professors prof = new Professors("Pune","MH","411014");
        Collage col = new Collage(1,"Bhendale",prof);

        System.out.println(col.professors.pinCode);
        Collage col2 =(Collage) col.clone();
        System.out.println(col.name);
        //System.out.println(col2.name);
        col2.name="Manisha";
        System.out.println(col2.name);

        System.out.println(col.professors.state);
        col2.professors.state="USA";
        System.out.println(col.professors.state);
        System.out.println(col2.professors.state);




    }
}
class Collage implements Cloneable{
    int id;
    String name;
    Professors professors;

    public Collage(int id, String name, Professors professors) {
        this.id = id;
        this.name = name;
        this.professors = professors;
    }
    public Object clone() throws CloneNotSupportedException {
        return super.clone();
    }
}
class Professors{
    String city;
    String state;
    String pinCode;

    public Professors(String city, String state, String pinCode) {
        this.city = city;
        this.state = state;
        this.pinCode = pinCode;
    }
}
