public class Operacion {
    private String tipo;          
    private Object origen;        
    private Object destino;       
    private String descripcion;   
    // Constructor completo
    public Operacion(String tipo, Object origen, Object destino, String descripcion) {
        this.tipo = tipo;
        this.origen = origen;
        this.destino = destino;
        this.descripcion = descripcion;
    }

    // GETTERS Y SETTERS
    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public Object getOrigen() {
        return origen;
    }

    public void setOrigen(Object origen) {
        this.origen = origen;
    }

    public Object getDestino() {
        return destino;
    }

    public void setDestino(Object destino) {
        this.destino = destino;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    /// Imprime en la consola el detalle formateado de la operación realizada es ideal
    //  para cuando listamos el historial de cambios del sistema.
     
    public void mostrarOperacion() {
        System.out.println("🔄 [" + tipo + "] - Detalle: " + descripcion);
    }
}