package utils;

import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.PDPageContentStream;
import org.apache.pdfbox.pdmodel.font.PDType1Font;
import org.apache.pdfbox.pdmodel.font.Standard14Fonts;

import javax.swing.JOptionPane;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.io.File;
import java.awt.Desktop;
import java.util.List;

public class PDFUtils {

    public static void generarReporte(int totalProductos, int usuariosActivos,
                                      int enStock, int ordenes,
                                      List<String> topVendidos) {
        try {
            PDDocument doc = new PDDocument();
            PDPage page = new PDPage();
            doc.addPage(page);

            PDPageContentStream content = new PDPageContentStream(doc, page);

            // Márgenes
            float marginLeft = 50;
            float marginTop = 750;
            float leading = 20; // espacio entre líneas

            // Fuente título
            PDType1Font fontTitle = new PDType1Font(Standard14Fonts.FontName.HELVETICA_BOLD);
            PDType1Font fontText = new PDType1Font(Standard14Fonts.FontName.HELVETICA);

            // Escribir título
            content.beginText();
            content.setFont(fontTitle, 16);
            content.newLineAtOffset(marginLeft, marginTop);

            String fechaHora = new SimpleDateFormat("dd/MM/yyyy HH:mm").format(new Date());
            content.showText("Reporte generado el " + fechaHora);

            // Sección indicadores
            content.setFont(fontText, 12);
            content.newLineAtOffset(0, -leading * 2);
            content.showText("Total de productos: " + totalProductos);

            content.newLineAtOffset(0, -leading);
            content.showText("Usuarios activos: " + usuariosActivos);

            content.newLineAtOffset(0, -leading);
            content.showText("Productos en stock: " + enStock);

            content.newLineAtOffset(0, -leading);
            content.showText("Órdenes: " + ordenes);

            // Sección Top productos
            content.newLineAtOffset(0, -leading * 2);
            content.setFont(fontTitle, 14);
            content.showText("Top productos vendidos:");

            content.setFont(fontText, 12);
            for (String prod : topVendidos) {
                content.newLineAtOffset(20, -leading); // sangría
                content.showText("• " + prod);
                content.newLineAtOffset(-20, 0); // volver a margen normal
            }

            content.endText();
            content.close();

            // Carpeta de salida
            String carpeta = "reportes";
            File directorio = new File(carpeta);
            if (!directorio.exists()) {
                directorio.mkdirs();
            }

            // Nombre dinámico
            String nombreArchivo = generarNombreArchivo();
            File archivo = new File(directorio, nombreArchivo);

            doc.save(archivo);
            doc.close();

            // Mostrar ruta
            JOptionPane.showMessageDialog(null,
                    "Reporte generado en:\n" + archivo.getAbsolutePath(),
                    "Reporte PDF",
                    JOptionPane.INFORMATION_MESSAGE);

            // Abrir automáticamente
            if (Desktop.isDesktopSupported()) {
                Desktop.getDesktop().open(archivo);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private static String generarNombreArchivo() {
        SimpleDateFormat sdf = new SimpleDateFormat("HHmm_ddMM");
        String timestamp = sdf.format(new Date());
        return "reporte" + timestamp + ".pdf";
    }
}
