package controllers;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import Helpers.Database;
import models.ServicoModel;

public class ServicoController {
	Connection conn;
	
	public ServicoController() {
		conn = new Database().Connect();
	}
	
	public List<ServicoModel> getServicos(){
		List<ServicoModel> sv = new ArrayList<>();
		
		try {
			PreparedStatement ps = conn.prepareStatement("SELECT \r\n"
					+ "    Servico.ID,\r\n"
					+ "    Servico.Cliente AS ClienteID,\r\n"
					+ "    Cliente.Nome AS Cliente,\r\n"
					+ "    Servico.Orcamento AS OrcamentoID,\r\n"
					+ "    Orcamento.Descricao AS Orcamento,\r\n"
					+ "    Servico.Data_Inicio,\r\n"
					+ "    Servico.Data_Fim,\r\n"
					+ "    Servico.Data_Fim_Prevista,\r\n"
					+ "    Servico.Status\r\n"
					+ "FROM Servico\r\n"
					+ "INNER JOIN Cliente \r\n"
					+ "    ON Servico.Cliente = Cliente.ID\r\n"
					+ "INNER JOIN Orcamento\r\n"
					+ "    ON Servico.Orcamento = Orcamento.ID;");
			ResultSet rs = ps.executeQuery();
			
			while(rs.next()) {
				sv.add(new ServicoModel(
						rs.getInt("ID"),
						rs.getInt("ClienteID"),
						rs.getInt("OrcamentoID"),
						rs.getDate("Data_Inicio"),
						rs.getDate("Data_Fim_Prevista"),
						rs.getDate("Data_Fim"),
						rs.getString("Status"),
						rs.getString("Cliente"),
						rs.getString("Orcamento")
						));
			}
			
			ps.close();
		}
		catch(Exception e){
			e.printStackTrace();
		}
		
		return sv;
	}
	
	public ServicoModel getServico(int id){
		ServicoModel sm = new ServicoModel();
		
		try {
			PreparedStatement ps = conn.prepareStatement("SELECT \r\n"
					+ "    Servico.ID,\r\n"
					+ "    Servico.Cliente AS ClienteID,\r\n"
					+ "    Cliente.Nome AS Cliente,\r\n"
					+ "    Servico.Orcamento AS OrcamentoID,\r\n"
					+ "    Orcamento.Descricao AS Orcamento,\r\n"
					+ "    Servico.Data_Inicio,\r\n"
					+ "    Servico.Data_Fim,\r\n"
					+ "    Servico.Data_Fim_Prevista,\r\n"
					+ "    Servico.Status\r\n"
					+ "FROM Servico\r\n"
					+ "INNER JOIN Cliente \r\n"
					+ "    ON Servico.Cliente = Cliente.ID\r\n"
					+ "INNER JOIN Orcamento\r\n"
					+ "    ON Servico.Orcamento=Orcamento.ID\r\n"
					+ "where Servico.ID = ?");
			ps.setInt(1, id);
			ResultSet rs = ps.executeQuery();
			
			rs.next();
			
			sm = new ServicoModel(
					rs.getInt("ID"),
					rs.getInt("ClienteID"),
					rs.getInt("OrcamentoID"),
					rs.getDate("Data_Inicio"),
					rs.getDate("Data_Fim_Prevista"),
					rs.getDate("Data_Fim"),
					rs.getString("Status"),
					rs.getString("Cliente"),
					rs.getString("Orcamento"));
			
			ps.close();
			
			ps.close();
		}
		catch(Exception e){
			e.printStackTrace();
		}
		
		return sm;
	}
	
	public List<ServicoModel> getServicosAbertos(){
		List<ServicoModel> sv = new ArrayList<>();
		
		try {
			PreparedStatement ps = conn.prepareStatement("Select * from Servicos where Status = 'Executando'");
			ResultSet rs = ps.executeQuery();
			
			while(rs.next()) {
				sv.add(new ServicoModel(
						rs.getInt("ID"),
						rs.getInt("Cliente"),
						rs.getInt("Orcamento"),
						rs.getDate("Data_Inicio"),
						rs.getDate("Data_Fim_Prevista"),
						rs.getDate("Data_Fim"),
						rs.getString("Status")
						));
			}
			
			ps.close();
		}
		catch(Exception e){
			e.printStackTrace();
		}
		
		return sv;
	}
	
	public void createServico(ServicoModel sm) {
	    try {
	        PreparedStatement ps = conn.prepareStatement(
	            "INSERT INTO Servico (Cliente, Orcamento, Data_Inicio, Data_Fim_Prevista, Data_Fim, Status) " +
	            "VALUES (?, ?, ?, ?, ?, ?)"
	        );

	        ps.setInt(1, sm.getClienteId());
	        ps.setInt(2, sm.getOrcamentoId());
	        ps.setDate(3, sm.getDataInicio());
	        ps.setDate(4, sm.getDataFimPrevista());
	        ps.setDate(5, sm.getDataFim());
	        ps.setString(6, sm.getStatus());

	        ps.executeUpdate();
	        ps.close();
	    }
	    catch(Exception e){
	        e.printStackTrace();
	    }
	}
	
