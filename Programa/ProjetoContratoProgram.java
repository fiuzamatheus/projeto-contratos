package Programa;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Locale;
import java.util.Scanner;

import Entidades.Contrato;
import Entidades.Parcela;
import Servicos.ContratoService;
import Servicos.PaypalService;


public class ProjetoContratoProgram {

	public static void main(String[] args) {
		Locale.setDefault(Locale.US);
		Scanner sc = new Scanner(System.in);
		
		DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd/MM/yyyy");
		
		System.out.println("INFORME OS DADOS DO CONTRATO: ");
		System.out.print("NUMERO DO CONTRATO: ");
		int numero = sc.nextInt();
		System.out.print("DATA: ");
		LocalDate data = LocalDate.parse(sc.next(), fmt);
		System.out.print("VALOR DO CONTRATO: ");
		double valorTotal = sc.nextDouble();
		
		Contrato contrato = new Contrato(numero, data, valorTotal);
		
		System.out.print("INFORME O NUMERO DE PARCELAS: ");
		int numParcelas = sc.nextInt();	
		
		ContratoService contratoService = new ContratoService(new PaypalService());
		contratoService.contratoProcess(contrato, numParcelas);
		
		System.out.println("PARCELAS: ");
		for(Parcela parcela : contrato.getParcelas()) {
			System.out.println(parcela);
		}
		
		
		
		sc.close();
	}

}
