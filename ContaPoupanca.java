public class ContaPoupanca extends ContaBancaria {
    private double taxaRendimento;

    public ContaPoupanca(String nomeDoTitular, double taxaInicial) {
        super(nomeDoTitular);
        taxaRendimento = taxaInicial;
    }

    public void renderJuros() {
        double rendimento = getSaldo() * taxaRendimento;
        depositar(rendimento);
        System.out.println("Rendimento aplicado: R$ " + rendimento);
    }

    public String extrato() {
        return super.extrato() + " Taxa de Rendimento: " + (taxaRendimento * 100) + "%";
    }
}