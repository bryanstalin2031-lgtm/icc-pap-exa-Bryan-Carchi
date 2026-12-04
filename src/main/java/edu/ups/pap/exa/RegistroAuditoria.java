package edu.ups.pap.exa;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public final class RegistroAuditoria implements Registro {
    private final Registro siguiente;
    private final List<Intento> intentos = new ArrayList<>();

    public RegistroAuditoria(Registro siguiente) {
        this.siguiente = siguiente;
    }

    @Override
    public boolean registrar(Solicitud solicitud) {
        boolean aceptar = siguiente.registrar(solicitud);
        String codigo = solicitud == null ? null : solicitud.codigo();
        intentos.add(new Intento(codigo, aceptar));
        return aceptar;
    }

    public List<Intento> historial() {
        return List.copyOf(intentos);
    }
}
