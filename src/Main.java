import java.util.ArrayList;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Banco banco = new Banco("César Digital", new ArrayList<>());

        Cliente Silmara = new Cliente("Silmara Vitióra", "111.111.111-11");
        Cliente Allison = new Cliente("Allicon César", "000.000.000.00");

        ContaCorrente contaCorrente = new ContaCorrente(1999, 0.0, Silmara, 100.0);
        ContaPoupanca contaPoupanca = new ContaPoupanca(1990, 0.0, Allison, 0.1);

        System.out.println(contaCorrente);
        System.out.println(contaPoupanca);

        banco.adicionarContas(contaCorrente);
        banco.adicionarContas(contaPoupanca);

        contaPoupanca.depositar(1500);
        contaPoupanca.aplicarRendimento();

        banco.listarContas();

        ContaBancaria contaBuscada = banco.buscarConta(1999);
        if (contaBuscada != null) {
            System.out.println("\n Conta encontrada: " +
                    contaBuscada.getNumero() +
                    " | Titular: " +  contaBuscada.getTitular().getNome());
        } else {
            System.out.println("Conta não encontrada.");
        }

    }
}