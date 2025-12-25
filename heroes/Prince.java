package heroes;

import items.Atmosphere;


public class Prince extends WardenSheepAndRose{
    public Prince(Atmosphere atmosphere, String name, int age) {
        super(atmosphere, name, age);
        if(atmosphere != null) {
            atmosphere.addPrince(this);
        }
    }
    
}
