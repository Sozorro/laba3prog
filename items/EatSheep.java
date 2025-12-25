package items;

public class EatSheep {
    protected Atmosphere atmosphere;
    private boolean armor = false;
    public void setArmor() {
        armor = true;
    }
    public void removeArmor() {
        armor = false;
    }
    public boolean checkArmor() {
        return armor;
    }
}
