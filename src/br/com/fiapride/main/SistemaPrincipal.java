package br.com.fiapride.main;

// Importamos a classe Arcondicionado para que o sistema a reconheça
import br.com.fiapride.model.ArCondicionado;

public class SistemaPrincipal {

    public static void main(String[] args) {
        // INSTANCIAÇÃO
        // O comando 'new' aloca memória para um novo objeto.
    	//Primeiro ar condicionado
    	ArCondicionado arcondicionado1 = new ArCondicionado();
    	arcondicionado1.eficienciaEnergetica = 15.8;
    	arcondicionado1.capacidadeDeRefrigeracao = 5000;
    	arcondicionado1.marca = "Midea";
    	
    	//Segundo ar condicionado
    	ArCondicionado arcondicionado2 = new ArCondicionado();
    	arcondicionado2.eficienciaEnergetica = 17.3;
    	arcondicionado2.capacidadeDeRefrigeracao = 10000;
    	arcondicionado2.marca = "LG";
    	
    	//Exibindo os dados
    	System.out.println("Sistema SmartWe");
    	System.out.println("Marca: " + arcondicionado1.marca + " | Capacidade de Refrigeração: " + arcondicionado1.capacidadeDeRefrigeracao + "btu | Eficiência Energética: " + arcondicionado1.eficienciaEnergetica +"kWh");
    	System.out.println("Marca: " + arcondicionado2.marca + " | Capacidade de Refrigeração: " + arcondicionado2.capacidadeDeRefrigeracao + "btu | Eficiência Energética: " + arcondicionado2.eficienciaEnergetica +"kWh");
    	
    	
    }
}