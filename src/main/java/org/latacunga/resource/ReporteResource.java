package org.latacunga.resource;

import org.latacunga.dto.DatosReporte;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.io.InputStream;
import java.util.HashMap;
import java.util.Map;
import javax.sql.DataSource;
import java.sql.Connection;

import net.sf.jasperreports.engine.JasperCompileManager;
import net.sf.jasperreports.engine.JasperExportManager;
import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.JasperPrint;
import net.sf.jasperreports.engine.JasperReport;

@RestController
@RequestMapping("/reporte")
public class ReporteResource {

    @Autowired
    private DataSource dataSource;

    @PostMapping
    public ResponseEntity<?> generarReporte(@RequestBody DatosReporte datosReporte) {
        try (Connection conn = dataSource.getConnection()) {
            String nombreReporte = datosReporte.getNombreReporte();
            System.out.println("=== GENERAR REPORTE === Nombre: " + nombreReporte + ", Formato: " + datosReporte.getFormato());
            if (nombreReporte == null) {
                return new ResponseEntity<>("Nombre de reporte no especificado", HttpStatus.BAD_REQUEST);
            }

            String jrxmlPath;
            if (nombreReporte.contains("productoLista") || nombreReporte.contains("Capacitacion")) {
                jrxmlPath = "Reportes/Capacitacion/Capacitacion.jrxml";
            } else if (nombreReporte.contains("cuentas")) {
                jrxmlPath = "Reportes/Capacitacion/cuentas.jrxml";
            } else {
                if (nombreReporte.startsWith("Reportes/")) {
                    jrxmlPath = nombreReporte;
                } else {
                    jrxmlPath = "Reportes/Capacitacion/" + nombreReporte + ".jrxml";
                }
            }

            InputStream reportStream = new org.springframework.core.io.ClassPathResource(jrxmlPath).getInputStream();
            JasperReport jasperReport = JasperCompileManager.compileReport(reportStream);

            Map<String, Object> parameters = datosReporte.getParametros();
            if (parameters == null) {
                parameters = new HashMap<>();
            }

            JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, parameters, conn);

            byte[] reportBytes;
            MediaType mediaType;

            // Código "02" es EXCEL en la enum del frontend (ReporteFormato)
            if ("02".equals(datosReporte.getFormato())) {
                reportBytes = exportarAExcel(jasperPrint);
                mediaType = MediaType.parseMediaType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");
            } else {
                reportBytes = JasperExportManager.exportReportToPdf(jasperPrint);
                mediaType = MediaType.APPLICATION_PDF;
            }

            if (reportBytes == null) {
                return new ResponseEntity<>("Error al generar el reporte", HttpStatus.INTERNAL_SERVER_ERROR);
            }

            return ResponseEntity.ok()
                    .contentType(mediaType)
                    .body(reportBytes);
        } catch (Exception e) {
            e.printStackTrace();
            return new ResponseEntity<>(e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    private byte[] exportarAExcel(JasperPrint jasperPrint) throws Exception {
        net.sf.jasperreports.engine.export.ooxml.JRXlsxExporter exporter = new net.sf.jasperreports.engine.export.ooxml.JRXlsxExporter();
        java.io.ByteArrayOutputStream baos = new java.io.ByteArrayOutputStream();
        exporter.setExporterInput(new net.sf.jasperreports.export.SimpleExporterInput(jasperPrint));
        exporter.setExporterOutput(new net.sf.jasperreports.export.SimpleOutputStreamExporterOutput(baos));

        net.sf.jasperreports.export.SimpleXlsxReportConfiguration configuration = new net.sf.jasperreports.export.SimpleXlsxReportConfiguration();
        configuration.setOnePagePerSheet(false);
        configuration.setDetectCellType(true);
        configuration.setRemoveEmptySpaceBetweenRows(true);
        configuration.setRemoveEmptySpaceBetweenColumns(true);
        configuration.setWhitePageBackground(false);
        exporter.setConfiguration(configuration);

        exporter.exportReport();
        return baos.toByteArray();
    }
}
