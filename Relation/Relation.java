import java.io.InvalidClassException;
import java.util.ArrayList;

import javax.management.InvalidAttributeValueException;
import javax.naming.SizeLimitExceededException;

import exeption.IncompatibleRelationExeption;
import exeption.InvalideTypeOfIndividu;

public class Relation {

    private String nom;
    private ArrayList<String> atributNames;
    private ArrayList<Domaine> atributDomaines;
    private ArrayList<Individu> individus;

    // constructeur
    public Relation(String nom) {
        this.nom = nom;
        this.atributNames = new ArrayList<>();
        this.atributDomaines = new ArrayList<>();
        this.individus = new ArrayList<>();
    }

    // add new colomne
    public void addNewColumn(String atributNames, Domaine columnDomaine) {

        // ajouté le nom du colomne et son domaine
        this.atributNames.add(atributNames);
        this.atributDomaines.add(columnDomaine);
    }

    // add individu , return null
    public void addIndividu(Individu individu) throws InvalideTypeOfIndividu, InvalidClassException, SizeLimitExceededException, InvalidAttributeValueException {
        // verifier si les types de chaque atribut de l"individu est dans le domaine de
        // chaque column
        ArrayList<Object> atributs = individu.getAtributs();
        if (atributs.size() != atributDomaines.size()) {
            throw new InvalideTypeOfIndividu("Nb de column individu et column relation diferent");
        }

        // verifier si les type des elements correspende
        for (int i = 0; i < atributs.size(); i++) {
            Domaine domaine = this.atributDomaines.get(i);
            Object atribut = atributs.get(i);

            //verifier si le dommaine peut contenier l'atribut
            if(!domaine.canContaintObject(atribut)) {
                try {
                    domaine.check(atribut);
                } catch (InvalidClassException e) {
                    String msg = "La CLASSE de l'atribut n°" + i + " n'est pas celle definite dans le domaine.";
                    throw new InvalidClassException(msg);
                } catch (SizeLimitExceededException e) {
                    String msg = "La TAILLE de l'atribut n°" + i + " n'est pas celle definite dans le domaine.";
                    throw new SizeLimitExceededException(msg);
                } catch (InvalidAttributeValueException e) {
                    String msg = "La VALEUR de l'atribut n°" + i + " n'est pas celle definite dans le domaine.";
                    throw new InvalidAttributeValueException(msg);
                }
                return;
            }
        }

        // ajouté l'individu dedans
        this.individus.add(individu);
    }

    // affichage de la relation sur la sortie principal
    public void show() {
        System.out.println("*** " + nom + " ***");
        for (int i = 0; i < atributNames.size(); i++) {
            System.out.print("---" + atributNames.get(i) + "---");
        }
        System.out.println();

        for (Individu individu : individus) {
            System.out.println(individu.toString());
        }
        System.out.println("individu :" + this.individus.size());
    }

    // //Cree une Relation union de 2 relation
    // public Relation union(Relation otherRelation) {
    // Relation relation = new Relation( "("+ this.nom + " - union - " +
    // otherRelation.nom + ")");
    // }

    public ArrayList<String> getNewAtributFromUnionWhith(Relation otherRelation) throws IncompatibleRelationExeption {

        // verifier si le nb de column des 2 relation son les meme
        if (this.atributNames.size() != otherRelation.atributNames.size()) {
            String msg = "Nb de column de la relation " + this.nom + "(" + this.atributNames.size()
                    + ") est diferent de Nb col de la relation + " + otherRelation.nom + "("
                    + otherRelation.atributNames.size() + ")";
            throw new IncompatibleRelationExeption(msg);
        }

        // si tout se passe bien on recupere les nom des column
        ArrayList<String> newAtributNames = new ArrayList<>();
        for (int i = 0; i < this.atributNames.size(); i++) {
            String thisAtr = atributNames.get(i);
            String otherAtr = otherRelation.getatributNames().get(i);
            String newAtr = "";
            if (thisAtr.equals(otherAtr)) {
                newAtr = thisAtr;
            } else {
                newAtr = thisAtr + " ou " + otherAtr;
            }
            newAtributNames.add(newAtr);
        }
        return newAtributNames;
    }

    // prendre le nb les nouvelle domaine d'une relation de 2 union
    public ArrayList<Domaine> getNewDomainesFromUnionWhith(Relation relation) throws IncompatibleRelationExeption {
        ArrayList<Domaine> otherDomaineList = relation.getatributDomaines();
        if (this.atributDomaines.size() != otherDomaineList.size()) {
            throw new IncompatibleRelationExeption("nb de domaine differente");
        }

        // ajouté les nouvelle domaine dans la liste de nouvelle domaine
        ArrayList<Domaine> newListDomaine = new ArrayList<>();
        for (int i = 0; i < this.atributDomaines.size(); i++) {
            Domaine newDomaine = this.atributDomaines.get(i).union(otherDomaineList.get(i));
            newListDomaine.add(newDomaine);
        }

        return newListDomaine;
    }

    public boolean content(Individu individu) {
        for (Individu idv : this.individus) {
            if (individu.equals(idv)) {
                return true;
            }
        }
        return false;
    }

