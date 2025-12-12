package models;

import java.util.List;

import javax.swing.table.AbstractTableModel;

public class TabelaServicoGeralModel extends AbstractTableModel {
	private static final long serialVersionUID = 1L;
	private final String[] colunas = { "Qtd Serviços", "Qtd Serviços Extendidos", "Qtd Serviços Executando", "Qtd Serviços Finalizados", "Qtd Serviços Cancelados", "Valor Faturado" };
	private List<String[]>  data;

    public TabelaServicoGeralModel(List<String[]> data) {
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
