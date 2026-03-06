package br.com.fiapride.model;

public class ArCondicionado {
	
	//Caracteristicas do objeto
	private String marca;
	private double total_kWh; //Eficiência energética
	private int PotRef; //Potencia da Refrigeração
	
	public ArCondicionado(String marca) {
		this.setMarca(marca);
		this.setTotal_kWh(0);
		this.setPotRef(100);
	}
	
	public int getPotRef() {
		return this.PotRef;
	}
	
	private void setPotRef(int valor) {
		if(valor <= 0 || valor > 100) {
			System.out.println("Erro: O valor da potência de refrigeração deve ser positivo e menor que 100%");
		} else {
			this.PotRef += valor;
		}
	}

	public void alterarPotRef(int valor) {
		// O valor da potência do ar condicionado deve ser positivo
		if(valor <= 0 || valor > 100) {
			System.out.println("Erro: O valor da potência de refrigeração deve ser positivo e menor que 100%");
			return;
		}
		this.PotRef = valor;
		System.out.println("A potência do ar condicionado foi alterada para: " + this.PotRef);
	}
	
	public void definirTotal_kWh(double energia) {
		if(energia > 0) {
			this.total_kWh = energia;
		} else {
			System.out.println("Erro: O total de kWh não pode ser negativo");
		}
	}
	
	public String getMarca() {
		return this.marca;
		
	}
	
	private void setMarca(String marca) {
		this.marca= marca;
		
	}
	
	public double getTotal_kWh() {
		return this.total_kWh;
		
	}
	
	private void setTotal_kWh(double total_kWh) {
		this.total_kWh = total_kWh;
		
	}
}
