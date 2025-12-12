package models;

import java.util.List;

import javax.swing.table.AbstractTableModel;

public class TabelaOrcamentosModel extends AbstractTableModel {
	private static final long serialVersionUID = 1L;
	private final String[] colunas = { "ID", "Valor", "Descricao", "Cliente", "Duracao", "Status" };
    private List<OrcamentoModel> data;

    public TabelaOrcamentosModel(List<OrcamentoModel> data) {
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
    	OrcamentoModel c = data.get(rowIndex);

        switch (columnIndex) {
            case 0:
                return c.getId();
            case 1:
                return c.getValor();
            case 2:
                return c.getDescricao();
            case 3:
                return c.getCliente();
            case 4:
                return c.getDuracao()+ " Dias";
            case 5:
                return c.getStatus();
        }
        return null;
    }
}
