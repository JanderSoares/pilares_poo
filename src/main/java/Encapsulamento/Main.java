package Encapsulamento;

public class Main {
    public static void main(String[] args) {
        Heroi heroi=new Heroi();

        System.out.println("Vida do Heroi: "+heroi.imprimeVida());
        heroi.tomarDano(10);
        System.out.println("Vida do Heroi: "+heroi.imprimeVida());
    }
}
