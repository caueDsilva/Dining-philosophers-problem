//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        // Criar 5 garfos
        Garfo[] garfos = new Garfo[5];
        for (int i = 0; i < 5; i++) {
            garfos[i] = new Garfo(i + 1);
        }

        // Criar 5 filósofos, cada um com um garfo da esquerda e um da direita
        Philosopher[] filosofos = new Philosopher[5];
        filosofos[0] = new Philosopher("Aristóteles", garfos[0], garfos[1]);
        filosofos[1] = new Philosopher("Platão", garfos[1], garfos[2]);
        filosofos[2] = new Philosopher("Sócrates", garfos[2], garfos[3]);
        filosofos[3] = new Philosopher("Kant", garfos[3], garfos[4]);
        filosofos[4] = new Philosopher("Descartes", garfos[4], garfos[0]); // último fecha o ciclo

        // Aqui você pode iniciar cada filósofo em uma thread, por exemplo:
        for (Philosopher f : filosofos) {
            new Thread(() -> f.iniciar()).start();
        }

    }
}