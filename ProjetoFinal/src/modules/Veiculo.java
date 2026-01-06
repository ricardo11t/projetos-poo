public abstract class Veiculo {
    private String id;
    private String modelo;
    private double nivelEnergia;

    public Veiculo(String id, String modelo) {
        this.id = id;
        this.modelo = modelo;
        this.nivelEnergia = 50;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public double getNivelEnergia() {
        return nivelEnergia;
    }

    public void setNivelEnergia(double nivelEnergia) {
        if (nivelEnergia < 0) {
            this.nivelEnergia = 0;
        } else if (nivelEnergia > 100) {
            this.nivelEnergia = 100;
        } else {
            this.nivelEnergia = nivelEnergia;
        }
    }

    public abstract void realizarManutencao();

    public void abastecer() {
        setNivelEnergia(100);
        System.out.println("Veículo " + id + " abastecido completamente.");
    }

    public void abastecer(double quantidade) {
        double novoNivel = this.nivelEnergia + quantidade;
        setNivelEnergia(novoNivel);
        System.out.println("Veículo " + id + " abastecido com " + quantidade + "%. Nível atual: " + nivelEnergia + "%");
    }
}
