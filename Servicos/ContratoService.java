package Servicos;

import java.time.LocalDate;

import Entidades.Contrato;
import Entidades.Parcela;



public class ContratoService {
	
	private PagamentoOnline pagamentoOnline;

	public ContratoService(PagamentoOnline pagamentoOnline) {
		this.pagamentoOnline = pagamentoOnline;
	}
	
	public void contratoProcess(Contrato contrato, int meses) {
		
		double valorMensal = contrato.getValorTotal() / meses;
		
		for(int i=1; i<=meses; i++) {
			LocalDate vencimentoParcela = contrato.getData().plusMonths(i); 
			
			double juros = pagamentoOnline.juros(valorMensal, i);
			double taxa = pagamentoOnline.taxaPagamento(valorMensal + juros);
			double valorCheio = valorMensal + juros + taxa;
			
			contrato.getParcelas().add(new Parcela(vencimentoParcela, valorCheio));
		}
		
	}
	
	
	
	

}
