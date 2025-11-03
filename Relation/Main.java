import java.io.InvalidClassException;
import javax.management.InvalidAttributeValueException;
import javax.naming.SizeLimitExceededException;

import exeption.InvalideTypeOfIndividu;
import exeption.InvalideTypeOfOjbectExeption;

public class Main {
    public static void main(String[] args) throws InvalideTypeOfOjbectExeption {
        // initialisation du relation
        Relation personne = new Relation("Personne");
        Relation alikias = new Relation("Chien");

        // initialisation des dommaine de chaque atribut
        Domaine ageDomaine = new Domaine();
        Type ageType = new Type(Integer.class,99);
        ageType.addPossibleValues(Integer.valueOf(10));
        ageType.addPossibleValues(Integer.valueOf(15));

        Type ageType2 = new Type(Integer.class,40);
        ageType2.addPossibleValues(Integer.valueOf(177));


        Domaine nomDomaine = new Domaine();
        nomDomaine.addType(new Type(String.class, 99));
        ageDomaine.addType(ageType);
        ageDomaine.addType(ageType2);

        personne.addNewColumn("nom", nomDomaine);
        personne.addNewColumn("age", ageDomaine);
        alikias.addNewColumn("nom", nomDomaine);
        alikias.addNewColumn("age", ageDomaine);

        // ajout d'un individu dans la relation
        Individu olona = new Individu();
        olona.addAtributs("Mahatoky");
        olona.addAtributs(15);

        Individu olona2 = new Individu();
        olona2.addAtributs("Rasoa");
        olona2.addAtributs(10);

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

        } catch (InvalideTypeOfIndividu | InvalidClassException | SizeLimitExceededException | InvalidAttributeValueException e) {
            e.printStackTrace();
        }


        Relation olonALikia = personne.opCartesienne(alikias);
        olonALikia.show();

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