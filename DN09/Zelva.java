import java.util.HashMap;

public class Zelva {
    public static int hranjenja = 0;
    public static HashMap<String, Integer> preganjanja;

    public void seHrani() {
        Zival.hranjenja++;
        Plazilec.hranjenja++;
        Zelva.hranjenja++;
    }

    public void preganja(Zival druga) {
        Zival.preganjanja.put(druga.toString(), (Zival.preganjanja.get(druga.toString()) != null ? Zival.preganjanja.get(druga.toString()) : 0 ) + 1);
    }

    public int steviloHranjenj() {
        return hranjenja;
    }

    public int steviloPreganjanj(Zival druga) {
        return Zival.preganjanja.get(druga.toString()) != null ? Zival.preganjanja.get(druga.toString()) : 0;
    }

    @Override
    public String toString() {
        return "Zelva";
    }
}