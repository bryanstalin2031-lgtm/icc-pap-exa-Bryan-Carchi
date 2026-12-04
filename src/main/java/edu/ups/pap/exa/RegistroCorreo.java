package edu.ups.pap.exa;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public final class RegistroCorreo implements Registro {
    private final Registro siguiente;

    private static final Pattern p = Pattern.compile("?<local>[A-Za-z0-9](?:[A-Za-z0-9.-_]*[A-za-z0-9]?)@?<dominio>(est.upe.edu.ec)");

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
        if(solicitud == null || solicitud.correo() ==null){
            return false;
        }
        Matcher m = p.matcher(solicitud.correo());
        if(!m.matches()){
            return false;
        }
        String dominio = m.group("dominio");
        return true;
    }
}
