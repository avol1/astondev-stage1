package adapter;

import java.util.Objects;

public class XmlToJsonAdapter implements JsonDataProvider {
    private final SOAPService soapService;

    public XmlToJsonAdapter(SOAPService soapService) {
        this.soapService = Objects.requireNonNull(soapService);
    }

    @Override
    public String getJsonData() {
        String xml = soapService.receive();
        return convertXmlToJson(xml);
    }

    private String convertXmlToJson(String xml) {
        return "{\"data\": \"" + xml + "\"}";
    }
}
