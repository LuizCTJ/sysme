package views;

import javax.swing.JPanel;

import controllers.ServicoController;
import models.TabelaServicoGeralModel;
import models.TabelaServicoModel;

import java.awt.CardLayout;
import java.awt.Color;
import java.awt.BorderLayout;
import javax.swing.JButton;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Panel;
import java.awt.GridBagLayout;
import javax.swing.JScrollPane;
import java.awt.GridBagConstraints;
import java.awt.Insets;
import javax.swing.JSeparator;
import javax.swing.Box;
import javax.swing.JLabel;
import javax.swing.SwingConstants;

import constants.TipoFormularioUsuario;

import javax.swing.JComboBox;
import java.awt.Component;
import javax.swing.JTable;
import javax.swing.ListSelectionModel;
import javax.swing.DefaultComboBoxModel;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.ActionEvent;

public class ServicoView extends JPanel {

	private static final long serialVersionUID = 1L;
	private final ServicoController controller;
	private JTable table2;
	private JTable table;
	private JComboBox cmbMes;
	private JComboBox cmbAno;
	/**
	 * Create the panel.
	 */
	public ServicoView(ServicoController sc) {
		
		this.controller = sc;
		setLayout(new BorderLayout(0, 0));
		
		JPanel pActions = new JPanel();
		FlowLayout flowLayout = (FlowLayout) pActions.getLayout();
		flowLayout.setHgap(25);
		flowLayout.setAlignment(FlowLayout.RIGHT);
		add(pActions, BorderLayout.NORTH);
		
		JButton btnNewButton = new JButton("Criar");
		btnNewButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				GoToForm(TipoFormularioUsuario.CRIAR, 0);
			}
		});
		btnNewButton.setPreferredSize(new Dimension(100, 36));
		pActions.add(btnNewButton);
		
		Panel pList = new Panel();
		add(pList, BorderLayout.CENTER);
		GridBagLayout gbl_pList = new GridBagLayout();
		gbl_pList.columnWeights = new double[]{1.0};
		gbl_pList.rowWeights = new double[]{1.0, 0.0, 0.0, 0.0};
		pList.setLayout(gbl_pList);
		
		JScrollPane scrollPane = new JScrollPane();
		GridBagConstraints gbc_scrollPane = new GridBagConstraints();
		gbc_scrollPane.fill = GridBagConstraints.BOTH;
		gbc_scrollPane.insets = new Insets(0, 25, 5, 25);
		gbc_scrollPane.gridx = 0;
		gbc_scrollPane.gridy = 0;
		pList.add(scrollPane, gbc_scrollPane);
		
		table = new JTable(new TabelaServicoModel(controller.getServicos()));
		table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
		table.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				if (e.getClickCount() == 2) {
					int row = table.getSelectedRow();
					GoToForm(TipoFormularioUsuario.EDITAR, (int) table.getValueAt(row, 0));

				}
			}
		});
		scrollPane.setViewportView(table);
		
		JSeparator separator = new JSeparator();
		GridBagConstraints gbc_separator = new GridBagConstraints();
		gbc_separator.fill = GridBagConstraints.BOTH;
		gbc_separator.insets = new Insets(0, 0, 5, 0);
		gbc_separator.gridx = 0;
		gbc_separator.gridy = 1;
		pList.add(separator, gbc_separator);
		
		Box hbFilters = Box.createHorizontalBox();
		GridBagConstraints gbc_hbFilters = new GridBagConstraints();
		gbc_hbFilters.anchor = GridBagConstraints.WEST;
		gbc_hbFilters.insets = new Insets(0, 25, 5, 25);
		gbc_hbFilters.gridx = 0;
		gbc_hbFilters.gridy = 2;
		pList.add(hbFilters, gbc_hbFilters);
		
		JLabel lblMês = new JLabel("Mês");
		lblMês.setSize(new Dimension(50, 0));
		lblMês.setPreferredSize(new Dimension(50, 14));
		lblMês.setMinimumSize(new Dimension(50, 14));
		lblMês.setHorizontalAlignment(SwingConstants.LEFT);
		hbFilters.add(lblMês);
		
		 cmbMes = new JComboBox();
		cmbMes.setSize(new Dimension(100, 0));
		cmbMes.setModel(new DefaultComboBoxModel(new String[] {"Janeiro", "Fevereiro", "Março", "Abril", "Maio", "Junho", "Julho", "Agosto", "Setembro", "Outubro", "Novembro", "Dezembro"}));
		cmbMes.setSelectedIndex(0);
		cmbMes.setPreferredSize(new Dimension(100, 22));
		cmbMes.setMinimumSize(new Dimension(100, 22));
		cmbMes.setAlignmentX(1.0f);
		hbFilters.add(cmbMes);
		
		Component horizontalStrut = Box.createHorizontalStrut(20);
		horizontalStrut.setMinimumSize(new Dimension(10, 0));
		hbFilters.add(horizontalStrut);
		
		JLabel lblAno = new JLabel("Ano");
		lblAno.setPreferredSize(new Dimension(50, 14));
		lblAno.setMinimumSize(new Dimension(50, 14));
		lblAno.setHorizontalAlignment(SwingConstants.LEFT);
		hbFilters.add(lblAno);
		
		 cmbAno = new JComboBox();
		cmbAno.setModel(new DefaultComboBoxModel(new String[] {"2025"}));
		cmbAno.setPreferredSize(new Dimension(100, 22));
		cmbAno.setMinimumSize(new Dimension(100, 22));
		hbFilters.add(cmbAno);
		
		Component horizontalStrut_2 = Box.createHorizontalStrut(20);
		horizontalStrut_2.setPreferredSize(new Dimension(40, 0));
		hbFilters.add(horizontalStrut_2);
		
		JButton btnSearch = new JButton("Pesquisar");
		btnSearch.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String[] filters = getFilterData();
				table2.setModel(new TabelaServicoGeralModel(controller.getServicoRelatorio(filters[1], filters[0])));
			}
		});
		hbFilters.add(btnSearch);
		
		JScrollPane scrollPane1 = new JScrollPane();
		scrollPane1.setSize(new Dimension(0, 150));
		scrollPane1.setPreferredSize(new Dimension(2, 150));
		scrollPane1.setMinimumSize(new Dimension(23, 100));
		GridBagConstraints gbc_scrollPane1 = new GridBagConstraints();
		gbc_scrollPane1.insets = new Insets(0, 25, 25, 25);
		gbc_scrollPane1.fill = GridBagConstraints.BOTH;
		gbc_scrollPane1.gridx = 0;
		gbc_scrollPane1.gridy = 3;
		pList.add(scrollPane1, gbc_scrollPane1);
		
		table2 = new JTable(new TabelaServicoGeralModel(controller.getServicoRelatorio("1", "2025")));
		scrollPane1.setViewportView(table2);
	}
	
	private void GoToForm(TipoFormularioUsuario tipo, int id) {
		getParent().add(new ServicoFormView(controller ,tipo, id));
		CardLayout cdl = (CardLayout) getParent().getLayout();
		cdl.next(getParent());
	}
	
	public String[] getFilterData() {
		String ano = cmbAno.getSelectedItem().toString();
		int mes = cmbMes.getSelectedIndex()+1;
		
		return new String[] {ano, Integer.toString(mes)};
	}
	
	
	public void refreshTable() {
		table.setModel(new TabelaServicoModel(controller.getServicos()));
	}

}
