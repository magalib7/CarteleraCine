package modelo;

import java.sql.Connection;
import java.util.Map;

import controlador.Coordinador;
import net.sf.jasperreports.engine.JasperExportManager;
import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.JasperPrint;
import net.sf.jasperreports.engine.JasperReport;
import net.sf.jasperreports.engine.util.JRLoader;
import net.sf.jasperreports.view.JasperViewer;

public class MostrarReporte {
	private Coordinador miCoordinador;
	private JasperReport report;
	private JasperPrint reportFilled;
	private JasperViewer viewer;
	private String rutaReporte = "C:\\Users\\magali\\reportes\\"; //ruta donde esta/se compila el reporte .jasper
	private String exportarReporte = rutaReporte + "ReportPeliculas.pdf";//donde se exporta o guarda el pdf y el nombre con el que se guarda
	
	
	public Coordinador getMiCoordinador() {
		return miCoordinador;
	}
	public void setMiCoordinador(Coordinador miCoordinador) {
		this.miCoordinador = miCoordinador;
	}
	
	public void reporte() {
		Conexion connection = new Conexion();
		Connection con = Conexion.getConnection();
		
		try {
			report= (JasperReport) JRLoader.loadObjectFromFile(rutaReporte+"ReportPeliculas.jasper");
			reportFilled = JasperFillManager.fillReport(report, null, con);				//fillReport(report, (Map<String, Object>) con);
			showViewer();
			
		}catch(Exception e) {
			e.printStackTrace();
		}
		
		
	}
	public void showViewer() {
		// TODO Auto-generated method stub
		viewer= new JasperViewer(reportFilled, false);
		viewer.setVisible(true);
	}
	
	public void exportar() {
		Conexion connection = new Conexion();
		Connection con = Conexion.getConnection();
		
		try {
			report= (JasperReport) JRLoader.loadObjectFromFile(rutaReporte+"ReportPeliculas.jasper");
			reportFilled = JasperFillManager.fillReport(report, null, con);
			
			JasperExportManager.exportReportToPdfFile(reportFilled, exportarReporte); 
			System.out.println("Reporte exportado a PDF: " + exportarReporte);

		}catch(Exception e) {
			e.printStackTrace();
			
		}
	}

}
