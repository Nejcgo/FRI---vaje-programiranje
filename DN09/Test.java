
public class Test {
    public static void main(String[] args) {
        Zival zvav = new Zival();
        Plazilec plazko = new Plazilec();
        Medved bor = new Medved();
        Medved bobo = new Medved();
        Sesalec succ = new Sesalec();

        bor.seHrani();
        bobo.seHrani();
        bobo.seHrani();
        plazko.seHrani();
        zvav.seHrani();
        zvav.seHrani();

        System.err.println(zvav.steviloHranjenj());
        System.err.println(bor.steviloHranjenj());
        System.err.println(succ.steviloHranjenj());
        System.err.println(plazko.steviloHranjenj());
        System.err.println(bobo.steviloHranjenj());

        bor.preganja(zvav);
        plazko.preganja(bobo);
        plazko.preganja(bobo);

        System.out.println();

        System.out.println(plazko.steviloPreganjanj(zvav));
        System.out.println(bor.steviloPreganjanj(zvav));
    }
}