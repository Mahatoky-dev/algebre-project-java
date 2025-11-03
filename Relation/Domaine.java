import java.io.InvalidClassException;
import java.util.ArrayList;

import javax.management.InvalidAttributeValueException;
import javax.naming.SizeLimitExceededException;

public class Domaine {
    private ArrayList<Type> types;

    public Domaine() {
        types = new ArrayList<>();
    }

    public void addType(Type type) {
        //verifier si le type d'element est deja dans les types
        for (int i = 0 ; i < this.types.size();i++) {
            if(this.types.get(i).equals(type)) {
                Type unionType = types.get(i).union(type);
                this.types.set(i, unionType);
                return;
            }
        }
        this.types.add(type);
    }

    // verifier si le domaine contient une classe precise
    public boolean contentType(Type type) {
        return types.contains(type);
    }

    // verifier si un objet est dans le domaine
    public boolean canContaintObject(Object object) {
        for (Type type : types) {
            if (type.isTypeOf(object)) {
                return true;
            }
        }
        return false;
    }

    // unire 2 domaine
    public Domaine union(Domaine otherDomaine) {
        Domaine newDomaine = new Domaine();
        // ajouté les elements de cette domaine dans la nouvelle
        for (Type type : types) {
            newDomaine.addType(type);
        }

        // ajouté les classes unique de cette domaine
        for (Type type : otherDomaine.getTypes()) {
            if (!newDomaine.contentType(type)) {
                newDomaine.addType(type);
            } else {
                newDomaine.addType(type);
            }
        }

        return newDomaine;
    }

    public boolean equals(Domaine otherDomaine) {
        if (this.getCard() != otherDomaine.getCard()) {
            return false;
        }

        // si le cardinal de chaque domaine sont donc les memes verifier si les contenus
        // sont aussi les meme
        for (int i = 0; i < this.getCard(); i++) {
            if (!otherDomaine.contentType(this.getElement(i)) || !this.contentType(otherDomaine.getElement(i))) {
                return false;
            }
        }

        return true;
    }

    public void check(Object atribut) throws InvalidClassException , SizeLimitExceededException , InvalidAttributeValueException {
        Type typeCoresp = null;
        for (Type type : this.types) {
            if(type.classIsValideFor(atribut)) {
                typeCoresp = type;
                break;
            }
        }
        if(typeCoresp == null) {
            throw new InvalidClassException("La classe de l'atribut '"+ atribut.toString() +"'   est invalide.");
        } else if(!typeCoresp.sizeIsValideFor(atribut)) {
            throw new SizeLimitExceededException("La taille de l'atribut '"+ atribut.toString() +"'  est invalide.");
        } else if(!typeCoresp.valueOfObjectIsOnTheValuesOfType(atribut)) {
            throw new InvalidAttributeValueException("La valeur de l'atribut "+ atribut.toString()+ " est invalide");
        }
    }

    // getter
    public ArrayList<Type> getTypes() {
        return types;
    }

    public Type getElement(int index) {
        return this.types.get(index);
    }

    public int getCard() {
        return types.size();
    }

    @Override
    public String toString() {
        return this.types.toString();
    }
}
