package Heranca;

public class Mago extends Personagem{
    private int mana;

    public void bolaFogo(){
        mana=mana-10;
        System.out.println("Lançar bola de fogo.");
    }
}
