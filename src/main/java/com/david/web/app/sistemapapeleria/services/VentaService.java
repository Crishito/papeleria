package com.david.web.app.sistemapapeleria.services;

import com.david.web.app.sistemapapeleria.models.DetalleCarro;
import com.david.web.app.sistemapapeleria.models.Usuario;

public interface VentaService {
    int registrarCompra(DetalleCarro carro, Usuario usuario);
}
