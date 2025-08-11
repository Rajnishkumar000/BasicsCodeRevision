import java.io.*;
class Person implements Serializable { String name; int age; Person(String n,int a){name=n;age=a;} public String toString(){return name+":"+age;} }
public class SerializeDeserialize {
    public static void main(String[] args) throws Exception {
        Person p = new Person("Rajnish",24);
        ObjectOutputStream o = new ObjectOutputStream(new FileOutputStream("/mnt/data/person.bin"));
        o.writeObject(p); o.close();
        ObjectInputStream in = new ObjectInputStream(new FileInputStream("/mnt/data/person.bin"));
        Person p2 = (Person) in.readObject(); in.close();
        System.out.println(p2);
    }
}
