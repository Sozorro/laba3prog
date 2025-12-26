package items;

import enums.Color;

public class Muzzle {
    protected Belt belt = null;
    protected Color color;
    public Muzzle(Color color) {
        this.color = color;
    }
    public Color setColour(Color color) {
        this.color = color;
        return color;
    }
    public Color getColour() {
        return color;
    }
    public Muzzle setBelt(Belt belt) {
        this.belt = belt;
        return this;
    }
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        return false;
    }
}
