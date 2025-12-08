package exceptions.reservation;

import java.text.SimpleDateFormat;
import java.time.Duration;
import java.time.LocalDate;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.Date;
import java.util.InputMismatchException;
import java.util.List;
import java.util.Scanner;

public class Program {

	public static void main(String[] args) throws Exception {
		/*
		 	Faça um programa para ler os dados de uma reserva de hotel (Nº do Quarto, Data de Entrada, Data de Saída)
		 	e mostrar os dados da reserva, inclusive sua duração em dias. Em seguida, ler novas datas de entrada e 
		 	saída, atualizar a reserva e mostrar novamente a reserva com os dados atualizados.
		 	O programa não deve aceitar dados inválidos para a reserva, conforme as seguintes regras :
		 	- Alterações de reserva só podem ocorrer para datas futuras
		 	- Data de Saída deve ser maior que Data de Entrada
		*/
		Scanner sc = new Scanner(System.in);
		try
		{
			System.out.print("Room Number:");
			int roomNr = sc.nextInt(); sc.nextLine();
			List <Reservation> reservations = new ArrayList<Reservation>();
			reservationRoom(roomNr, reservations);
			System.out.println("Enter data to update the reservation:");
			reservationRoom(roomNr, reservations);
		}catch(InputMismatchException ex) {
			System.out.println("Inválidos digitos!");
			ex.printStackTrace();
		}
	}
	public static void reservationRoom(Integer roomNr, List <Reservation> reservations) throws Exception {
		Scanner sc = new Scanner(System.in);
		try
		{
			DateTimeFormatter dtf = DateTimeFormatter.ofPattern("dd/MM/yyyy");
			SimpleDateFormat sdtf = new SimpleDateFormat("dd/MM/yyyy");
			System.out.print("Check-in date (dd/MM/yyyy):");
			String checkIn = sc.nextLine();
			System.out.print("Check-out date (dd/MM/yyyy):");
			String checkOut = sc.nextLine();
			// System.out.println(Duration.between(LocalDate.parse(checkIn, dtf), LocalDate.parse(checkOut, dtf)).toDays());
			int duration = (int) ChronoUnit.DAYS.between(LocalDate.parse(checkIn, dtf), LocalDate.parse(checkOut, dtf));
			if(duration < 0) {
				throw new Exception("Check-out date must be after check-in date");
			}
			
			/*
			 
			  if(checkIn.before(...))...
			  
			 System.out.println ("Days: " + daysBetween);
			while(daysBetween < 0)
			{				
				System.out.print("Check-out date (dd/MM/yyyy):");
				checkOut = sc.nextLine();
				daysBetween = (int) Duration.between(LocalDate.parse(checkIn, dtf), LocalDate.parse(checkOut, dtf)).toDays();
				System.out.println ("Days: " + daysBetween);
			}*/
			if(!reservations.isEmpty()) {
				if(sdtf.parse(checkIn).before(reservations.get(0).getCheckOut())) {
					throw new Exception("Error in reservation : Reservation dates for update must be future dates!");
				}
				System.out.println("Check In : " + checkIn);
				System.out.println("CheckOut First Reservation : " + reservations.get(0).getCheckOut());
			}else {
				System.out.println(reservations);
			}
			
			Reservation res = new Reservation(
					roomNr
					, Date.from(LocalDate.parse(checkIn, dtf).atStartOfDay(ZoneId.systemDefault()).toInstant())
					, Date.from(LocalDate.parse(checkOut, dtf).atStartOfDay(ZoneId.systemDefault()).toInstant())
			);
			reservations.add(res);
			System.out.println(res.toString());
		}catch(InputMismatchException ex) {
			System.out.println("Inválidos digitos!");
			ex.printStackTrace();
		}
	}

}
