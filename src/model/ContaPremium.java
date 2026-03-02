package model;

public class ContaPremium extends Conta{

    private static final double taxa = 0.07;

    public ContaPremium(Integer thisNumero, double thisSaldo, String thisTitular) {
        super(thisNumero, thisSaldo, thisTitular);
    }

    @Override
    protected double calcularTaxa(double valor) {
        return valor * taxa;
    }
}
