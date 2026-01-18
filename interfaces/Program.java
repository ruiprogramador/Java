package interfaces;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.DateTimeException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.temporal.ChronoUnit;
import java.util.Locale;
import java.util.Scanner;

import services.RentalService;
import services.BrasilTaxService;

public class Program {

	public static void main(String[] args) throws ParseException {
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);
		/*
		 	Uma locadora brasileira de carros cobra um valor por hora para locações de até 12h.
		 	Porém, se a duração da locação ultrapassar as 12h, a locação será cobrada em um valor
		 	diário.
		 	Além do valor da locação, é acrescido no preço o valor do imposto conforme regras do
		 	país que, no caso do Brasil, é 20% para valores até 100.00, ou 15% para valores acima
		 	de 100.00.
		 	Faça um programa que leia os dados da locação (modelo do carro, instante inicial e 
		 	final da locação), bem como o valor por hora e o valor diário da locação.
		 	O programa deve gerar a nota de pagamento (contendo valor da locação, valor do 
		 	imposto e total de pagamento) e informar os dados no ecrã.
		*/
		DateTimeFormatter dtf = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
		System.out.println("Enter Rental Data:");
		System.out.print("Car Model:");
		String carModel = sc.nextLine();
		
		LocalDateTime start = null;
		
		while(start == null)
		{
			System.out.print("PickUp (dd/MM/yyyy HH:mm):");
			try
			{
				start = LocalDateTime.parse(sc.nextLine(), dtf);
			}catch(DateTimeParseException e) {
				System.out.println("Data não está a respeitar o formato esperado!");
				start = null;
			}catch(DateTimeException e) {
				System.out.println("Data não está a respeitar o formato esperado!");
				start = null;
			}
		}
		
		LocalDateTime end = null;
		
		while(end == null)
		{
			System.out.print("Return (dd/MM/yyyy HH:mm):");
			try
			{
				end = LocalDateTime.parse(sc.nextLine(), dtf);
			}catch(DateTimeParseException e) {
				System.out.println("Data não está a respeitar o formato esperado!");
				end = null;
			}catch(DateTimeException e) {
				System.out.println("Data não está a respeitar o formato esperado!");
				end = null;
			}
		}
		CarRental carRental = new CarRental(start, end, new Car(carModel));
		System.out.print("Enter price per hour : ");
		double priceHour = sc.nextDouble(); sc.nextLine();
		System.out.print("Enter price per day : ");
		double priceDay = sc.nextDouble(); sc.nextLine();
		
		RentalService rs = new RentalService(priceDay, priceHour, new BrasilTaxService());
		rs.processInvoice(carRental);
		
		System.out.println(" ******** Fatura ******** ");
		System.out.println(carRental.toString());
		/*System.out.println(
				Math.ceil(
					(
							ChronoUnit.MINUTES.between(carRental.getStart(), carRental.getEnd())
					) / 60.0
				)
		);*/
	}

}
