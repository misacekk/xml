import javax.xml.parsers.DocumentBuilderFactory;
import org.w3c.dom.*;

public class NactiXML {
    public static void main(String[] args) throws Exception {
        var db = DocumentBuilderFactory.newInstance();
        var builder = db.newDocumentBuilder();
        var doc = builder.parse("studenti.xml");

        NodeList list = doc.getElementsByTagName("student");

        for (int i = 0; i < list.getLength(); i++) {
            Element student = (Element) list.item(i);
            String jmeno = student.getElementsByTagName("jmeno").item(0).getTextContent();
            String vek = student.getElementsByTagName("vek").item(0).getTextContent();
            System.out.println(jmeno + " (" + vek+")");
        }
    }
}