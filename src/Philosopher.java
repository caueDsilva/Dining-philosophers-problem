public class Philosopher {

    private final String name;
    private final Garfo garfoEsquerdo;
    private final Garfo garfoDireito;

    public Philosopher(String name, Garfo garfoEsquerdo, Garfo garfoDireito){
        this.name = name;
        this.garfoEsquerdo = garfoEsquerdo;
        this.garfoDireito = garfoDireito;
    }

    public void pensar() throws InterruptedException {
        System.out.println("Filosofo "+ this.name + " pensando...");
        Thread.sleep(1000 + (int) (Math.random() * 2000)); // tempo de pensar
    }

    public void comer() throws InterruptedException {
        synchronized (garfoEsquerdo){
            if(!garfoEsquerdo.pegar()){
                System.out.println("Garfo esquerdo indisponivel...");
                return;
            }
            System.out.println("Filosofo " + this.name + " pegou garfo esquerdo...");

            synchronized (garfoDireito){
                if(!garfoDireito.pegar()){
                    System.out.println("Garfo direito indisponivel...");
                    garfoEsquerdo.largar();
                    return;
                }
                System.out.println("Filosofo " + this.name + " pegou garfo direito...");
                System.out.println("Filosofo " + this.name  + " comendo...");
                Thread.sleep(1000 + (int) (Math.random() * 2000)); // tempo de comer
                garfoDireito.largar();
            }
            garfoEsquerdo.largar();
            System.out.println("Filosofo " + this.name + " largou garfos...");
        }
    }

    public void iniciar(){
        try{
            while (true){
                this.pensar();
                this.comer();
            }
        } catch (InterruptedException e){
            Thread.currentThread().interrupt();
        }
    }
}
