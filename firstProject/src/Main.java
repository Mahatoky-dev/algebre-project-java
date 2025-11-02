import java.util.Arrays;
public  class Main {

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

        eB.addElements(c);
        eB.addElements(e);
        eB.addElements(f);

        int g = 1, h = 2, i = 3;
        Ensemble eC = new Ensemble("number Ensemble");
        eC.addElements(g);
        eC.addElements(h);
        eC.addElements(i);

        Ensemble eA_union_eB = eA.operationCartesienneBy(eB);
        Ensemble newEnsemble = eA_union_eB.operationCartesienneBy(eC);

        System.out.println(Ensemble.soustrate(eA, eB));

        Integer[] afr = new Integer[10];
        System.out.println(Arrays.toString(afr));

    }
}