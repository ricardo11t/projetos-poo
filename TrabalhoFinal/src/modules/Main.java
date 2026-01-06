package modules;

public class Main {
    public static void main(String[] args) {
        Produto p1 = new Produto("Geladeira", 2899.99 , 4);
        System.out.println(p1.getNome());
        System.out.println(p1.getPreco());
        System.out.println(p1.getQuantidadeEmEstoque());
        p1.aplicarDesconto(40);
        System.out.println(p1.getPreco());

        Animal[] animais = { new Cachorro (), new Gato () } ;
        for (Animal animal: animais) {
            animal.fazerSom();
        }

        Forma[] formas = { new Retangulo (6,6) , new Circulo (2) };
        for (Forma forma: formas) {
            System.out.println(forma.calcularArea());
        }

        Impressora i1 = new Impressora();
        Foto f1 = new Foto();
        Relatorio r1 = new Relatorio();
        i1.executar(f1);
        i1.executar(r1);

        Calculadora c1 = new Calculadora();
        c1.somar(2, 3);
        c1.somar(3, 7, 8);
        c1.somar(3.5, 4.5);
        System.out.println(c1.somar(2, 3));
        System.out.println(c1.somar(3, 7, 8));
        System.out.println(c1.somar(3.5, 4.5));

        CartaoCredito cc1 = new CartaoCredito();
        pagar(cc1);
        Boleto b1 = new Boleto();
        pagar(b1);

        SmartTv tv1 = new SmartTv();
        tv1.ligar();
        tv1.conectarWifi();

        Computador comp1 = new Computador(new PlacaMae(), new Processador(), new MemoriaRam());
        comp1.exibirConfiguracao();

        Livro l1 = new Livro("001", "POO", "Ricardao");
        l1.emprestar();
        l1.devolver();

        DVD d1 = new DVD("002", "Filme", "2h 28m");
        // d1.emprestar(); // Isso causaria um erro de compilação
    }

    public static void pagar (Pagamento pagamento) {
        pagamento.processarPagamento(100);
    }
}
