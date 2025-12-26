package items;
import enums.Color;

public class Belt {
    protected Color color;
    public Belt(Color color) {
        this.color = color;
    }
    public Color setColour(Color color) {
        this.color = color;
        return color;
    }
    public Color getColour() {
        return color;
    }
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        return false;
    }
}
