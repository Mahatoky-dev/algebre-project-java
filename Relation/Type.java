import java.util.ArrayList;
import exeption.InvalideTypeOfOjbectExeption;

//ce classe permet d'instentié les types comme Number , Interger , toute instance des classes possible .
//La taille peut etre definite
//Les valeur possible peuvent eux aussi etre definite

public class Type {
    private Class<?> class1;
    private Integer size;
    private Integer secondSize;
    private ArrayList<Object> values;

    public Type(Class<?> class1) {
        this.class1 = class1;
    }

    public Type(Class<?> class1, Integer size) {
        this.class1 = class1;
        this.size = size;
    }

    public Type(Class<?> class1, Integer size, Integer secondeSize) {
        this.class1 = class1;
        this.size = size;
        this.secondSize = secondeSize;
    }

    public void addPossibleValues(Object object) throws InvalideTypeOfOjbectExeption {
        // levé une exeption si le type de l'ojet ajouté est diferente de celle definite
        // dans type
        if (!classIsValideFor(object)
                || !sizeIsValideFor(object)) {
            throw new InvalideTypeOfOjbectExeption("L'objet ajouté ne remplie pas les condition!");
        }

        if (this.values == null) {
            this.values = new ArrayList<>();
        }

        this.values.add(object);
    }

    // verifier si un Objet remplie les conditions du type
    public boolean classIsValideFor(Object object) {
        return this.class1 == object.getClass();
    }

    // verifier la taille
    public boolean sizeIsValideFor(Object object) {
        if (size == null) {
            return true;
        }

        // verifier la tallle si c'est un string
        if (object.getClass() == String.class &&
                ((String) object).length() <= size) {
            return true;
        }

        // s'il sagit d'un integer verifier si la taille de l'integer , le nb de chiffer
        // est valide
        if (object.getClass() == Integer.class &&
                ((Integer) object).toString().length() <= size) {
            return true;
        }

        // s'il sagi d'un double
        if (object.getClass() == Double.class) {
            Double objDouble = (Double) object;
            String[] doubleSeparates = objDouble.toString().split("[.]");
            int entierNumber = String.valueOf(objDouble.intValue()).length();
            int afterVirgulNumber = (doubleSeparates.length == 2) ? doubleSeparates[1].length() : 0;

            if (entierNumber <= size) {
                if (secondSize == null) {
                    return true;
                } else if (afterVirgulNumber <= secondSize) {
                    return true;
                }
            }
        }
        return false;
    }

    // valeur is valide
    public boolean valueOfObjectIsOnTheValuesOfType(Object object) {
        if (values == null) {
            return true;
        }

        if (this.values != null) {
            for (Object val : this.values) {
                if (val.equals(object)) {
                    return true;
                }
            }
        }
        return false;
    }

    // verifier si un objet remplie toute les condition de ce type
    public boolean isTypeOf(Object object) {
        return classIsValideFor(object) && sizeIsValideFor(object) && valueOfObjectIsOnTheValuesOfType(object);
    }

    @Override
    public String toString() {
        String classeName = this.class1.getName();
        String sizeDesc = (size == null) ? "NON Definit" : size.toString();
        String secondeSizeDesc = (secondSize == null) ? "NON Definit" : secondSize.toString();
        String valuesPossible = (values == null) ? "NON Definit" : values.toString();

        String typeString = "Classe : ".concat(classeName).concat("\n");
        typeString = typeString.concat("Size : ".concat(sizeDesc).concat("\n"));
        typeString = typeString.concat("Seconde Size : ".concat(secondeSizeDesc).concat("\n"));
        typeString = typeString.concat("Values : ".concat(valuesPossible).concat("\n"));

        return typeString;
    }

    public Type union(Type other) {
        if(other.getClass1() != this.class1) {
            return this;
        }
        Integer size;
        Integer secondSize;

        if(this.size == null || 
            this.size != null && other.size != null && this.size <= other.size) {
            size = other.getSize();
        } else {
            size = this.size;
        }

        if(this.secondSize == null || 
            this.secondSize != null && other.secondSize != null && this.secondSize <= other.secondSize) {
            secondSize = other.getSecondSize();
        } else {
            secondSize = this.secondSize;
        }

        Type newType = new Type(class1, size, secondSize);
        if(this.values != null) {
            for (Object object : values) {
                try {
                    newType.addPossibleValues(object);
                } catch (InvalideTypeOfOjbectExeption e) {
                    e.printStackTrace();
                }
            }
        }
        if(other.values != null) {
            for (Object object : other.getValues()) {
                try {
                    newType.addPossibleValues(object);
                } catch (InvalideTypeOfOjbectExeption e) {
                    e.printStackTrace();
                }
            }
        }
        return newType;

    }

    @Override
    public boolean equals(Object o) {
        if (o.getClass() != Type.class) {
            return false;
        }
        Type other = (Type) o;
        if (other.getClass1() == this.getClass1()) {
            return true;
        }
        return false;
    }

    public Class<?> getClass1() {
        return class1;
    }

    public Integer getSecondSize() {
        return secondSize;
    }

    public Integer getSize() {
        return size;
    }

    public ArrayList<Object> getValues() {
        return values;
    }
}