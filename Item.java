 public abstract class Item {
    private static int contadorId = 1;
    private int id;
    private String titulo;
    private boolean estado;
    
       public Item() {
        this.id = contadorId++;
    }

    public int getId() {
       
        return id;
    }

    public String getTitulo() {
        return titulo;
    }
    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }
    public boolean isEstado() {
        return estado;
    }
    public void setEstado(boolean estado) {
        this.estado = estado;
    }
}
