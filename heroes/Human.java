package heroes;

import enums.Emotion;
import enums.Sound;
import interfaces.Observer;
import interfaces.SoundLivingCreatures;
import items.Atmosphere;

public class Human implements Observer, SoundLivingCreatures {
    protected final String name;
    protected int age;
    protected Emotion emotion = Emotion.NEUTRAL;
    protected Atmosphere atmosphere;
    
    public Human(Atmosphere atmosphere, String name, int age) {
        this.atmosphere = atmosphere;
        this.name = name;
        this.age = age;
        if(atmosphere != null) {
            atmosphere.addHuman(this);
        }
    }
    
    @Override
    public void updateEmotion(Emotion emotion) {
        this.emotion = emotion;
    }
    public int addAge(int n) {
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
        System.out.printf("%s: \"%s\"", name, s);
    }
    @Override
    public void makeSound(Sound sound) {
        System.out.println(sound.toString());
        
    }
    @Override
    public String toString() {
        return String.format("Human {name = \"%s\", age = %d}", name, age);
    }
}
