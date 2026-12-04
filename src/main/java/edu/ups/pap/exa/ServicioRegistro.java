package edu.ups.pap.exa;

public final class ServicioRegistro implements Registro {
    private Registro registro;

    public ServicioRegistro(Registro registro) {
        this.registro = registro;
    }

    public void suscribir(OyenteRegistro oyente) {
        // TODO
    }

    public void desuscribir(OyenteRegistro oyente) {
        // TODO
    }

    @Override
    public boolean registrar(Solicitud solicitud) {
        // TODO
        return false;
    }
}