    public Relation union(Relation otherRelation) throws IncompatibleRelationExeption, InvalideTypeOfIndividu {
        Relation relationUnion = new Relation("(" + this.nom + "union" + otherRelation.getNom() + ")");
        // initialiser les nom et domaine du novelle relation
        relationUnion.setAtributNames(this.getNewAtributFromUnionWhith(otherRelation));
        relationUnion.setAtributDomaines(this.getNewDomainesFromUnionWhith(otherRelation));

        // ajouté les individus pour l'union
        relationUnion.getIndividus().addAll(this.individus);
        for (Individu idv : otherRelation.getIndividus()) {
            if (!relationUnion.content(idv)) {
                try {
                    relationUnion.addIndividu(idv);
                } catch (InvalidClassException | SizeLimitExceededException | InvalidAttributeValueException
                        | InvalideTypeOfIndividu e) {
                    e.printStackTrace();
                }
            }
        }
        return relationUnion;
    }

    // comarer si les atribut
    public boolean equals(Relation othRelation) {
        // verifier si les atributs sont les meme
        if (this.atributDomaines.size() != othRelation.atributDomaines.size()
                || this.atributNames.size() != othRelation.atributNames.size()) {
            return false;
        }

        // verifier si les dommaine sont les meme
        for (int i = 0; i < this.atributNames.size(); i++) {
            if (!this.atributDomaines.get(i).equals(othRelation.getatributDomaines().get(i))
                    || !this.atributNames.get(i).equals(othRelation.getatributNames().get(i))) {
                return false;
            }
        }
        return true;
    }

    // prendre les elements intercection
    public Relation intercection(Relation otherRelation) {
        if (!this.equals(otherRelation)) {
            return new Relation("none");
        }

        Relation newRelation = new Relation(this.nom + " inter " + otherRelation.getNom());

        // copier les colone dans la nouvelle atribut
        for (int i = 0; i < this.atributNames.size(); i++) {
            newRelation.addNewColumn(this.atributNames.get(i), this.getatributDomaines().get(i));
        }

        // ajouter les individu qui sont uniquement dans A et dans B
        for (Individu indiv : this.individus) {
            if (otherRelation.content(indiv)) {
                try {
                    newRelation.addIndividu(indiv);
                } catch (InvalideTypeOfIndividu | InvalidClassException | SizeLimitExceededException | InvalidAttributeValueException e) {
                    e.printStackTrace();
                }
            }
        }

        return newRelation;
    }

    public Relation soustraction(Relation otherRelation) {
        if (!this.equals(otherRelation)) {
            return this.cloneWithIndividu();
        }

        Relation newRelation = this.clone();
        newRelation.setNom("(" + nom + " sous " + otherRelation.getNom() + ")");
        for (Individu indiv : individus) {
            if (!otherRelation.content(indiv)) {
                try {
                    newRelation.addIndividu(indiv);
                } catch (InvalideTypeOfIndividu | InvalidClassException | SizeLimitExceededException | InvalidAttributeValueException e) {
                    e.printStackTrace();
                }
            }
        }

        return newRelation;
    }

    // prendre la tab resultat d'une opearation car
    public Relation getRelationFromOpCartesienneWith(Relation otherRelation) {
        Relation newRelation = this.clone();
        newRelation.setNom("(" + nom + " * " + otherRelation.getNom() + ")");

        // ajouté les atributs de l'autre relation dans la nouvelle
        for (int i = 0; i < otherRelation.getatributDomaines().size(); i++) {
            String columnName = otherRelation.getatributNames().get(i);
            Domaine columnDomaine = otherRelation.getatributDomaines().get(i);
            newRelation.addNewColumn(columnName, columnDomaine);
        }

        return newRelation;
    }

    // Relation venant de l'operation cartetisien
    public Relation opCartesienne(Relation otherRelation) {
        Relation newRelation = getRelationFromOpCartesienneWith(otherRelation);

        // ajouter les individus fusionné

        for (Individu indv : this.individus) {
            for (Individu otherIndiv : otherRelation.getIndividus()) {
                Individu unionIndiv = indv.union(otherIndiv);
                try {
                    newRelation.addIndividu(unionIndiv);
                } catch (InvalideTypeOfIndividu | InvalidClassException | SizeLimitExceededException | InvalidAttributeValueException e) {
                    e.printStackTrace();
                }
            }
        }

        return newRelation;
    }

    public Relation clone() {
        Relation relation = new Relation(nom);
        relation.setAtributDomaines(((ArrayList)atributDomaines) );
        relation.setAtributNames(((ArrayList)atributNames));

        return relation;
    }

    public Relation cloneWithIndividu() {
        Relation newRelation = this.clone();
        newRelation.setIndividus(individus);
        return newRelation;
    }

    // getter
    public ArrayList<String> getatributNames() {
        return atributNames;
    }

    public ArrayList<Domaine> getatributDomaines() {
        return atributDomaines;
    }

    public ArrayList<Individu> getIndividus() {
        return individus;
    }

    public String getNom() {
        return nom;
    }

    public void setAtributNames(ArrayList<String> atributNames) {
        this.atributNames = atributNames;
    }

    public void setAtributDomaines(ArrayList<Domaine> atributDomaines) {
        this.atributDomaines = atributDomaines;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public void setIndividus(ArrayList<Individu> individus) {
        this.individus = individus;
    }
}