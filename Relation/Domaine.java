import java.util.ArrayList;

public class Domaine {
    private ArrayList<Class<?>> listeClasses;

    public Domaine()  {
        listeClasses = new ArrayList<>();
    }

    public void addType(Class<?> class1) {
        this.listeClasses.add(class1);
    }

    //verifier si le domaine contient une classe precise
    public boolean contentType(Class<?> class1) {
        return listeClasses.contains(class1);
    }

    //unire 2 domaine
    public Domaine union(Domaine otherDomaine) {
        Domaine newDomaine = new Domaine();
        //ajouté les elements de cette domaine dans la nouvelle 
        for(Class<?> class1 : listeClasses) {
            newDomaine.addType(class1);
        }

        //ajouté les classes unique de cette domaine   
        for(Class<?> class1 : otherDomaine.getListeClasses()){
            if(!newDomaine.contentType(class1)) {
                newDomaine.addType(class1);
            }
        }

        return newDomaine;
    }

    public boolean equals(Domaine otherDomaine) {
        if(this.getCard() != otherDomaine.getCard()) {
            return false;
        }

        //si le cardinal de chaque domaine sont donc les memes verifier si les contenus sont aussi les meme 
        for(int i = 0 ; i < this.getCard() ; i++) {
            if(!otherDomaine.contentType(this.getElement(i)) || !this.contentType(otherDomaine.getElement(i))) {
                return false;
            }
        }

        return true;
    }

    //getter
    public ArrayList<Class<?>> getListeClasses() {
        return listeClasses;
    }


    public Class<?> getElement(int index) {
        return this.listeClasses.get(index);    
    }

    public int getCard() {
        return listeClasses.size();
    }

    @Override 
    public String toString() {
        return this.listeClasses.toString();
    }
}
