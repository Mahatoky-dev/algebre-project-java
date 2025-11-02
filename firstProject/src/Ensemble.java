import java.util.ArrayList;


public class  Ensemble {

    private String name;
    private ArrayList<Object> elements;

    // constructor
    public Ensemble(String name) {
        this.name = name;
        this.elements = new ArrayList<>();
    }

    // getter
    public ArrayList<Object> getElements() {
        return elements;
    }

    public String getName() {
        return name;
    }

    public boolean content(Object obj) {
        for (Object el : elements) {
            if (obj == el) {
                return true;
            }
        }
        return false;
    }

    // add elements
    public void addElements(Object el) {
        this.elements.add(el);
    }


    public Ensemble union(Ensemble b) {
        Ensemble newEnsemble = new Ensemble(name + " union " + b.name);

        // add all elements from this ensemble on new Ensemble
        for (Object el : elements) {
            newEnsemble.addElements(el);
        }

        // add all elements from ensembe b
        for (Object el : b.getElements()) {
            if (!newEnsemble.content(el)) {
                newEnsemble.addElements(el);
            }
        }

        return newEnsemble;
    }

    public Ensemble intersection(Ensemble b) {
        Ensemble intersectionEnsemble = new Ensemble(name + " inter " + b.getName());
        for (Object elA : elements) {
            for (Object elB : b.getElements()) {
                if (elA == elB) {
                    intersectionEnsemble.addElements(elA);
                }
            }
        }
        return intersectionEnsemble;
    }

    public Ensemble soustrateBy(Ensemble b) {
        Ensemble ensSoustrate = new Ensemble("(" + name + " soustrate by " + b.getName() + ")");
        for (Object elA : elements) {
            if (!b.content(elA)) {
                ensSoustrate.addElements(elA);
            }
        }
        return ensSoustrate;
    }

    // ----- Teste foncion static
    public static Ensemble soustrate(Ensemble a , Ensemble b) {
        Ensemble result = new Ensemble("result");
        ArrayList<Object> elementA = a.getElements();
        ArrayList<Object> elementB = b.getElements();

        for(Object ela : elementA) {
            boolean elaIsInB = false;
            for (Object elb : elementB) {
                if(ela == elb) {
                    elaIsInB = true;
                }
            }
            if(!elaIsInB) {
                result.addElements(ela);
            }
        }
        return result;
    }

    public Ensemble operationCartesienneBy(Ensemble b) {
        Ensemble ensSoustrate = new Ensemble("(" + name + " op cartz by " + b.getName() + ")");

        for (Object elA : elements) {
            for (Object elB : b.getElements()) {
                if (elA.getClass() == Ensemble.class && elB.getClass() != Ensemble.class) {
                    Ensemble ea = ((Ensemble) elA);
                    Ensemble sousEnsemble = new Ensemble("");
                    sousEnsemble = sousEnsemble.union(ea);
                    sousEnsemble.addElements(elB);
                    ensSoustrate.addElements(sousEnsemble);
                } else if (elA.getClass() != Ensemble.class && elB.getClass() == Ensemble.class) {
                    Ensemble eb = ((Ensemble) elB);
                    Ensemble sousEnsemble = new Ensemble("");
                    sousEnsemble = sousEnsemble.union(eb);
                    sousEnsemble.addElements(elA);
                    ensSoustrate.addElements(sousEnsemble);
                } else if (elA.getClass() == Ensemble.class && elB.getClass() == Ensemble.class) {
                    Ensemble ea = ((Ensemble) elA);
                    Ensemble eb = ((Ensemble) elB);
                    Ensemble sousEnsemble = ea.operationCartesienneBy(eb);
                    ensSoustrate.addElements(sousEnsemble);
                } else if(elA.getClass() == Ensemble.class && elB.getClass() == Ensemble.class) {

                }
                 else {
                    Ensemble sousEnsemble = new Ensemble("");
                    sousEnsemble.addElements(elA);
                    sousEnsemble.addElements(elB);
                    ensSoustrate.addElements(sousEnsemble);
                }

            }
        }
        return ensSoustrate;
    }

    @Override
    public String toString() {
        return elements.toString();
    }
}
