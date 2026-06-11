import java.util.*;

public class MainPersonsMap {
    public static void main(String[] args) {
        Person p1 = new Person("Alice", 101, 25.5);
        Person p2 = new Person("Bob", 102, 30.0);
        Person p3 = new Person("David", 103, 19.5);
        Person p4 = new Person("Emma", 104, 42.0);
        Person p5 = new Person("John", 105, 35.5);
        Person p6 = new Person("Kate", 106, 28.0);
        Person p7 = new Person("Michael", 107, 50.5);
        Person p8 = new Person("Alice", 101, 25.5);
        Person p9 = new Person("Alice", 109, 45.5);

        LinkedHashMap<Person, String> dmap = new LinkedHashMap<>();
        dmap.put(p1,"QA engineer");
        dmap.put(p2,"QA engineer");
        dmap.put(p3,"programmer");
        dmap.put(p4,"programmer");
        dmap.put(p5,"R&D Director");
        dmap.put(p6,"QA engineer");
        dmap.put(p7,"Project manager");
        dmap.put(p8,"Team lead");
        dmap.put(p9,"CEO");

        printPersonMap(dmap);

        TreeMap<Person, String> tmap = new TreeMap<>();
        tmap.put(p1,"QA engineer");
        tmap.put(p2,"QA engineer");
        tmap.put(p3,"programmer");
        tmap.put(p4,"programmer");
        tmap.put(p5,"R&D Director");
        tmap.put(p6,"QA engineer");
        tmap.put(p7,"Project manager");
        tmap.put(p8,"Team lead");
        tmap.put(p9,"CEO");

        printPersonMap(tmap);


    }

    private static void printPersonMap(Map<Person, String> map) {
        // можно написать ... printPersonMap(Map<?, ?> map) тогда можно печатать любые типы данных
        Set<Person> keys =map.keySet();
        for (Person key: keys){
            System.out.print(key);
            String value = map.get(key);
            System.out.println(value);
        }
        System.out.println("~".repeat(45));
    }
}
