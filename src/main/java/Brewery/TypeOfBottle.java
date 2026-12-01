package Brewery;

public enum TypeOfBottle {

    GLASS_BOTTLE,
    CAN,
    KEG;

    public boolean canBeBottled() {
        return this !=KEG;
    }

    public String displayName() {
        return name().toLowerCase().replace("-", " ");
        }
    }

