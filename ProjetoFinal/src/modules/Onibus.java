public class Onibus extends Veiculo implements Tarifavel {
    int capacidadePassageiros;

    public Onibus(String id, String modelo, int capacidadePassageiros) {
        super(id, modelo);
        this.capacidadePassageiros = capacidadePassageiros;
    }

    public int getCapacidadePassageiros() {
        return capacidadePassageiros;
    }

    public void setCapacidadePassageiros(int capacidadePassageiros) {
        this.capacidadePassageiros = capacidadePassageiros;
    }

    @Override
    public void realizarManutencao() {
        System.out.println("[ÔNIBUS] Manutenção de motor diesel e freios pneumáticos realizada");
    };

    @Override
    public double calcularTarifa() {
        return 4.50;
    }

    @Override
    public void processarPagamento(double valor) {
        System.out.println("[ÔNIBUS] Pagamento de R$ " + String.format("%.2f", valor) + " processado");
    };

    @Override
    public void abastecer() {
        super.abastecer();
        System.out.println("Ônibus " + getId() + " abastecido completamente.");
    };
}