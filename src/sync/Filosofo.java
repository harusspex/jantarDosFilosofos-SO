package sync;


import java.util.concurrent.ThreadLocalRandom;
import java.util.concurrent.atomic.AtomicBoolean;

public class Filosofo implements Runnable{
	
	private static long inicio = System.currentTimeMillis();
	private static long tempoLimite = 601;
	private long inicioLocal;
	
	private static AtomicBoolean executando = new AtomicBoolean(false);
	
	private static int[] garfos = {-1, -1, -1, -1, -1};
	
	private int id;
	private int eGarfo;
	private int dGarfo;
	private int garfosAtuais = 0;
	private int garfoPosicao;
	
	private int execucoes;
	
	private long tempoExecutando;
	
	public Filosofo(int id) {
		this.id = id;
	}
		
	@Override
	public void run(){
			while(System.currentTimeMillis() - inicio < tempoLimite) {
				
				try {
					do {
						pensar();
						pegarGarfos();
					}while(!(this.garfosAtuais == 2));
					comer();
				}finally {
					largar();
					this.execucoes++;
					System.out.println("Filosofo "+ this.id + " comeu " + this.execucoes + " vez(es)");
				}
			}
			
	}
	
	
	public void pensar() {
		this.tempoExecutando = ThreadLocalRandom.current().nextInt(101);
		
		largar();
		
		this.eGarfo = this.id - 1;

		if(this.id == 5) {
			this.dGarfo = 0;
		}else {
			this.dGarfo = this.id;
		}
		
		try {
			Thread.sleep(this.tempoExecutando);
			System.out.println("Filosofo " + this.id + " está pensando");
		}catch(Exception exc){
			System.out.println("Thread " + this.id + " interrompida");
			Thread.currentThread().interrupt();
		}
	}
	public void pegarGarfos() {
		this.tempoExecutando = ThreadLocalRandom.current().nextInt(101);
		this.inicioLocal = System.currentTimeMillis();
		
		if(executando.compareAndSet(false, true)) {
			while(System.currentTimeMillis() - this.inicioLocal < this.tempoExecutando && this.garfosAtuais != 2 ) {
				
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
	
	public void comer() {
			executando.compareAndSet(true, false);
			
			this.tempoExecutando = ThreadLocalRandom.current().nextInt(101);
			System.out.println("Filosofo "+ this.id + " começou a comer");
			
			try {
				Thread.sleep(this.tempoExecutando);
			}catch(Exception exc){
				System.out.println("Thread " + this.id + " interrompida");
				Thread.currentThread().interrupt();
			}
	}
	
	public void largar() {
		if(this.garfosAtuais == 2) {

			executando.compareAndSet(true, false);
			this.garfosAtuais = 0;
			garfos[eGarfo] = -1;
			garfos[dGarfo] = -1;
			System.out.println("Filosofo "+ this.id + " largou os garfos");
			
		}else if(garfos[eGarfo] == this.id) {
			
			executando.compareAndSet(true, false);
			this.garfosAtuais = 0;
			System.out.println("Filosofo "+ this.id + " não conseguiu comer");
			garfos[eGarfo] = -1;
			
		}else if(garfos[dGarfo] == this.id) {
			
			executando.compareAndSet(true, false);
			this.garfosAtuais = 0;
			garfos[dGarfo] = -1;
			System.out.println("Filosofo "+ this.id + " não conseguiu comer");
		}
	}
	
	public int getExecucoes() {
		return this.execucoes;
	}
	public int getID() {
		return this.id;
	}
}
