import java.util.ArrayList;

public class Individu {

    private ArrayList<Object> atributs;

    public Individu() {
        this.atributs = new ArrayList<>();
    }

    // add element into atribut
    public void addAtributs(Object atr) {
        this.atributs.add(atr);
    }

    // prendre toute les types des atributs
    public ArrayList<Class<?>> getAllTypeOfAtributs() {
        ArrayList<Class<?>> typeOfAllAtribut = new ArrayList<>();
        for (Object atr : atributs) {
            typeOfAllAtribut.add(atr.getClass());
        }
        return typeOfAllAtribut;
    }

    // getter
    public ArrayList<Object> getAtributs() {
        return atributs;
    }

    @Override
    public String toString() {
        String str = "---";
        for (Object object : atributs) {
            str += object.toString() + "---";
        }
        return str;
    }

    public boolean equals(Individu otherIndividu) {
        if(this.atributs.size() != otherIndividu.getAtributs().size()) {
            return false;
        }

        for(int i = 0 ; i < this.atributs.size() ;i++) {
            if(!this.atributs.get(i).toString().equals(otherIndividu.getAtributs().get(i).toString())) {
                return false;
            }
        }
        return true;
    }

    public Individu union(Individu otherIndividu) {
        Individu newIndiv = this.clone();

        //ajoté les atributs de l'autre individu dans la nouvelle 
        for (Object obj : otherIndividu.getAtributs()){
            newIndiv.addAtributs(obj);
        }

        return newIndiv;
    }

    public Individu clone() {
        Individu individu = new Individu();
        individu.setAtributs(((ArrayList<Object>)atributs.clone()));
        return individu;
    }

    public void setAtributs(ArrayList<Object> atributs) {
        this.atributs = atributs;
    }
}
