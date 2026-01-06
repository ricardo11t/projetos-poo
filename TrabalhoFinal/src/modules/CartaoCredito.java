package modules;

public class CartaoCredito extends Pagamento {


    public void processarPagamento(double valor) {
        System.out.println("Desconto de 2% novo valor : " + (valor - valor * 0.02));

    }

}