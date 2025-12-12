package models;

import java.util.List;

import javax.swing.table.AbstractTableModel;

public class TabelaServicoModel extends AbstractTableModel {
	private static final long serialVersionUID = 1L;
	private final String[] colunas = { "ID", "Cliente", "Orcamento", "Data_Inicio", "Data_Fim_Prevista", "Data_Fim" };
    private List<ServicoModel> data;

    public TabelaServicoModel(List<ServicoModel> data) {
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
    	ServicoModel c = data.get(rowIndex);

        switch (columnIndex) {
            case 0:
                return c.getId();
            case 1:
                return c.getCliente();
            case 2:
                return c.getOrcamento();
            case 3:
                return c.getDataInicio();
            case 4:
                return c.getDataFimPrevista();
            case 5:
                return c.getDataFim();
        }
        return null;
    }
}
