package domain.application;

import domain.entities.Contract;
import domain.service.ContractService;
import domain.service.PaypalServices;
import domain.entities.Installment;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Locale;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        Contract contract;
        ContractService service;
        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        System.out.println("Entre os dados do contrato:");
        System.out.print("Numero: ");
        int number = sc.nextInt();
        sc.nextLine();
        System.out.print("Data (dd/MM/yyyy): ");
        String data = sc.nextLine();
        LocalDate date = LocalDate.parse(data, fmt);
        System.out.print("Valor do contrato: ");
        double valor = sc.nextDouble();
        System.out.println("Numero das parcelas: ");
        int numParcelas = sc.nextInt();

        contract = new Contract(number, date, valor);
        service = new ContractService(new PaypalServices());

        service.processContract(contract, numParcelas);

        for (Installment i : contract.getInstallments()) {
            System.out.println(i);
        }
        sc.close();
    }
}