	public void updateServico(ServicoModel sm, int id) {
		try {
			PreparedStatement ps = conn.prepareStatement("update Servico set Cliente = ?, Orcamento = ?, Data_Inicio = ?, Data_Fim_Prevista = ?, Data_Fim = ?, Status = ?  where id = ?");
			ps.setInt(1, sm.getClienteId());
			ps.setInt(2, sm.getOrcamentoId());
			ps.setDate(3, sm.getDataInicio());
			ps.setDate(4, sm.getDataFimPrevista());
			ps.setDate(5, sm.getDataFim());
			ps.setString(6, sm.getStatus());
			ps.setInt(7, id);
			
			ps.executeUpdate();
			ps.close();
		}
		catch(Exception e){
			e.printStackTrace();
		}
	}
	
	public List<String[]> getServicoRelatorio(String mes, String ano){
		String sqlCommand = "SELECT\r\n"
				+ "    COUNT(s.ID) AS Qte_Serviços,\r\n"
				+ "    SUM(CASE WHEN s.Data_Fim IS NOT NULL AND s.Data_Fim > s.Data_Fim_Prevista THEN 1 ELSE 0 END) AS Qte_Serviços_Extendidos,\r\n"
				+ "    SUM(CASE WHEN s.Status = 'Executando' THEN 1 ELSE 0 END) AS Qte_Serviços_Executando,\r\n"
				+ "    SUM(CASE WHEN s.Status = 'Finalizado' THEN 1 ELSE 0 END) AS Qte_Serviços_Finalizados,\r\n"
				+ "    SUM(CASE WHEN s.Status = 'Cancelado' THEN 1 ELSE 0 END) AS Qte_Serviços_Cancelados,\r\n"
				+ "\r\n"
				+ "    -- SOMENTE valor dos SERVIÇOS FINALIZADOS\r\n"
				+ "    SUM(CASE WHEN s.Status = 'Finalizado' THEN o.Valor ELSE 0 END) AS Valor_Faturado\r\n"
				+ "\r\n"
				+ "FROM Servico s\r\n"
				+ "INNER JOIN Orcamento o ON o.ID = s.Orcamento\r\n"
				+ "WHERE \r\n"
				+ "    MONTH(s.Data_Inicio) = ?\r\n"
				+ "    AND YEAR(s.Data_Inicio) = ?;";
		String[] relatorio = new String[6];
		
		try {
		PreparedStatement ps = conn.prepareStatement(sqlCommand);
		
		ps.setString(1, mes);
		ps.setString(2, ano);
		
		ResultSet rs = ps.executeQuery();
		
		if(rs.next()) {
			relatorio[0] = rs.getString("Qte_Serviços");
			relatorio[1] = rs.getString("Qte_Serviços_Extendidos");
			relatorio[2] = rs.getString("Qte_Serviços_Executando");
			relatorio[3] = rs.getString("Qte_Serviços_Finalizados");
			relatorio[4] = rs.getString("Qte_Serviços_Cancelados");
			relatorio[5] = rs.getString("Valor_Faturado");
		}
		
		}
		catch(Exception e){
			e.printStackTrace();
		}
		List<String[]> result = new ArrayList<>();
		result.add(relatorio);
		return result;
	} 
	
	public String[] getClientes() {
		List<String> clientes = new ArrayList<String>();
		
		try {
			PreparedStatement ps = conn.prepareStatement("Select Nome from Cliente");
			ResultSet rs = ps.executeQuery();
			
			while(rs.next()) {
				clientes.add(rs.getString("Nome"));
			}
		}
		catch(Exception e){
			e.printStackTrace();
		}
		return (String[]) clientes.toArray(new String[0]);
	}
	
	public String[] getOrcamentos() {
		List<String> orcamentos = new ArrayList<String>();
		
		try {
			PreparedStatement ps = conn.prepareStatement("Select Descricao from Orcamento");
			ResultSet rs = ps.executeQuery();
			
			while(rs.next()) {
				orcamentos.add(rs.getString("Descricao"));
			}
		}
		catch(Exception e){
			e.printStackTrace();
		}
		return (String[]) orcamentos.toArray(new String[0]);
	}
	
	public int getOrcamentoIndex(String name) {
		int index = 0;
		try {
			PreparedStatement ps = conn.prepareStatement("Select ID from Servico where Nome = ?");
			ps.setString(1, name);
			ResultSet rs = ps.executeQuery();
			
			if(rs.next()) {
				index = Integer.valueOf(rs.getString(1));
			}
		}
		catch(Exception e){
			e.printStackTrace();
		}
		
		System.out.println(index);
		return index;
	}
	
	public int getClientIndex(String name) {
		int index = 0;
		try {
			PreparedStatement ps = conn.prepareStatement("Select ID from Cliente where Nome = ?");
			ps.setString(1, name);
			ResultSet rs = ps.executeQuery();
			
			if(rs.next()) {
				index = Integer.valueOf(rs.getString(1));
			}
		}
		catch(Exception e){
			e.printStackTrace();
		}
		return index;
	}
}
