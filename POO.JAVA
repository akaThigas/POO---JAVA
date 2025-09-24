public class ContaBancaria {
    String titular;
    double saldo;

    public ContaBancaria(String titular, double saldoInicial){
        this.titular = titular;
        this.saldo = saldoInicial
    }
  public void depositar(double valor){
    if (valor > 0){
        this.saldo += valor;
        system.out.println("Deposito de R$" + valor + "Realizado com sucesso.");
    } else {
        System.out.println("Valor do deposito inválido.");
    }  
  }
public void sacar(double valor){
    if (valor > 0 && valor <= this.saldo)
    {
        this.saldo -= valor;
        system.out.println("Saque de R$ " + valor +"realizado com sucesso." );
    } else if (valor > this.saldo){
        system.out.println("Saldo insuficiente");
    }else {
        System.out.prinln("Valor de saque invalido.");
   }
    }

    public void verificarSaldo() {
        System.out.println("Saldo atual para " + this.titular + ": R$" + this.saldo);
    }

    public static void main(String[] args) {
        ContaBancaria minhaConta = new ContaBancaria("João Silva", 1000.00);

        minhaConta.verificarSaldo();

        minhaConta.depositar(500.00);
        minhaConta.verificarSaldo();

        minhaConta.sacar(200.00);
        minhaConta.verificarSaldo();

        minhaConta.sacar(1500.00);
        minhaConta.verificarSaldo();
    }
}