package heroes;

import java.util.ArrayList;
import items.Atmosphere;

//solid VSE OSHIBKI RAZOBRAT

public class Frends {
    protected ArrayList<Human> humans = new ArrayList<Human>();
    protected Atmosphere atmosphere;
    public Frends(Atmosphere atmosphere) {
        this.atmosphere = atmosphere;
    }
    public Frends(Atmosphere atmosphere, Human... frends) {
        this.atmosphere = atmosphere;
        for(int i = 0; i < frends.length; ++i) {
            this.humans.add(frends[i]);
        }
    }
    public Atmosphere getAtmosphere() {
        return atmosphere;
    }
    public void addFrend(Human human) {
        humans.add(human);
    }
    public void addFrend(Human... frends) {
        for(int i = 0; i < frends.length; ++i) {
            this.humans.add(frends[i]);
        }
    } 
    public void removeFrend(Human human) {
        humans.remove(human);
    }
    public void removeAllFrends() {
        humans.clear(); 
    }
    public ArrayList<Human> getFrends() {
        return humans;
    }  
    public void mergeFrends(Frends frends) {
        ArrayList<Human> humans = frends.getFrends();
        for(int i = 0; i < humans.size(); ++i) {
            this.humans.add(humans.get(i));
        }
    }    
}
