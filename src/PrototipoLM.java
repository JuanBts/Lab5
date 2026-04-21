class PrototipoLM extends CocheDeCarrera {
    private boolean sistemaHibrido;

    public PrototipoLM(String marca, String modelo, int velocidadMaxima, boolean sistemaHibrido) {
        super(marca, modelo, velocidadMaxima);
        this.sistemaHibrido = sistemaHibrido;
    }

    @Override
    public void competir() {
        if (sistemaHibrido) {
            System.out.println("Compitiendo con sistema híbrido ");
        } else {
            System.out.println("Compitiendo con motor de combustión ");
        }
    }
}