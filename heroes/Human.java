package heroes;

import enums.Emotion;
import enums.Sound;
import except.WrongObject;
import except.WrongString;
import interfaces.Observer;
import interfaces.SoundLivingCreatures;
import items.Atmosphere;

public class Human implements Observer, SoundLivingCreatures {
    protected final String name;
    protected int age;
    protected Emotion emotion = Emotion.NEUTRAL;
    protected Atmosphere atmosphere;
    
    public Human(Atmosphere atmosphere, String name, int age) {
        if (name == "" || age <= 0) throw new WrongString();
        this.atmosphere = atmosphere;
        this.name = name;
        this.age = age;
        if(atmosphere != null) {
            atmosphere.addHuman(this);
        }
    }
    
    @Override
    public void updateEmotion(Emotion emotion) {
        if (emotion == null) throw new WrongObject();
        this.emotion = emotion;
    }
    public int addAge(int n) {
        if (n <= 0) throw new WrongString();
        age += n;
        return age;
    }
    public String getName() {
        return name;
    }
    public int getAge() {
        return age;
    }
    public Atmosphere getAtmosphere() {
        return atmosphere;
    }
    public Emotion getEmotion() {
        return emotion;
    }
    @Override
    public void say(String s) {
        if (s.length() == 0) throw new WrongString();
        System.out.printf("%s: \"%s\"", name, s);
    }
    @Override
    public void makeSound(Sound sound) {
        if (sound == null) throw new WrongObject();
        System.out.println(sound.toString());
        
    }
    @Override
    public String toString() {
        return String.format("Human {name = \"%s\", age = %d}", name, age);
    }
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Human) || o == null) return false;
        Human t = (Human) o;
        return atmosphere == t.atmosphere && name == t.getName() && age == t.getAge();
    }
    @Override
    public int hashCode() {
        int r = name.hashCode() + atmosphere.hashCode();
        return r;
    }
}
