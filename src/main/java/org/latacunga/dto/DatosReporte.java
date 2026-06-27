package org.latacunga.dto;

import java.io.Serializable;
import java.util.List;
import java.util.Map;

public class DatosReporte implements Serializable {
    private static final long serialVersionUID = 1L;

    private String nombreReporte;
    private String nombreArchivo;
    private String formato;
    private Map<String, Object> parametros;
    private Boolean dataSource;
    private List<?> dataList;
    private String urlWebService;

    public DatosReporte() {
    }

    public String getNombreReporte() {
        return nombreReporte;
    }

    public void setNombreReporte(String nombreReporte) {
        this.nombreReporte = nombreReporte;
    }

    public String getNombreArchivo() {
        return nombreArchivo;
    }

    public void setNombreArchivo(String nombreArchivo) {
        this.nombreArchivo = nombreArchivo;
    }

    public String getFormato() {
        return formato;
    }

    public void setFormato(String formato) {
        this.formato = formato;
    }

    public Map<String, Object> getParametros() {
        return parametros;
    }

    public void setParametros(Map<String, Object> parametros) {
        this.parametros = parametros;
    }

    public Boolean getDataSource() {
        return dataSource;
    }

    public void setDataSource(Boolean dataSource) {
        this.dataSource = dataSource;
    }

    public List<?> getDataList() {
        return dataList;
    }

    public void setDataList(List<?> dataList) {
        this.dataList = dataList;
    }

    public String getUrlWebService() {
        return urlWebService;
    }

    public void setUrlWebService(String urlWebService) {
        this.urlWebService = urlWebService;
    }

    @Override
    public String toString() {
        return "DatosReporte{" +
                "nombreReporte='" + nombreReporte + '\'' +
                ", nombreArchivo='" + nombreArchivo + '\'' +
                ", formato='" + formato + '\'' +
                ", parametros=" + parametros +
                ", dataSource=" + dataSource +
                ", dataList=" + dataList +
                ", urlWebService='" + urlWebService + '\'' +
                '}';
    }
}
