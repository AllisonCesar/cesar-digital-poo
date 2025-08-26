import java.util.List;

public class Banco {

    private String nome;
    private List<ContaBancaria> contas;

    public Banco(String nome, List<ContaBancaria> contas) {
        this.nome = nome;
        this.contas = contas;
    }

    public void adicionarContas(ContaBancaria conta) {
        contas.add(conta);
    }

    public ContaBancaria buscarConta(int num) {
        for (ContaBancaria conta : contas) {
            if (conta.getNumero() == num) {
                return conta;
            }
        }
        return null;
    }

    public void listarContas() {
        System.out.println("Listando contas do banco " + nome + ": ");
        for (ContaBancaria conta : contas) {
            System.out.println(
                    "Numero: " + conta.getNumero() +
                            " | Titular: " + conta.getTitular().getNome() +
                            " | Saldo: " + conta.getSaldo()
            );
        }
    }
}
