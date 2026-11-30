package flamingo.aprendendo.basico.SistemaBancario.ContaBancaria.Test;
import flamingo.aprendendo.basico.SistemaBancario.ContaBancaria.Dominio.ContaBancaria;

public class ContaBancariaTest01 {
    public static void main(String[] args) {


        ContaBancaria conta01 = new ContaBancaria();
        ContaBancaria conta02 = new ContaBancaria();


        conta01.setTitular("Rafael");
        conta01.setNumeroConta(1001);


        conta02.setTitular("Ana");
        conta02.setNumeroConta(1002);


        conta01.depositar(1000);
        conta01.sacar(350);


        conta02.depositar(500);


        System.out.println("\n========== CONTA 01 ==========");
        conta01.exibirDados();

        System.out.println("\n========== CONTA 02 ==========");
        conta02.exibirDados();


        System.out.println("\n========== TESTANDO VALIDAÇÕES ==========");

        conta01.depositar(-100);
        conta01.sacar(5000);

        conta02.depositar(0);
        conta02.sacar(-50);


        System.out.println("\nSaldos após as tentativas inválidas:");

        System.out.printf("Rafael: R$ %.2f%n", conta01.getSaldo());
        System.out.printf("Ana: R$ %.2f%n", conta02.getSaldo());


        System.out.println("\n========== TRANSFERÊNCIA ==========");

        conta01.transferir(conta02, 150);


        System.out.println("\n========== SALDOS APÓS TRANSFERÊNCIA ==========");

        System.out.printf("Rafael: R$ %.2f%n", conta01.getSaldo());
        System.out.printf("Ana: R$ %.2f%n", conta02.getSaldo());


    }
}
