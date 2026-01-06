package modules;

public class Retangulo extends Forma{

    private double base;
    private double altura;

    public Retangulo (double base , double altura) {
        this.base = base;
        this.altura = altura;
    }

   public double calcularArea(){
        return this.base * this.altura;
    }


}
