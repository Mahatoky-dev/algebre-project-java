import java.util.concurrent.ExecutionException;

import exeption.IncompatibleRelationExeption;
import exeption.IncompatibleValueExeption;
import exeption.InvalideTypeOfIndividu;

public class Main {
    public static void main(String[] args) {
        // initialisation du ration
        Relation personne = new Relation("Personne");
        Relation alikias = new Relation("Chien");

        // initialisation des dommaine de chaque atribut
        Domaine ageDomaine = new Domaine();
        Domaine nomDomaine = new Domaine();
        nomDomaine.addType(String.class);
        ageDomaine.addType(Integer.class);

        personne.addNewColumn("nom", nomDomaine);
        personne.addNewColumn("age", ageDomaine);
        alikias.addNewColumn("nom", nomDomaine);
        alikias.addNewColumn("age", ageDomaine);

        // ajout d'un individu dans la relation
        Individu olona = new Individu();
        olona.addAtributs("Mahatoky");
        olona.addAtributs(19);
        Individu olona2 = new Individu();
        olona2.addAtributs("Rasoa");
        olona2.addAtributs(19);

        Individu alikia = new Individu();
        alikia.addAtributs("Roxy");
        alikia.addAtributs(4);
        Individu alikia2 = new Individu();
        alikia2.addAtributs("Candy");
        alikia2.addAtributs(3);

        try {
            personne.addIndividu(olona);
            personne.addIndividu(olona2);
            alikias.addIndividu(alikia);
            alikias.addIndividu(alikia2);

            // System.out.println(olona.union(alikia));

        } catch (InvalideTypeOfIndividu e) {
            e.printStackTrace();
        }

        // // try {
        // Relation olonALikia = personne.opCartesienne(alikias);
        // olonALikia.show();
        // // } catch (IncompatibleRelationExeption | InvalideTypeOfIndividu e) {
        // // e.printStackTrace();
        // // }
        try {
            Type type = new Type(String.class,6);
            type.addPossibleValues("Pirina");
            type.addPossibleValues("Votavo");
            System.out.println(type);
            System.out.println(type.isTypeOf("Pirin"));
        } catch (Exception e) {
            e.printStackTrace();
        }

    }
}