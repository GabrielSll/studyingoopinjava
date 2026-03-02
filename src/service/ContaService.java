package service;

import enums.TipoConta;
import exceptions.ContaJaExisteException;
import model.Conta;
import model.ContaCorrente;
import model.ContaPremium;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ContaService {

    private Map<Integer, Conta> contas;

    public ContaService() {
        this.contas = new HashMap<>();
    }

    public void criarConta(TipoConta tipo, Integer numero, double saldo, String titular) {
        if (contas.containsKey(numero)) {
            throw new ContaJaExisteException("Conta já existe");
        }

        Conta contaNova;

        switch (tipo) {

            case CORRENTE:
                contaNova = new ContaCorrente(numero, saldo, titular);
            break;

            case PREMIUM:
                contaNova = new ContaPremium(numero, saldo, titular);
            break;

            default:
                throw new IllegalArgumentException("Tipo Inválido");
        }

        contas.put(numero, contaNova);
    }

    public void depositar(Integer numero, double valor) {
        Conta conta = buscarConta(numero);

        conta.depositar(valor);
    }

    public void sacar(Integer numero, double valor) {
        Conta conta = buscarConta(numero);

        conta.sacar(valor);
    }

    public Conta buscarConta(Integer numero) {
        Conta conta = contas.get(numero);

        if (conta == null) {
            throw new IllegalArgumentException("Conta não encontrada");
        }

        return conta;
    }

    public List<Conta> listarContas() {
        return new ArrayList<>(contas.values());
    }

    public void transferir(Integer origem, Integer destino, double valor) {
        if (origem.equals(destino)) {
            throw new IllegalArgumentException("Não é possível transferir para a mesma conta");
        }

        if (origem == null || destino == null) {
            throw new IllegalArgumentException("Número da conta não pode ser nulo");
        }

        Conta origemConta = buscarConta(origem);
        Conta destinoConta = buscarConta(destino);

        origemConta.sacar(valor);
        destinoConta.depositar(valor);
    }
}
