package sync;

import java.util.Scanner;

public class Main {

	private static Thread[] threads;
	
	private static Filosofo[] filosofos;
	
	public static void main(String[] args) {
		
		setThreads();
		threads = criarThreads(threads);
		usarThreads(threads);
		resultadoFinal(threads);
		
	}
	
	private static void setThreads() {
		long tempo = 0;
		int tamanho = 0;
		
		Scanner scan = new Scanner(System.in);
		
		System.out.println("Digite o tempo(em milissegundos) limite total: ");
		tempo = scan.nextLong();
		Filosofo.setTempoLimite(tempo);
		scan.nextLine();
		
		System.out.println("Digite o tempo(em milissegundos) limite de execução das funções pensar, pegar garfos e comer: ");
		tempo = scan.nextLong();
		Filosofo.setTempoExecutando(tempo);
		
		System.out.println("Digite o numero de filosofos que irão participar");
		tamanho = scan.nextInt();
		threads = new Thread[tamanho];
		filosofos = new Filosofo[threads.length];
		Filosofo.setGarfos(threads.length);
		
		scan.close();
	}
	
	private static Thread[] criarThreads(Thread[] threads) {
		
		for(int i = 0; i < threads.length; ++i) {
			filosofos[i] = new Filosofo(i + 1);
			threads[i] = new Thread(filosofos[i]);
		}
		
		return threads;
	}
	
	private static void usarThreads(Thread[] threads) {
		for(int i = 0; i < threads.length; i++) {
			threads[i].start();
		}
	}
	
	private static void resultadoFinal(Thread[] threads) {
		for(int i = 0; i < threads.length; ) {
			if(threads[i].isAlive()) {
				
			}else {
				i++;
			}
		}
		
		System.out.println("\nresultado final\n");
		
		for(int i = 0; i < filosofos.length; i++) {
			System.out.println("Filosofo " + filosofos[i].getID() + " comeu " + filosofos[i].getExecucoes() + " vez(es)");
			
		}
	}
}
