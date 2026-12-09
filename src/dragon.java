public class dragon { //Atributos
    private String nombre;
    private int vida;
    private int hambre;
    private int llamaradas;
    private int dañoLlamarada;
    private int daño;
    private String tipo;
    private String habitad;

    //Constructor

    public dragon(String nombre, int vida, int hambre, int llamaradas, int dañoLlamarada, int daño, String tipo, String habitad) {
        this.nombre = nombre;
        this.vida = vida;
        this.hambre = hambre;
        this.llamaradas = llamaradas;
        this.dañoLlamarada = dañoLlamarada;
        this.daño = daño;
        this.tipo = tipo;
        this.habitad = habitad;
    }

    // GETIN Y SETER


    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getVida() {
        return vida;
    }

    public void setVida(int vida) {
        this.vida = vida;
    }

    public int getHambre() {
        return hambre;
    }

    public void setHambre(int hambre) {
        this.hambre = hambre;
    }

    public int getLlamaradas() {
        return llamaradas;
    }

    public void setLlamaradas(int llamaradas) {
        this.llamaradas = llamaradas;
    }

    public int getDañoLlamarada() {
        return dañoLlamarada;
    }

    public void setDañoLlamarada(int dañoLlamarada) {
        this.dañoLlamarada = dañoLlamarada;
    }

    public int getDaño() {
        return daño;
    }

    public void setDaño(int daño) {
        this.daño = daño;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public String getHabitad() {
        return habitad;
    }

    public void setHabitad(String habitad) {
        this.habitad = habitad;
    }

    @Override
    public String toString() {
        return "dragon{" +
                "nombre='" + nombre + '\'' +
                ", vida=" + vida +
                ", hambre=" + hambre +
                ", llamaradas=" + llamaradas +
                ", dañoLlamarada=" + dañoLlamarada +
                ", daño=" + daño +
                ", tipo='" + tipo + '\'' +
                ", habitad='" + habitad + '\'' +
                '}';
    }
}

