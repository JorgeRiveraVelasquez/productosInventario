package gt.prueba.productosinventario.Service;

import gt.prueba.productosinventario.Modelo.TipoCambioModelo;
import org.springframework.stereotype.Service;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.NodeList;
import org.xml.sax.InputSource;

import javax.xml.parsers.DocumentBuilderFactory;
import java.io.StringReader;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

@Service
public class BanguatSoapService {
    private static final String BANGUAT_URL = "https://www.banguat.gob.gt/variables/ws/TipoCambio.asmx";

    public TipoCambioModelo obtenerTipoCambioDelDia() throws Exception {
        String hoy = LocalDate.now().format(DateTimeFormatter.ofPattern("dd/MM/yyyy"));

        String soapXml = "<?xml version=\"1.0\" encoding=\"utf-8\"?>" +
                "<soap:Envelope xmlns:xsi=\"http://www.w3.org/2001/XMLSchema-instance\" " +
                "xmlns:xsd=\"http://www.w3.org/2001/XMLSchema\" " +
                "xmlns:soap=\"http://schemas.xmlsoap.org/soap/envelope/\">" +
                "<soap:Body>" +
                "<TipoCambioRango xmlns=\"http://www.banguat.gob.gt/variables/ws/\">" +
                "<fechainit>" + hoy + "</fechainit>" +
                "<fechafin>" + hoy + "</fechafin>" +
                "</TipoCambioRango>" +
                "</soap:Body>" +
                "</soap:Envelope>";

        HttpClient client = HttpClient.newHttpClient();
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(BANGUAT_URL))
                .header("Content-Type", "text/xml; charset=utf-8")
                .header("SOAPAction", "\"http://www.banguat.gob.gt/variables/ws/TipoCambioRango\"")
                .POST(HttpRequest.BodyPublishers.ofString(soapXml))
                .build();

        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

        Document doc = DocumentBuilderFactory.newInstance()
                .newDocumentBuilder()
                .parse(new InputSource(new StringReader(response.body())));

        NodeList nodosVar = doc.getElementsByTagName("Var");

        if (nodosVar.getLength() > 0) {
            Element varElement = (Element) nodosVar.item(nodosVar.getLength() - 1);
            String fecha = varElement.getElementsByTagName("fecha").item(0).getTextContent();
            String venta = varElement.getElementsByTagName("venta").item(0).getTextContent();

            return new TipoCambioModelo(fecha, Double.parseDouble(venta));
        }

        throw new RuntimeException("No se encontraron datos en Banguat para la fecha: " + hoy);
    }
}
