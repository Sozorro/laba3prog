package heroes;

import java.util.ArrayList;

import except.WrongObject;
import items.Atmosphere;

//solid VSE OSHIBKI RAZOBRAT

public class Frends {
    protected ArrayList<Human> humans = new ArrayList<Human>();
    protected Atmosphere atmosphere;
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
        if (human == null) throw new WrongObject();
        for(int i = 0; i < humans.size(); ++i) {
            try {
                if (humans.get(i).equals(human)) throw new WrongObject("Человек с именем" + humans.get(i).getName() + "уже есть в компании");
                humans.add(human);
            }
            catch(WrongObject ext) {
                System.out.println(ext);
            }
        }
    }
    public void addFrend(Human... newfrends) {
        if (newfrends.length == 0) throw new WrongObject();
        for(int i = 0; i < newfrends.length; ++i) {
            for(int j = 0; j < humans.size(); ++j) {
                try {
                    if (humans.get(j).equals(newfrends[i])) throw new WrongObject("Человек с именем" + humans.get(j).getName() + "уже есть в компании");
                    this.humans.add(newfrends[i]);
                }
                catch(WrongObject ext) {
                    System.out.println(ext);
                }
            }
        }
    } 
    public void removeFrend(Human human) {
        if (human == null) throw new WrongObject();
        try {
            int size = humans.size();
            for(int i = 0; i < humans.size(); ++i) {
                if (humans.get(i).equals(human)) {
                    humans.remove(human);
                    break;
                }
            }
            if (size == humans.size())
            throw new WrongObject("Человек с именем" + human.getName() + "не найден");
        }
        catch(WrongObject ext) {
            System.out.println(ext);
        }
    }
    public void removeAllFrends() {
        humans.clear(); 
    }
    public ArrayList<Human> getFrends() {
        return humans;
    }  
    public void mergeFrends(Frends frends) {
        if (frends == null) throw new WrongObject();
        ArrayList<Human> newfrends = frends.getFrends();
        for(int i = 0; i < newfrends.size(); ++i) {
            for(int j = 0; j < humans.size(); ++j) {
                try {
                    if (humans.get(j).equals(newfrends.get(i))) throw new WrongObject("Человек с именем" + humans.get(j).getName() + "уже есть в компании");
                    humans.add(newfrends.get(i));
                }
                catch(WrongObject ext) {
                    System.out.println(ext);
                }
            }
        }
    }    
}
