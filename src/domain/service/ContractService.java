package domain.service;

import domain.entities.Contract;
import domain.entities.Installment;

public class ContractService {

    private OnlinePaymentService paymentService;

    public ContractService(OnlinePaymentService paymentService) {
        this.paymentService = paymentService;
    }

    public void processContract(Contract contract, Integer months){
        Installment installment;
        double parcelaB = contract.getTotalValue()/months;
        for (int i = 1; i <= months; i++){

           installment = new Installment(contract.getDate().plusMonths(i),parcelaB + paymentService.interest(parcelaB,i) +
                   paymentService.paymentFee(parcelaB + paymentService.interest(parcelaB,i)));

           contract.getInstallments().add(installment);
        }
    }
}
