package gt.prueba.productosinventario.Controlador;

import gt.prueba.productosinventario.Modelo.TipoCambioModelo;
import gt.prueba.productosinventario.Service.BanguatSoapService;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/tipo-cambio")
@CrossOrigin(origins = "*")

public class TipoCambioController {
    private final BanguatSoapService banguatSoapService;

    public TipoCambioController(BanguatSoapService banguatSoapService) {
        this.banguatSoapService = banguatSoapService;
    }

    @GetMapping
    public TipoCambioModelo getTipoCambioDia() throws Exception {
        return banguatSoapService.obtenerTipoCambioDelDia();
    }
}
