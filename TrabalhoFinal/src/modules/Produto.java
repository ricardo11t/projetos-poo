package modules;

public class Produto {

    private String nome;
    private double preco;
    private int quantidadeEmEstoque;

    public Produto(String nome, double preco , int quantidadeEmEstoque) {
        this.nome = nome;
        this.preco = preco;
        this.quantidadeEmEstoque = quantidadeEmEstoque;
    }
    public String getNome(){
        return this.nome;
    }
    public void setNome(String nome) {
        this.nome=nome;
    }
    public double getPreco() {
        return this.preco;
    }
    public void setPreco(double preco) {
        if (preco <= 0) {
            System.out.println(" não é possivel alterar o preço com valor negativo");
            return;
        }else {
            this.preco = preco;
            System.out.println("Preco alterado");
        }

    }
    public int getQuantidadeEmEstoque() {
        return this.quantidadeEmEstoque;
    }
    public void setQuantidadeEmEstoque(int quantidadeEmEstoque) {
        if (quantidadeEmEstoque <= 0) {
            System.out.println(" não é possivel alterar a quantidade para abaixo de 0 ");
            return;
        }else {
            this.preco = preco;
            System.out.println("quantidade alterada");
        }

    }
    public void aplicarDesconto (double porcentagem) {
        if (porcentagem < 0 || porcentagem > 50) {
            System.out.println("não é possivel aplicar o desconto, pois a porcentagem do desconto não esta entre os requisitos");
            return;
        }else {
            double desconto = this.preco*(porcentagem / 100);
            System.out.println("Desconto de " +(this.preco - desconto) +" aplicado no preco " +preco);
            this.preco = desconto;
        }

    }
}