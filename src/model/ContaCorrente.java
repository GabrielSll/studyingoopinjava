package model;

public class ContaCorrente extends Conta {

    private static final double taxa = 0.05;

    public ContaCorrente(Integer thisNumero, double thisSaldo, String thisTitular) {
        super(thisNumero, thisSaldo, thisTitular);
    }

    @Override
    protected double calcularTaxa(double valor) {
        return valor * taxa;
    }
}
