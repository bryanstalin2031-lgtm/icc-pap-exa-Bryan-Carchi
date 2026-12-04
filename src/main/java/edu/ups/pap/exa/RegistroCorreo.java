package edu.ups.pap.exa;

import java.util.regex.Pattern;

public final class RegistroCorreo implements Registro {
    private final Registro siguiente;

    Pattern p = Pattern.compile("([A-Za-z0-9]+);([.-_]+");

    public RegistroCorreo(Registro siguiente) {
        this.siguiente = siguiente;
    }

    /**
     * (non-Javadoc)
     * Validar que la solicitud y el correo de esta no sean nulos
     * Validar que cumpla con la expresion regular
     * Validar que se registre siguiente.registrar(solicitud)
     * 
     * @see edu.ups.pap.exa.Registro#registrar(edu.ups.pap.exa.Solicitud)
     */
    @Override
    public boolean registrar(Solicitud solicitud) {
        // TODO
        return false;
    }
}
