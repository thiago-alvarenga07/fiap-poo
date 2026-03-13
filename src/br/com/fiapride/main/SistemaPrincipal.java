package br.com.fiapride.main;

// Importamos a classe Arcondicionado para que o sistema a reconheça
import br.com.fiapride.model.ArCondicionado;

public class SistemaPrincipal {

    public static void main(String[] args) {
        // INSTANCIAÇÃO
        // O comando 'new' aloca memória para um novo objeto.
    	//Primeiro ar condicionado
    	System.out.println("Iniciando sistema SmartWe...\n");
    	ArCondicionado arCondicionado1 = new ArCondicionado("Midea");
    	System.out.println("Alterando a potência do ar condicionado 1...");
    	arCondicionado1.alterarPotRef(50);
    	arCondicionado1.definirTotal_kWh(18.5);
    	
    	//Segundo ar condicionado
    	ArCondicionado arCondicionado2 = new ArCondicionado("LG");
    	System.out.println("\nAlterando a potência do ar condicionado 2...");
    	arCondicionado2.alterarPotRef(70);
    	arCondicionado2.definirTotal_kWh(15.7);
    	
    	//Exibindo os dados
    	System.out.println("\nSistema SmartWe");
    	System.out.println("Marca: " + arCondicionado1.getMarca() + " | Capacidade de Refrigeração: " + arCondicionado1.getPotRef() + "% | Eficiência Energética: " + arCondicionado1.getTotal_kWh() +"kWh");
    	System.out.println("Marca: " + arCondicionado2.getMarca() + " | Capacidade de Refrigeração: " + arCondicionado2.getPotRef() + "% | Eficiência Energética: " + arCondicionado2.getTotal_kWh() +"kWh");
    	
    	//Teste de encapsulamento
    	//arCondicionado1.marca = "Philco";
    	//arCondicionado2.marca = "Philips";
    	//arCondicionado1.PotRef = 40;
    	//arCondicionado2.PotRef = 50;
    	
    	
    	
    }
}
