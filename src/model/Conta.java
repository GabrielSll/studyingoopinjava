package model;

public abstract class Conta {

    private final Integer numero;
    private double saldo;
    private String titular;

    public Conta (Integer thisNumero, double thisSaldo, String thisTitular) {

        if (thisSaldo < 0) {
            throw new IllegalArgumentException("Saldo inicial inválido");
        }

        if (thisNumero < 0) {
            throw new IllegalArgumentException("Número da conta não pode ser negativo");
        }

        if (thisTitular == null || thisTitular == "") {
            throw new IllegalArgumentException("Nome da conta não pode estar vazio");
        }

        this.numero = thisNumero;
        this.saldo = thisSaldo;
        this.titular = thisTitular;
    }

    public Integer getNumero() {
        return this.numero;
    }

    public void setTitular(String thisTitular) {
        this.titular = thisTitular;
    }

    public String getTitular() {
        return this.titular;
    }

    public double getSaldo() {
        return this.saldo;
    }

    public void depositar(double valor) {
        if (valor <= 0) {
            throw new IllegalArgumentException("Valor inválido");
        }
        saldo += valor;
    }

    protected abstract double calcularTaxa(double valor);

    public void sacar(double valor) {
        if (valor <= 0) {
            throw new IllegalArgumentException("Valor de saque deve ser maior que zero");
        }

        double taxa =  calcularTaxa(valor);
        double valorTotal = valor + taxa;

        if (valorTotal > saldo) {
            throw new IllegalArgumentException("Saldo insuficiente");
        }

        saldo -= valorTotal;
    }

    @Override
    public String toString() {
        return "Conta {" +
                "Tipo = " + this.getClass().getSimpleName() +
                ", Numero = " + numero +
                ", Titular = '" + titular + '\'' +
                ", Saldo = " + saldo +
                " }";
    }
}


