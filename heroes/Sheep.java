package heroes;

import java.util.ArrayList;

import items.Atmosphere;
import enums.Sound;
import except.WrongString;
import interfaces.SoundLivingCreatures;
import items.EatSheep;
import items.Muzzle;

public class Sheep implements SoundLivingCreatures{
    protected Atmosphere atmosphere;
    protected ArrayList<WardenSheepAndRose> watcher = new ArrayList<>();
    protected Sound nowSound = Sound.NEUTRAL;
    protected final String name;
    private Muzzle muzzle = null;

    public Sheep(Atmosphere atmosphere, String name) {
        if (name == "") {
            throw new WrongString("Недопустимое имя для Sheep");
        }
        this.atmosphere = atmosphere;
        this.name = name;
        if(atmosphere != null) {
            atmosphere.addSheep(this);
        }
    }

    @Override
    public void say(String s) {
        for(String word : s.split(" ")) System.out.print("б" + "е".repeat(word.length()) + " ");
        System.out.println();
    }
    @Override 
    public void makeSound(Sound sound) {
        if (sound == null) {
            throw new WrongString("Недопустимый звук озвучивания");
        }
        System.out.println("Овца издаёт звук: " + sound.name());
    }

    public Sound moveJail() { //Jail - тюрьма
        nowSound = Sound.AGGRESSION;
        makeSound(nowSound);
        return nowSound;
    }
    public Sound setMuzzle(Muzzle muzzle) {
        this.muzzle = muzzle;
        nowSound = Sound.AGGRESSION;
        makeSound(nowSound);
        return nowSound;
    }
    public Muzzle checkMuzzle() {
        makeSound(nowSound);
        return muzzle;
    }
    public Sound eat(EatSheep food) {
        if (food == null) {
            throw new WrongString("Передано null в место еды, попробуйте другой объект");
        }
        if (food instanceof Rose && watcher.size() != 0) {
            for(int i = 0; i < watcher.size(); ++i) {
                watcher.get(i).sheepEatRose(this);
            }
            return nowSound;
        }
        food = null;
        nowSound = Sound.SLURPING;
        makeSound(nowSound);
        return nowSound;
    }
    public Sound addWatcher(WardenSheepAndRose warden) {
        watcher.add(warden);
        makeSound(nowSound);
        return nowSound;
    }
    public void removeWatcher(WardenSheepAndRose warden) {
        watcher.remove(warden);
    }
    public Sound walk() {
        nowSound = Sound.NEUTRAL;
        makeSound(nowSound);
        return nowSound;
    }
    public Sound checkSound() {
        makeSound(nowSound);
        return nowSound;
    }
    public String getName() {
        return name;
    }
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Sheep) || o == null) return false;
        Sheep t = (Sheep) o;
        return atmosphere == t.atmosphere && name == t.getName();
    }
}
