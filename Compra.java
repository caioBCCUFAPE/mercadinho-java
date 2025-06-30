public class Compra {
    private double valorTotal;
    private int formaDePagamento;
    private double valorPago;

    public Compra(double valorTotal, int formaDePagamento, double valorPago){
        this.valorTotal = valorTotal;
        this.formaDePagamento = formaDePagamento;
        this.valorPago = valorPago;
    }

    public double calcularDesconto(){
        if(formaDePagamento == 1){
           return valorTotal*0.90;
        }else{
            return valorTotal;
        }
    }

    public boolean suficiente(){
        return valorPago >= calcularDesconto()  ;
    }
    
    public double troco(){
       return valorPago - calcularDesconto();
    }

    public void mostrarResumo(){
        System.out.println("valor total: R$ "+valorTotal);
        System.out.println("foma de pagamento: "+(formaDePagamento == 1 ? "dinheiro" : "cartao"));
        System.out.println("valor pago: R$ "+valorPago);

        if(suficiente()){
            System.out.println("compra efetuada com sucesso");
            if(formaDePagamento == 1){
                System.out.println("voce ganhou desconto na compra em dinheiro!!\n");
                System.out.println("seu troco foi de R$ "+troco());
            }else{
                System.out.println("seu troco foi de R$ "+troco());
            }
        }else{
            System.out.println("valor insuficiente!!");
            System.out.format("faltam RS %.2f\n", troco());
        }
    }
}
