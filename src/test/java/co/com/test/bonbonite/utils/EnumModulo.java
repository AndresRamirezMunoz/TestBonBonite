package co.com.test.bonbonite.utils;

import java.util.Arrays;

public enum EnumModulo {

    ZAPATOS("zapatos"),
    BOLSOS("bolsos"),
    CINTURONES("cinturones"),
    ACCESORIOS("accesorios"),
    OUTLET("outlet"),
    MI_CUENTA("mi cuenta"),
    CARRITO("carrito"),;

    private final String nombre;

    EnumModulo(String nombre) {
        this.nombre = nombre;
    }

    public static EnumModulo from(String texto) {
        return Arrays.stream(values())
                .filter(m -> m.nombre.equalsIgnoreCase(texto))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("Módulo no válido: " + texto));
    }
}