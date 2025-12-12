package models;

import java.util.List;

import javax.swing.table.AbstractTableModel;

public class TabelaClienteModel extends AbstractTableModel {
	private static final long serialVersionUID = 1L;
	private final String[] colunas = { "Qtd Orçamentos", "Qtd Orçamentos Cancelados", "Qtd Orçamentos Pendentes", "Qtd Orçamentos Aprovados", "Serviços", "Serviços Executando", "Serviços Finalizados", "Serviços Cancelados" };
    private List<String[]>  data;

    public TabelaClienteModel(List<String[]> data) {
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
        String[] c = data.get(rowIndex);

        return c[columnIndex];
    }
}
