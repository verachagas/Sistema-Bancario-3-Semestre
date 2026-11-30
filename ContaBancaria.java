package flamingo.aprendendo.basico.SistemaBancario.ContaBancaria.Dominio;

public class ContaBancaria {

    private String titular;
    private int numeroConta;
    private double saldo;


    public void setTitular(String titular) {
        if (titular != null && !titular.trim().isEmpty()) {
            this.titular = titular;
        } else {
            System.out.println("Erro: nome do titular inválido!");
        }
    }


    public void setNumeroConta(int numeroConta) {
        if (numeroConta > 0) {
            this.numeroConta = numeroConta;
        } else {
            System.out.println("Erro: número da conta inválido!");
        }
    }


    public String getTitular() {
        return this.titular;
    }


    public int getNumeroConta() {
        return this.numeroConta;
    }


    public double getSaldo() {
        return this.saldo;
    }


    public void depositar(double valor) {

        if (Double.isFinite(valor) && valor > 0) {
            this.saldo += valor;
            System.out.println("Depósito realizado com sucesso!");
        } else {
            System.out.println("Erro: valor de depósito inválido!");
        }
    }


    public void sacar(double valor) {

        if (!Double.isFinite(valor) || valor <= 0) {
            System.out.println("Erro: valor de saque inválido!");

        } else if (valor > this.saldo) {
            System.out.println("Erro: saldo insuficiente!");

        } else {
            this.saldo -= valor;
            System.out.println("Saque realizado com sucesso!");
        }
    }


    public void exibirDados() {

        System.out.println("Titular: " + this.titular);
        System.out.println("Número da conta: " + this.numeroConta);
        System.out.printf("Saldo: R$ %.2f%n", this.saldo);
    }


    public void transferir(ContaBancaria destino, double valor) {

        if (destino == null) {
            System.out.println("Erro: conta de destino inválida!");

        } else if (!Double.isFinite(valor) || valor <= 0) {
            System.out.println("Erro: valor de transferência inválido!");

        } else if (valor > this.saldo) {
            System.out.println("Erro: saldo insuficiente para transferência!");

        } else {
            this.saldo -= valor;
            destino.saldo += valor;

            System.out.println("Transferência realizada com sucesso!");
        }
    }
}
