package pacote05;

public class Academia {
	
	
	public double calcular(String plano, int duracao, String frequencia, double valorb, double valorf) {
		if(plano == "B") {
			valorb = 80;}
		else if(plano == "I") {
			valorb = 120;}
		else if(plano == "P") {
			valorb = 180;}
		
		if(duracao == 3) {
			valorf = valorb-(valorb*20/100);}
		else if(duracao == 5) {
			valorf = valorb-(valorb*50/100);}
		
		if(frequencia == "S") {
			valorf = valorf-(valorf*10/100);}
		else if(frequencia == "A") {
			valorf = valorf-(valorf*20/100);}
		
		return valorf;
		
	}

}
