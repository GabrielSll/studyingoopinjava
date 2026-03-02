import enums.TipoConta;
import model.Conta;
import model.ContaCorrente;
import model.ContaPremium;
import service.ContaService;

void main() {

    ContaService service = new ContaService();

    service.criarConta(TipoConta.CORRENTE, 1, 2000, "José");
    service.criarConta(TipoConta.PREMIUM, 2, 2000, "Miguel");

    service.depositar(1, 1000);
    service.depositar(2, 1000);
    service.transferir(1, 2, 400);

    for (Conta conta : service.listarContas()) {
        System.out.println(conta);
    }
}
