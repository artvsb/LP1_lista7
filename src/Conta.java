public abstract class Conta {
    protected float saldo;
    float valor;
    double limiteCred;
    protected String numConta;
    double limPix = 5000;
    double limCartao = 20000;

    public Conta(String numConta, int limiteCred, double saldo) {
        this.numConta = numConta;
        this.limiteCred = limiteCred;
        this.saldo = saldo;
    }

    public void cartao(double valor) {
        if ( 1.14 * valor <= limiteCred) && (valor <= limCartao) {
            limiteCred -= valor;
            System.out.printf("Pagamento efetuado com sucesso!\nNovo limite: R$ %s", limiteCred);
        } else if (valor > limiteCred) && (valor <= limCartao) {
            System.out.println("Limite de crédito insuficiente!");
        } else {
            System.out.println("Limite de pagamento com cartão excedido!");
        }
    }

    public abstract void depositar(double valor);

    public abstract void sacar(double valor);

    public float getSaldo() {
        return saldo;
    }

    public void setSaldo(float saldo) {
        this.saldo = saldo;
    }

    public void transferir()
}
