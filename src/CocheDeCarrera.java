abstract class CocheDeCarrera{
    private String marca;
    private String modelo;
    private int velocidadMaxima;
    //contructor
    public CocheDeCarrera (String marca, String modelo, int velocidadMaxima){
        this.marca=marca;
        this.modelo=modelo;
        this.velocidadMaxima=velocidadMaxima;
    }
    public String getMarca(){
        return marca;

    }

    public void setMarca(String marca) {
        this.marca = marca;
    }
    public String getModelo(){
        return marca;

    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }
    public abstract void competir();
     public void mostrarDatos(){
         System.out .println("Marca"+ marca);
         System.out.println("Modelo"+ modelo);
         System.out.println("velocidad Maxima"+ velocidadMaxima+"km/h");
     }

}
