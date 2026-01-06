public class CarroEletrico extends Veiculo {
    public CarroEletrico(String id, String modelo) {
        super(id, modelo);
    }

    @Override
    public void realizarManutencao() {
        System.out.println("[CARRO ELÉTRICO] Diagnóstico de bateria e software concluído");
    };
}
