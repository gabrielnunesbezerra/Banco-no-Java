public class ContaCorrente extends ContaBancaria {
    private double limite;

    public ContaCorrente(String nomeDoTitular, double limiteInicial) {
        super(nomeDoTitular); 
        limite = limiteInicial;
    }

    public boolean sacar(double valor) {
        if (valor > 0 && valor <= (getSaldo() + limite)) {
            double novoSaldo = getSaldo() - valor;
            setSaldo(novoSaldo);
            System.out.println("Saque de R$ " + valor + " ta na mão bobão");
            return true;
        } else {
            System.out.println("qual foi?? dim dim pa cá, pode por.");
            return false;
        }
    }

    public String extrato() {
        return super.extrato() + " Limite: R$ " + limite;
    }
}
