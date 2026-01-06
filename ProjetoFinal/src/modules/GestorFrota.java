public class GestorFrota {
    public static void main(String[] args) {
        Veiculo[] veiculos = new Veiculo[3];

        veiculos[0] = new Onibus("ONIBUS1", "Modelo Teste Onibus", 50);
        veiculos[1] = new CarroEletrico("CARROELETRICO1", "Modelo Teste Carro Elétrico");
        veiculos[2] = new BicicletaCompartilhada("BICICLETA1", "Modelo Teste Bicicleta");

        for (Veiculo veiculo : veiculos) {
            veiculo.realizarManutencao();
        }

        // fecharCaixa(veiculos[2]); // Isso causará um erro de compilação, pois o carro elétrico não implementa Tarifavel

        veiculos[0].abastecer();
        veiculos[2].abastecer(50);
    }

    public void fecharCaixa(Tarifavel item) {
        item.calcularTarifa();
    }
}
