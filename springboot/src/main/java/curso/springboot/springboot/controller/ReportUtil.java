package curso.springboot.springboot.controller;

import java.io.File;
import java.io.Serializable;
import java.util.HashMap;
import java.util.List;

import org.springframework.stereotype.Component;

import jakarta.servlet.ServletContext;
import net.sf.jasperreports.engine.JasperExportManager;
import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.JasperPrint;
import net.sf.jasperreports.engine.data.JRAbstractBeanDataSource;
import net.sf.jasperreports.engine.data.JRBeanCollectionDataSource;

@Component
public class ReportUtil implements Serializable {

	private static final long serialVersionUID = 1L;
	
	/*Retorna relatorio em pdf Byte para dowload no navegador*/
	public byte[] gerarRelatorioPDF(List listadeDados, String relatorio, ServletContext servletContext)throws Exception {
		
		/*Cria a lista de dados para o relatorio com nossa lista de objetos para imprimir*/
		JRAbstractBeanDataSource jrabds = new JRBeanCollectionDataSource(listadeDados);
		
		/*Carrega o caminho do arquvo jasper compilado*/
		String caminho = servletContext.getRealPath("relatorio")
				+ File.separator + relatorio +".jasper";
		/*Carrega o arquivo Jasper passando os dados*/
		JasperPrint impressora = JasperFillManager.fillReport(caminho, new HashMap(), jrabds);
		
		/*Exporta para byte[] para fazer o download do PDF*/
		return JasperExportManager.exportReportToPdf(impressora);
	}

}
