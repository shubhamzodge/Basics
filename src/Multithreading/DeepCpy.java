package Multithreading;
public class DeepCpy {

    public static void main(String[] args) throws CloneNotSupportedException {
        Planet p1 = new Planet("Pune","250Km","Cold");
        Universe u1 = new Universe(5,"Sununiverse",p1);

        Universe u2 = (Universe) u1.clone();
        System.out.println(u1.planet.location);
        u2.planet.location="Beed";
        System.out.println(u1.planet.location);
        System.out.println(u2.planet.location);

    }
}
class Universe implements Cloneable{
    int id;
    String name;
    Planet planet ;

    public Universe(int id, String name, Planet planet) {
        this.id = id;
        this.name = name;
        this.planet = planet;
    }
    public Object clone() throws CloneNotSupportedException {
        Universe u4=(Universe)super.clone();
        u4.planet=(Planet)this.planet.clone();
        return u4;
    }
}
class Planet implements Cloneable{
    String location;
    String distance;
    String nature;

    public Planet(String location, String distance, String nature) {
        this.location = location;
        this.distance = distance;
        this.nature = nature;
    }
    public Object clone() throws CloneNotSupportedException {
        return super.clone();
    }
}


