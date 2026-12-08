package com.example;

import org.apache.commons.lang3.StringUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class App
{
    private static final Logger logger = LogManager.getLogger(App.class);

    public static void main( String[] args )
    {
        logger.info("La aplicación se ha iniciado");

        String texto = "  Hola Maven con commons-lang3  ";
        System.out.println( "Texto original: [" + texto + "]" );
        System.out.println( "Texto sin espacios (trim): [" + StringUtils.trim( texto ) + "]" );
        System.out.println( "¿Está vacío? " + StringUtils.isBlank( texto ) );
        System.out.println( "Invertido: " + StringUtils.reverse( StringUtils.trim( texto ) ) );
        System.out.println( "Capitalizado: " + StringUtils.capitalize( "maven" ) );

        String usuario = "alumno";
        logger.info("Usuario conectado: {}", usuario);
        logger.warn("Ejemplo de mensaje de advertencia");
        logger.error("Ejemplo de mensaje de error");
    }
}
