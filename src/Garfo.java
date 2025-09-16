public class Garfo {
    private boolean isAvailable;
    private int id;

    public Garfo(int id) {
        this.id = id;
        this.isAvailable = true;
    }

    public int getId() {
        return id;
    }

    public void setId( int id) {
        this.id = id;
    }

    public Garfo() {
        this.isAvailable = true;
    }

    public synchronized boolean pegar() { ///  A metodo synchronized garante que apenas uma thread possa acessar esse metodo por vez
        if (isAvailable) {
            isAvailable = false;
            return true;
        }
        return false;
    }

    public synchronized void largar() { /// A metodo synchronized garante que apenas uma thread possa acessar esse metodo por vez
        isAvailable = true;
    }

    public boolean isAvailable() {
        return isAvailable;
    }
}
