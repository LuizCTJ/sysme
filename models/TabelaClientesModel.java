package models;

import java.util.List;

import javax.swing.table.AbstractTableModel;

public class TabelaClientesModel extends AbstractTableModel {
	private static final long serialVersionUID = 1L;
	private final String[] colunas = { "ID", "Nome", "CPF_CNPJ", "Email", "CEP", "Endereco", "Telefone" };
    private List<ClienteModel> data;

    public TabelaClientesModel(List<ClienteModel> data) {
        this.data = data;
    }

    @Override
    public int getRowCount() {
        return data.size();
    }

    @Override
    public int getColumnCount() {
        return colunas.length;
    }

    @Override
    public String getColumnName(int column) {
        return colunas[column];
    }

    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        ClienteModel c = data.get(rowIndex);

        switch (columnIndex) {
            case 0:
                return c.getId();
            case 1:
                return c.getNome();
            case 2:
                return c.getCpfCnpj();
            case 3:
                return c.getEmail();
            case 4:
                return c.getCep();
            case 5:
                return c.getEndereco();
            case 6:
                return c.getTelefone();
        }
        return null;
    }
}
