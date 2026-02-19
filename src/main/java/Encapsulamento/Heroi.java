package Encapsulamento;

public class Heroi {
    private int vida=100;
    public void tomarDano(int dano){
        if(dano>0){
            vida=vida-dano;
        }
        if(vida<0){
            vida=0;
            System.out.println("Heroi morreu.");
        }
    }
    public int imprimeVida(){
        return vida;
    }
}
