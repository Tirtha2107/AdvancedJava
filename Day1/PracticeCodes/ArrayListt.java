import java.util.*;

public class ArrayListt {
    public static void main(String[] args) {
        List<String> names = new ArrayList<>();
        names.add("Asha");
        names.add("Ravi");
        names.add("Asha"); // duplicates allowed
        names.add(1, "Meena"); // insert at index 1
        System.out.println(names); // [Asha, Meena, Ravi, Asha]

        System.out.println(names.get(2)); // Ravi
        System.out.println(names.indexOf("Asha"));// 0
        names.set(0, "Arjun"); // replace
        names.remove("Ravi"); // remove by object
        names.remove(0); // remove by index
        System.out.println(names);
    }
}

