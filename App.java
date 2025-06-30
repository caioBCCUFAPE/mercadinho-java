import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
       Scanner scanner = new Scanner(System.in);

       int pagamento;
       double valor;
       double valor2;

       System.out.println("bem vindo ao mercadinho de todos!!\n");
       System.out.println("digite o valor da sua compra: ");
       valor = scanner.nextDouble();

       System.out.println("escolha a forma de pagamento: \n");
       System.out.println("1 dinheiro (10% de desconto)\n");
       System.out.println("2 cartao\n");
       System.out.println("opcao: ");
       pagamento = scanner.nextInt();

       System.out.println("digite o valor de pagamento: ");
       valor2 = scanner.nextDouble();

       Compra compra = new Compra(valor, pagamento, valor2);

       System.out.println(".....RESUMO DA COMPRA....\n");
       compra.mostrarResumo();

       

       
       
    }
}
