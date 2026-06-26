public abstract class Pedido {
    private int codigo;
    private String nome;
    private double valorUnitario;
    private int quantidade; 

    public Pedido(int codigo, String nome, double valorUnitario, int quantidade) {
        this.codigo = codigo;
        this.nome = nome;
        this.valorUnitario = valorUnitario;
        this.quantidade = quantidade;
    }

    // Método abstrato que cada filho deve calcular do seu jeito
    public abstract double calcularFrete();

    // Método comum para exibir os dados na tela
    public void exibirDados() {
        double subtotal = this.valorUnitario * this.quantidade;
        double frete = calcularFrete();
        double totalGeral = subtotal + frete;

        System.out.println("\n=== RESUMO DO PEDIDO ===");
        System.out.println("Item: " + nome);
        System.out.println("Quantidade: " + quantidade + "x");
        System.out.printf("Subtotal: R$ %.2f\n", subtotal);
        System.out.printf("Frete: R$ %.2f\n", frete);
        System.out.printf("TOTAL A PAGAR: R$ %.2f\n", totalGeral);
    }

    // Getters e Setters (Garantindo o encapsulamento dos privates)
    public int getCodigo() { return codigo; }
    public void setCodigo(int codigo) { this.codigo = codigo; }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public double getValorUnitario() { return valorUnitario; }
    public void setValorUnitario(double valorUnitario) { this.valorUnitario = valorUnitario; }

    public int getQuantidade() { return quantidade; }
    public void setQuantidade(int quantidade) { this.quantidade = quantidade; }
}