package heroes;

import java.util.Random;

import enums.Color;
import enums.Emotion;
import except.WrongObject;
import items.Belt;
import items.Muzzle;

public class Storyteller extends Human {
    private static Storyteller storyteller;

    private Storyteller(String name) {
        super(null, name, 10000);
    }
    @Override
    public void say(String s) {
        System.out.printf("-\"%s\"%n",s);
    }

    public static Storyteller getStoryteller(String name) {
        if (storyteller == null) {
            storyteller = new Storyteller(name);
            return storyteller;
        }
        else {
            System.out.println("В истории уже есть рассказчик - " + name);
            return storyteller;
        }
    }
    public Muzzle paintBelt(Muzzle muzzle, Color color) {
        if (color == null) throw new WrongObject("Цвет не может быть null");
        muzzle = muzzle.setBelt(new Belt(color));
        return muzzle;
    }
    public Muzzle paintMuzzle(Color color) {
        if (color == null) throw new WrongObject("Цвет не может быть null");
        if (this.emotion == Emotion.CRY) {
            System.out.println("Я плакал, поэтому слёзы заливали тетрадь и размывали рисунок");
            return null;
        }
        if (this.emotion == Emotion.FUN) {
            Color[] list = {Color.RED, Color.BLUE, Color.GREEN, Color.BLACK, Color.WHITE, Color.BROWN};
            Color col = list[new Random().nextInt(list.length)];
            System.out.println("У меня хорошее настроение, поэтому хочу сегодня взять " + col.name() + " карандаш");
            return new Muzzle(col);
        }
        return new Muzzle(color);
    }
    public void goToFrends(Frends frends) {
        if (atmosphere.getBodies().size() == 0) {
            this.emotion = Emotion.SOLACE; //утешение
            System.out.println("Всё хорошо, я просто устал...");
        }
        else {
            this.emotion = Emotion.CRY;
            System.out.println("Он не вернулся на свою планету, его больше нет...");
        }
    }
}
