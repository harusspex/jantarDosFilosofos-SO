package sync;


import java.util.concurrent.ThreadLocalRandom;
import java.util.concurrent.atomic.AtomicBoolean;

public class Filosofo implements Runnable{

	private static long inicio;
	private static long tempoLimite;
	private long inicioLocal;
	
	private static AtomicBoolean executando = new AtomicBoolean(false);
	
	private static int[] garfos;
	
	private int id;
	private int eGarfo;
	private int dGarfo;
	private int garfosAtuais = 0;
	private int garfoPosicao;
	
	private int execucoes;
	
	private static long tempoExecutando;
	
	public Filosofo(int id) {
		this.id = id;
		inicio = System.currentTimeMillis();
	}
		
	@Override
	public void run(){
			while(System.currentTimeMillis() - inicio < tempoLimite) {
				try {
					pensar();
					pegarGarfos();
					comer();
				}finally {
					largar();
				}
			}
			
	}
	
	
	private void pensar() {
		long tempoLocal = ThreadLocalRandom.current().nextLong(0, tempoExecutando);
		this.eGarfo = this.id - 1;

		if(this.id == garfos.length) {
			this.dGarfo = 0;
		}else {
			this.dGarfo = this.id;
		}
		
		try {
			Thread.sleep(tempoLocal);
			System.out.println("Filosofo " + this.id + " está pensando");
		}catch(Exception exc){
			System.out.println("Thread " + this.id + " interrompida");
			Thread.currentThread().interrupt();
		}
	}
	private void pegarGarfos() {
		this.inicioLocal = System.currentTimeMillis();
		long tempoLocal = ThreadLocalRandom.current().nextLong(0, tempoExecutando);
		
		if(executando.compareAndSet(false, true)) {
			while(System.currentTimeMillis() - this.inicioLocal < tempoLocal && this.garfosAtuais != 2 ) {
				
				if(garfosAtuais == 0) {
					this.garfoPosicao = ThreadLocalRandom.current().nextInt(1, 3);
					
					if(this.garfoPosicao%2 == 0) {
						this.garfoPosicao = eGarfo;
					}else {
						this.garfoPosicao = dGarfo;
					}
				}
				
				if(garfos[garfoPosicao] == -1) {
					garfos[garfoPosicao] = this.id;
					
					if(garfoPosicao == eGarfo) {
						System.out.println("Filosofo " + this.id + " conseguiu pegar o garfo a sua esquerda");
					}else {
						System.out.println("Filosofo " + this.id + " conseguiu pegar o garfo a sua direita");
					}
					
					this.garfosAtuais++;
					
				}else if(garfoPosicao == eGarfo) {
					garfoPosicao = dGarfo;
				}else if(garfoPosicao == dGarfo) {
					garfoPosicao = eGarfo;
				}
			}
		}
	}
	
	private void comer() {
		if((this.garfosAtuais == 2)) {
			long tempoLocal = ThreadLocalRandom.current().nextLong(0, tempoExecutando);

			executando.compareAndSet(true, false);
			
			try {
				Thread.sleep(tempoLocal);
				System.out.println("Filosofo "+ this.id + " começou a comer");
			}catch(Exception exc){
				System.out.println("Thread " + this.id + " interrompida");
				Thread.currentThread().interrupt();
			}
		}
	}
	
	private void largar() {
		if(this.garfosAtuais == 2) {

			executando.compareAndSet(true, false);
			System.out.println("Filosofo "+ this.id + " largou os garfos");
			this.garfosAtuais = 0;
			garfos[eGarfo] = -1;
			garfos[dGarfo] = -1;
			
			this.execucoes++;
			System.out.println("Filosofo "+ this.id + " comeu " + this.execucoes + " vez(es)");
			
		}else if(garfos[eGarfo] == this.id) {
			
			executando.compareAndSet(true, false);
			this.garfosAtuais = 0;
			System.out.println("Filosofo "+ this.id + " não conseguiu comer e largou o garfo esquerdo");
			garfos[eGarfo] = -1;
			
		}else if(garfos[dGarfo] == this.id) {
			
			executando.compareAndSet(true, false);
			this.garfosAtuais = 0;
			garfos[dGarfo] = -1;
			System.out.println("Filosofo "+ this.id + " não conseguiu comer e largou o garfo direito");
		}
	}
	
	public int getExecucoes() {
		return this.execucoes;
	}
	public int getID() {
		return this.id;
	}

	public static void setTempoLimite(long tempo) {
		tempoLimite = tempo;
	}
	public static void setTempoExecutando(long tempo) {
		tempoExecutando = tempo;
	}
	public static void setGarfos(int tamanho) {
		garfos = new int[tamanho];
		for(int i = 0; i < garfos.length; i++) {
			garfos[i] = -1;
		}
	}
}
