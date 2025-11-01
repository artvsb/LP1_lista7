public class CEmpresarial extends Conta implements Pagamento {
    double txPix = 1.0099;
    double txCartao = 1.0279;
    double txBoleto = 2.49;
    public CEmpresarial(String numConta, int limiteCred) {
        super(numConta, limiteCred);
    }

    @Override
    public void processarPagamento(double valor, String modalidade) {

        if (valor < 0) {
            System.out.println("Valor inválido!");
            return;
        }
        if (modalidade.equalsIgnoreCase("Pix")) {
            if ((saldo >= (txPix * valor)) && ((txPix * valor) <= limPix)) {
                saldo -= valor;
                limPix -= valor;
                System.out.printf("Seu pix foi efetuado com sucesso! Novo saldo: R$ %s", saldo);
            } else if ((saldo >= valor) && (valor > limPix)) {
                System.out.printf("Limite excedido! Limite para Pix neste canal: R$ %s", limPix);
            } else {
                System.out.println("Saldo insuficiente!");
            }
        } else if (modalidade.equalsIgnoreCase("Cartao")) {
            if (((txCartao * valor) <= limiteCred) && ((txCartao * valor) <= limCartao)) {
                limiteCred -= (txCartao * valor);
                System.out.printf("Pagamento efetuado com sucesso!\nNovo limite: R$ %s", limiteCred);
            } else if (((txCartao * valor) > limiteCred) && ((txCartao * valor) <= limCartao)) {
                System.out.println("Limite de crédito insuficiente!");
            } else {
                System.out.printf("Limite de pagamento com cartão excedido!\nLimite atual: R$ %s", limiteCred);
            }
        } else if (modalidade.equalsIgnoreCase("Boleto")) {
            if ((txBoleto + valor) <= saldo) {
                saldo -= txBoleto + valor;
                System.out.printf("Pagamento efetuado com sucesso!\nNovo saldo: R$ %s", saldo);
            } else {
                System.out.printf("Saldo insuficiente!\nSaldo Atual : R$ %s", saldo);
            }
        } else { System.out.println("Opção Inválida!"); }
    }

    public void sacar(double valor) {
        if ((9.75 + valor) <= saldo) {
            saldo -= 3.25 + valor;
        } else { System.out.printf("Saldo Insuficiente!\nSaldo: R$ %s", saldo); }
    }

    public void depositar(double valor) {
        if (valor > 0) {
            saldo += (valor * 0.992);
        } else { System.out.println("Valor Inválido!"); }
    }

}
