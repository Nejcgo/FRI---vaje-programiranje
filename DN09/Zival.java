import java.util.HashMap;

public class Zival {
    public static int hranjenja = 0;
    public static HashMap<String, Integer> preganjanja = new HashMap<>();

    public void seHrani() {
        Zival.hranjenja++;
    }

    public void preganja(Zival druga) {
        Class mrBeast = druga.getClass();
        while(true){
            try {
                Zival.preganjanja.put(mrBeast.getSimpleName(), (Zival.preganjanja.get(mrBeast.getSimpleName()) != null ? Zival.preganjanja.get(mrBeast.getSimpleName()) : 0 ) + 1);
                mrBeast = mrBeast.getSuperclass();
            } catch(Exception e) { break;}
        }
    }

    public int steviloHranjenj() {
        return hranjenja;
    }

    public int steviloPreganjanj(Zival druga) {
        return Zival.preganjanja.get(druga.name()) != null ? Zival.preganjanja.get(druga.name()) : 0;
    }

    public static String name() {
        return "Zival";
    }
}