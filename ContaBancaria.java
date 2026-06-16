
public class ContaBancaria { 
    private String titular;
    private double saldo;

    public ContaBancaria(String nomeDoTitular) {
        titular = nomeDoTitular; 
        saldo = 0.0;
    }

    public void depositar(double valor) {
        if (valor > 0) {
            saldo += valor; 
            System.out.println("Depósito de R$ " + valor + " foi realizado.");
        } else {
            System.out.println("Valor de depósito inválido.");
        }
    }

    public boolean sacar(double valor) {
        if (valor > 0 && valor <= saldo) {
            saldo -= valor;
            System.out.println("Saque de R$ " + valor + " foi feito.");
            return true;
        } else {
            System.out.println("ou vc digitou errado, ou nao tem dinheiro.");
            return false;
        }
    }

    public String extrato() {
        return "Titular: " + titular + " Saldo: R$ " + saldo;
    }

    public String getTitular() {
        return titular;
    }

    public double getSaldo() {
        return saldo;
    }

    protected void setSaldo(double novoSaldo) {
        saldo = novoSaldo;
    }
 }