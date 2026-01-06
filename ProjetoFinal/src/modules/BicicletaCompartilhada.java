public class BicicletaCompartilhada extends Veiculo implements Tarifavel {

    public BicicletaCompartilhada(String id, String modelo) {
        super(id, modelo);
    }

    @Override
    public void realizarManutencao() {
        System.out.println("[BICICLETA] Lubrificação de corrente e ajuste de freios v-brake");
    }

    @Override
    public double calcularTarifa() {
        return 2.00;
    }
    
    @Override
    public void processarPagamento(double valor) {
        System.out.println("[BICICLETA] Pagamento de R$ " + String.format("%.2f", valor) + " processado");
    }

    @Override
    public void abastecer() {
        System.out.println("[BICICLETA] Bicicleta não necessita abastecimento químico");
    }
    
    @Override
    public void abastecer(double quantidade) {
        System.out.println("[BICICLETA] Bicicleta não necessita abastecimento químico. Parâmetro ignorado: " + quantidade);
    }
}