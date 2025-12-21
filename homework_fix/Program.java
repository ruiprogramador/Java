package homework_fix;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Locale;
import java.util.Scanner;

import homework_fix.*;

public class Program {

	public static void main(String[] args) {
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);
		DateTimeFormatter dtf = DateTimeFormatter.ofPattern("dd/MM/yyyy");
		/*
		 	Uma empresa deseja automatizar o processamento dos seus contratos. O processamento
		 	de um contrato consiste em gerar as parcelas a serem pagas para aquele contrato, 
		 	com base no número de meses desejado.
		 	
		 	A empresa utiliza um serviço de pagamento online para realizar o pagamento das
		 	parcelas.
		 	Os serviços de pagamento online cobram tipicamente um juro mensal, bem como uma taxa
		 	por pagamento. Por enquanto, o serviço contratado pela empresa é o do Paypal, que
		 	aplica juros simples de 1% a cada parcela, mais uma taxa de pagamento de 2%.
		 	
		 	Faça um programa que leia os dados de um contrato (nº do contrato, data do contrato e
		 	valor total do contrato). Em seguida, o programa deve ler o nº de meses para 
		 	parcelamento do contrato, e daí gerar os registos de parcelas a serem pagas (data e 
		 	valor), sendo a primeira parcela a ser paga um mês após a data do contrato, a segunda
		 	parcela dois meses após o contrato e assim por diante. 
		*/
		System.out.println(" *********************************** ");
		System.out.println(" ************ CONTRATO ************* ");
		System.out.println(" *********************************** ");
		System.out.println(" Entre os dados do contrato : ");
		System.out.print("Número : ");
		int contractNr = sc.nextInt(); sc.nextLine();
		LocalDate contractDate = null;
		while(contractDate == null) {
			try {
				System.out.print("Data (dd/MM/yyyy):");
				contractDate =  LocalDate.parse(sc.nextLine(), dtf);
			}catch(Exception ex) {
				System.out.println(contractDate);
				System.out.println("Digite a data no formato : dd/MM/yyyy");
			}
		}
		System.out.print("Valor do Contrato : ");
		double contractValue = sc.nextDouble(); sc.nextLine();
		
		ContractFixed contract = new ContractFixed(contractNr, contractDate, contractValue);
		
		System.out.print("Nº de Parcelas:");
		int nrParcelas = sc.nextInt(); sc.nextLine();
		
		ContractPaymentService contractPaymentService = new ContractPaymentService(new PaypalPaymentService());
	
		contractPaymentService.processContract(contract, nrParcelas);

		for(Installment installment: contract.getInstallments()) {
			System.out.println(installment.toString());
		}
	}
}
