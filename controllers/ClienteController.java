package controllers;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import static javax.swing.JOptionPane.showMessageDialog;
import Helpers.Database;
import models.ClienteModel;

public class ClienteController {
	Connection conn;

	public ClienteController() {
		conn = new Database().Connect();
	}

	public List<ClienteModel> getClientes() {
		List<ClienteModel> clientes = new ArrayList<>();
		try {
			Statement stmt = conn.createStatement();
			ResultSet rs = stmt.executeQuery("Select * from Cliente");

			while (rs.next()) {
				clientes.add(new ClienteModel(
						rs.getInt("ID"),
						rs.getString("Nome"),
						rs.getString("CPF_CNPJ"),
						rs.getString("Email"),
						rs.getString("CEP"),
						rs.getString("Endereco"),
						rs.getString("Telefone")));
			}
			stmt.close();

		} catch (Exception e) {
			e.printStackTrace();
		}
	return clientes;
	}
	
	public List<ClienteModel> getClientes(String column, String value) {
		List<ClienteModel> clientes = new ArrayList<>();
		try {
			PreparedStatement ptmt = conn.prepareStatement("Select * from Cliente where "+column+" like ?");
			ptmt.setString(1, value);
			
			ResultSet rs = ptmt.executeQuery();

			while (rs.next()) {	
				clientes.add(new ClienteModel(
						rs.getInt("ID"),
						rs.getString("Nome"),
						rs.getString("CPF_CNPJ"),
						rs.getString("Email"),
						rs.getString("CEP"),
						rs.getString("Endereco"),
						rs.getString("Telefone")));
			}
			ptmt.close();

		} catch (Exception e) {
			e.printStackTrace();
		}
		return clientes;
	}
	
	public boolean deleteCliente(ClienteModel cm) {
		try {
			PreparedStatement ptmt = conn.prepareStatement("delete from Cliente where id = ?");
			ptmt.setInt(1, cm.getId());
			ptmt.executeUpdate();
			
			ptmt.close();
		} catch (Exception e) {
			e.printStackTrace();
			return false;
		}
		return true;
	}
	
	
	public boolean updateCliente(ClienteModel cm, int id) {
		try {
			PreparedStatement ptmt = conn.prepareStatement("update Cliente set Nome = ?, CPF_CNPJ = ?, Email = ?, CEP = ?, Endereco = ?, Telefone = ?  where id = ?");
			ptmt.setString(1, cm.getNome());
			ptmt.setString(2, cm.getCpfCnpj());
			ptmt.setString(3, cm.getEmail());
			ptmt.setString(4, cm.getCep());
			ptmt.setString(5, cm.getEndereco());
			ptmt.setString(6, cm.getTelefone());
			ptmt.setInt(7, id);
			ptmt.executeUpdate();
			
			ptmt.close();
		} catch (Exception e) {
			e.printStackTrace();
			return false;
		}
		
		return true;
	
	}
	
	
	public boolean createCliente(ClienteModel cm) {
		try {
			PreparedStatement ptmt = conn.prepareStatement("INSERT into Cliente (Nome, CPF_CNPJ, Email, CEP, Endereco, Telefone) values (?,?,?,?,?,?)");
			ptmt.setString(1, cm.getNome());
			ptmt.setString(2, cm.getCpfCnpj());
			ptmt.setString(3, cm.getEmail());
			ptmt.setString(4, cm.getCep());
			ptmt.setString(5, cm.getEndereco());
			ptmt.setString(6, cm.getTelefone());
			ptmt.executeUpdate();
			
			ptmt.close();

		} catch (Exception e) {
			e.printStackTrace();
			return false;
		}
		
		return true;
	
	}
	
	public ClienteModel getCliente(String id) {
		ClienteModel cliente = new ClienteModel();
		
		try {
			PreparedStatement ptmt = conn.prepareStatement("Select * from Cliente where ID = ?");
			ptmt.setString(1, id);
			ResultSet rs = ptmt.executeQuery();
			rs.next();
			cliente = new ClienteModel(rs.getInt("ID"),
					rs.getString("Nome"),
					rs.getString("CPF_CNPJ"),
					rs.getString("Email"),
					rs.getString("CEP"),
					rs.getString("Endereco"),
					rs.getString("Telefone"));
			
			ptmt.close();

		} catch (Exception e) {
			e.printStackTrace();
		}
		return cliente;
	}
	
	public List<String[]> getClienteRelatorio(String id, String mes, String ano) {
	String sqlCommand = "SELECT COUNT(o.ID) AS Quantidade_Orcamentos, SUM(CASE WHEN o.Status = 'Cancelado' THEN 1 ELSE 0 END) AS Quantidade_Orcamentos_Cancelados, SUM(CASE WHEN o.Status = 'Pendente' THEN 1 ELSE 0 END) AS Quantidade_Orcamentos_Pendentes, SUM(CASE WHEN o.Status = 'Aprovado' THEN 1 ELSE 0 END) AS Quantidade_Orcamentos_Aprovados, COUNT(s.ID) AS Quantidade_Servicos, SUM(CASE WHEN s.Status = 'Executando' THEN 1 ELSE 0 END) AS Quantidade_Servicos_Executando, SUM(CASE WHEN s.Status = 'Finalizado' THEN 1 ELSE 0 END) AS Quantidade_Servicos_Finalizados, SUM(CASE WHEN s.Status = 'Cancelado' THEN 1 ELSE 0 END) AS Quantidade_Servicos_Cancelados FROM Orcamento o LEFT JOIN Servico s ON s.Orcamento = o.ID WHERE o.Cliente = ? AND (s.ID IS NULL OR (MONTH(s.Data_Inicio) = ? AND YEAR(s.Data_Inicio) = ?)) GROUP BY o.Cliente;";
			String[] relatorio = new String[8];
		try {
			PreparedStatement ptmt = conn.prepareStatement(sqlCommand);
			ptmt.setString(2, mes);
			ptmt.setString(3, ano);
			ptmt.setString(1, id);
			ResultSet rs = ptmt.executeQuery();

		    if (rs.next()) {
		        relatorio[0] = rs.getString("Quantidade_Orcamentos");
		        relatorio[1] = rs.getString("Quantidade_Orcamentos_Cancelados");
		        relatorio[2] = rs.getString("Quantidade_Orcamentos_Pendentes");
		        relatorio[3] = rs.getString("Quantidade_Orcamentos_Aprovados");

		        relatorio[4] = rs.getString("Quantidade_Servicos");
		        relatorio[5] = rs.getString("Quantidade_Servicos_Executando");
		        relatorio[6] = rs.getString("Quantidade_Servicos_Finalizados");
		        relatorio[7] = rs.getString("Quantidade_Servicos_Cancelados");

		    }
		    
			
			ptmt.close();

		} catch (Exception e) {
			e.printStackTrace();
		}
		List<String[]> result = new ArrayList<>();
		result.add(relatorio);
		return result;
	}
}
