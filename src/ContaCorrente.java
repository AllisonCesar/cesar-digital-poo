public class ContaCorrente extends ContaBancaria {

    private double limite;


    public ContaCorrente(int numero, double saldo, Cliente titular, double limite) {
        super(numero, saldo, titular);
        this.limite = limite;
    }

    @Override
    public void sacar(double valor) {
        if (getSaldo() + limite >= valor) {
            super.sacar(valor);
        } else {
            System.out.println("Saldo insuficiente");
        }
    }
}
