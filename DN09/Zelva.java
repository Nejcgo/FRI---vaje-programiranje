import java.util.HashMap;

public class Zelva extends Plazilec {
    public static int hranjenja = 0;
    public static HashMap<String, Integer> preganjanja = new HashMap<>();

    @Override
    public void seHrani() {
        Zival.hranjenja++;
        Plazilec.hranjenja++;
        Zelva.hranjenja++;
    }

    @Override
    public void preganja(Zival druga) {
        Class mrBeast = druga.getClass();
        while(true){
            try {
                Zelva.preganjanja.put(mrBeast.getSimpleName(), (this.preganjanja.get(mrBeast.getSimpleName()) != null ? this.preganjanja.get(mrBeast.getSimpleName()) : 0 ) + 1);
                mrBeast = mrBeast.getSuperclass();
            } catch(Exception e) { break;}
        }
    }

    @Override
    public int steviloHranjenj() {
        return hranjenja;
    }

    @Override
    public int steviloPreganjanj(Zival druga) {
        return Zelva.preganjanja.get(druga.name()) != null ? Zelva.preganjanja.get(druga.name()) : 0;
    }

    public static String name() {
        return "Zelva";
    }
}