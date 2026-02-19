package Abstracao;

public class Main {
    public static void main(String[] args) {
        Carro carro=new Carro();
        carro.buzina();
        carro.acelerar();

        System.out.println("Teste");
        carro.buzina();
    }
}
