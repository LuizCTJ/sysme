package controllers;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import Helpers.Database;
import models.OrcamentoModel;

public class OrcamentoController {
	Connection conn;
	
	public OrcamentoController() {
		conn = new Database().Connect();
	}
	
	public List<OrcamentoModel> getOrcamentos(){
		List<OrcamentoModel> om = new ArrayList<>();
		
		try {
			PreparedStatement ps = conn.prepareStatement("Select Orcamento.ID, Orcamento.Valor, Orcamento.Descricao, Orcamento.Cliente as ClienteID, Orcamento.Duracao, Orcamento.Status, Cliente.Nome as Cliente from Orcamento INNER JOIN Cliente ON Orcamento.Cliente=Cliente.ID");
			ResultSet rs = ps.executeQuery();
			
			while(rs.next()) {
				om.add(new OrcamentoModel(
						rs.getInt("ID"),
						rs.getBigDecimal("Valor"),
						rs.getString("Descricao"),
						rs.getInt("ClienteID"),
						rs.getInt("Duracao"),
						rs.getString("Status"),
						rs.getString("Cliente")
						));
			}
			
			ps.close();
		}
		catch(Exception e){
			e.printStackTrace();
		}
		
		return om;
	}
	
	public OrcamentoModel getOrcamento(int id) {
		OrcamentoModel om = new OrcamentoModel();
		
		try {
			PreparedStatement ps = conn.prepareStatement("Select Orcamento.ID, Orcamento.Valor, Orcamento.Descricao, Orcamento.Cliente as ClienteID, Orcamento.Duracao, Orcamento.Status, Cliente.Nome as Cliente from Orcamento INNER JOIN Cliente ON Orcamento.Cliente=Cliente.ID where Orcamento.ID = ?");
			ps.setInt(1, id);
			ResultSet rs = ps.executeQuery();
			
			rs.next();
			
			om = new OrcamentoModel(
					rs.getInt("ID"),
					rs.getBigDecimal("Valor"),
					rs.getString("Descricao"),
					rs.getInt("ClienteID"),
					rs.getInt("Duracao"),
					rs.getString("Status"),
					rs.getString("Cliente"));
			
			ps.close();
		}
		catch(Exception e) {
			e.printStackTrace();
		}
		
		return om;
	}
	
	public List<String[]> getOrcamentoRelatorio(String mes, String ano){
		String sqlCommand = "SELECT \r\n"
				+ "    COUNT(o.ID) AS Qte_Orcamentos,\r\n"
				+ "    SUM(CASE WHEN o.Status = 'Cancelado' THEN 1 ELSE 0 END) AS Qte_Orcamentos_Cancelados,\r\n"
				+ "    SUM(CASE WHEN o.Status = 'Pendente' THEN 1 ELSE 0 END) AS Qte_Orcamentos_Pendentes,\r\n"
				+ "    SUM(CASE WHEN o.Status = 'Aprovado' THEN 1 ELSE 0 END) AS Qte_Orcamentos_Aprovados\r\n"
				+ "FROM Orcamento o\r\n"
				+ "LEFT JOIN Servico s ON s.Orcamento = o.ID\r\n"
				+ "WHERE \r\n"
				+ "    s.ID IS NOT NULL\r\n"
				+ "    AND MONTH(s.Data_Inicio) = ?\r\n"
				+ "    AND YEAR(s.Data_Inicio) = ?;";
		String[] relatorio = new String[4];
		
		try {
		PreparedStatement ps = conn.prepareStatement(sqlCommand);
		
		ps.setString(1, mes);
		ps.setString(2, ano);
		
		ResultSet rs = ps.executeQuery();
		
		if(rs.next()) {
			relatorio[0] = rs.getString("Qte_Orcamentos");
			relatorio[1] = rs.getString("Qte_Orcamentos_Cancelados");
			relatorio[2] = rs.getString("Qte_Orcamentos_Pendentes");
			relatorio[3] = rs.getString("Qte_Orcamentos_Aprovados");
		}
		
		}
		catch(Exception e){
			e.printStackTrace();
		}
		List<String[]> result = new ArrayList<>();
		result.add(relatorio);
		return result;
	}
	
	public void createOrcamento(OrcamentoModel om) {
		try {
			PreparedStatement ps = conn.prepareStatement("INSERT into Orcamento (Valor, Descricao, Cliente, Duracao, Status) values (?,?,?,?,?)");
			ps.setBigDecimal(1, om.getValor());
			ps.setString(2, om.getDescricao());
			ps.setInt(3, om.getClienteId());
			ps.setInt(4, om.getDuracao());
			ps.setString(5, om.getStatus());
			
			ps.executeUpdate();
			ps.close();
		}
		catch(Exception e){
			e.printStackTrace();
		}
	}
	
	public void updateOrcamentos(OrcamentoModel om, int id) {
		try {
			PreparedStatement ps = conn.prepareStatement("update Orcamento set Valor = ?, Descricao = ?, Cliente = ?, Duracao = ?, Status = ? where id = ?");
			ps.setBigDecimal(1, om.getValor());
			ps.setString(2, om.getDescricao());
			ps.setInt(3, om.getClienteId());
			ps.setInt(4, om.getDuracao());
			ps.setString(5, om.getStatus());
			ps.setInt(6, id);
			
			ps.executeUpdate();
			ps.close();
		}
		catch(Exception e){
			e.printStackTrace();
		}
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
	
}
