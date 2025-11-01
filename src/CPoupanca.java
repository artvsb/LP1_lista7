public class CPoupanca extends Conta implements Pagamento {
    public CPoupanca(String numConta, int limiteCred) {
        super(numConta, limiteCred);
    }

    double txCartao = 1.12;
    double txBoleto = 1.21;

    @Override
    public void sacar(double valor) {
        if ((6.85 + valor) <= saldo) {
            saldo -= 4.5 + valor;
        } else {
            System.out.printf("Saldo Insuficiente!\nSaldo: R$ %s", saldo);
        }
    }

    @Override
    public void depositar(double valor) {
        if (valor > 0) {
            saldo += valor;
        } else {
            System.out.println("Valor Inválido!");
        }
    }

    @Override
    public void processarPagamento(double valor, String modalidade) {

        if (valor < 0) {
            System.out.println("Valor inválido!");
            return;
        }
        if (modalidade.equalsIgnoreCase("Pix")) {
            if ((saldo >= valor) && (valor <= limPix)) {
                sacar(valor);
                limPix -= valor;
                System.out.printf("Seu pix foi efetuado com sucesso! Novo saldo: R$ %s", saldo);
            } else if ((saldo >= valor) && (valor > limPix)) {
                System.out.printf("Limite excedido! Limite para Pix neste canal: R$ %s", limPix);
            } else {
                System.out.println("Saldo insuficiente!");
            }
        } else if (modalidade.equalsIgnoreCase("Cartao")) {
            if (((txCartao * valor) <= limiteCred) && ((txCartao * valor) <= limCartao)) {
                limiteCred -= txCartao * valor;
                System.out.printf("Pagamento efetuado com sucesso!\nNovo limite: R$ %s", limiteCred);
            } else if (((txCartao * valor) > limiteCred) && ((txCartao * valor) <= limCartao)) {
                System.out.println("Limite de crédito insuficiente!");
            } else {
                System.out.printf("Limite de pagamento com cartão excedido!\nLimite atual: R$ %s", limiteCred);
            }
        } else if (modalidade.equalsIgnoreCase("Boleto")) {
            if ((txBoleto + valor) <= saldo) {
                sacar(txBoleto + valor);
                System.out.printf("Pagamento efetuado com sucesso!\nNovo saldo: R$ %s", saldo);
            } else {
                System.out.printf("Saldo insuficiente!\nSaldo Atual : R$ %s", saldo);
            }
        } else {
            System.out.println("Opção Inválida!");
        }


    }
}
