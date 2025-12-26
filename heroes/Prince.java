package heroes;

import items.Atmosphere;


public class Prince extends WardenSheepAndRose{
    public Prince(Atmosphere atmosphere, String name, int age) {
        super(atmosphere, name, age);
        if(atmosphere != null) {
            atmosphere.addPrince(this);
        }
    }
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Prince) || o == null) return false;
        Prince t = (Prince) o;
        return atmosphere == t.atmosphere && name == t.getName() && age == t.getAge();
    }
}
