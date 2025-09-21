public class Main {

    public static void main(String[] args) {
        Ensemble eA = new Ensemble("A");
        Ensemble eB = new Ensemble("B");

        String a, b, c, d, e, f;

        a = "a";
        b = "b";
        c = "c";
        d = "d";
        e = "e";
        f = "f";

        eA.addElements(a);
        eA.addElements(b);
        eA.addElements(c);

        
        eB.addElements(d);
        eB.addElements(e);
        eB.addElements(f);

        Ensemble eA_union_eB = eA.operationCartesienneBy(eB);
        System.out.println(eA_union_eB);
    }
}
