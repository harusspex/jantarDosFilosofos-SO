package sync;

public class Main {
	
	private static Filosofo[] f = new Filosofo[5];
	
	public static void main(String[] args) {
		
		Thread[] filosofos = new Thread[5];
		
		filosofos = criarThreads(filosofos);
		usarThreads(filosofos);
		resultadoFinal(filosofos);
		
		
	}
	
	public static Thread[] criarThreads(Thread[] threads) {
		
		for(int i = 0; i < threads.length; ++i) {
			f[i] = new Filosofo(i + 1);
			threads[i] = new Thread(f[i]);
		}
		
		return threads;
	}
	
	public static void usarThreads(Thread[] threads) {
		for(int i = 0; i < threads.length; i++) {
			threads[i].start();
		}
	}
	
	public static void resultadoFinal(Thread[] threads) {
		for(int i = 0; i < threads.length; ) {
			if(threads[i].isAlive()) {
				i = 0;
			}else {
				i++;
			}
		}
		
		System.out.println("\nresultado final\n");
		
		for(int i = 0; i < f.length; i++) {
			System.out.println("Filosofo " + f[i].getID() + " comeu " + f[i].getExecucoes() + " vez(es)");
			
		}
	}
}
