public class ContaPoupanca extends ContaBancaria {


    private double taxaRendimento;

    public ContaPoupanca(int numero, double saldo, Cliente titular, double taxaRendimento) {
        super(numero, saldo, titular);
        this.taxaRendimento = taxaRendimento;
    }

    public void aplicarRendimento() {
        double rendimento = getSaldo() * taxaRendimento;
        depositar(rendimento);
    }
}
