package edu.ups.pap.exa;

import java.util.Set;

public final class ConfiguracionRegistro {
    private ConfiguracionRegistro() {
    }

    private static final ConfiguracionRegistro instancia = new ConfiguracionRegistro();

    public static ConfiguracionRegistro obtenerInstancia() {
        return instancia;
    }

    public Set<String> dominiosPermitidos() {
        return Set.of("ups.edu.ec", "est.ups.edu.ec");
    }
}
