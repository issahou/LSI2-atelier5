package com.fstt;

import jakarta.ws.rs.ApplicationPath;
import jakarta.ws.rs.core.Application;

@ApplicationPath("/rest")
public class JAXRSConfiguration extends Application {
    // La classe peut être vide - elle active JAX-RS
}