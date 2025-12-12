package views;

import javax.swing.JPanel;

import controllers.ClienteController;
import models.TabelaClientesModel;

import java.awt.BorderLayout;
import java.awt.CardLayout;
import java.awt.Color;
import javax.swing.JTable;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

import javax.swing.ListSelectionModel;
import javax.swing.JScrollPane;
import javax.swing.JLabel;
import javax.swing.JTextField;
import javax.swing.Box;
import java.awt.Component;
import java.awt.GridBagLayout;
import java.awt.GridBagConstraints;
import javax.swing.SwingConstants;
import javax.swing.JComboBox;
import javax.swing.JButton;
import java.awt.Dimension;
import java.awt.Insets;

import constants.TipoFormularioUsuario;

import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class ClienteView extends JPanel {

	private static final long serialVersionUID = 1L;
	private final ClienteController controller;
	private JTextField textField;
	private JTable table;
	/**
	 * Create the panel.
	 */
	public ClienteView(ClienteController cc) {
		this.controller = cc;
		setLayout(new BorderLayout(0, 0));

		JPanel pForm = new JPanel();
		pForm.setAlignmentY(Component.TOP_ALIGNMENT);
		pForm.setAlignmentX(Component.LEFT_ALIGNMENT);
		add(pForm, BorderLayout.NORTH);
		GridBagLayout gbl_pForm = new GridBagLayout();
		gbl_pForm.columnWeights = new double[]{0.0, 0.0, 0.0, 0.0, 0.0, 0.0};
		gbl_pForm.rowWeights = new double[]{0.0};
		pForm.setLayout(gbl_pForm);
		
		Box vBoxTipo = Box.createVerticalBox();
		vBoxTipo.setAlignmentY(Component.TOP_ALIGNMENT);
		GridBagConstraints gbc_vBoxTipo = new GridBagConstraints();
		gbc_vBoxTipo.insets = new Insets(5, 25, 5, 5);
		gbc_vBoxTipo.anchor = GridBagConstraints.LINE_START;
		gbc_vBoxTipo.fill = GridBagConstraints.BOTH;
		gbc_vBoxTipo.gridx = 0;
		gbc_vBoxTipo.gridy = 0;
		pForm.add(vBoxTipo, gbc_vBoxTipo);
		
		JLabel lblSeachType = new JLabel("Tipo do filtro");
		vBoxTipo.add(lblSeachType);
		
		JComboBox cmbBType = new JComboBox(new String[] {"ID", "Nome", "CPF/CNPJ", "Email", "CEP", "Endereco", "Telefone"});
		cmbBType.setSelectedIndex(1);
		cmbBType.setPreferredSize(new Dimension(200, 22));
		cmbBType.setAlignmentX(0.0f);
		JLabel lblSearchField = new JLabel("Nome");
		cmbBType.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				lblSearchField.setText(cmbBType.getSelectedItem().toString());
			}
		});
		vBoxTipo.add(cmbBType);
		
		Box vBoxNome = Box.createVerticalBox();
		GridBagConstraints gbc_vBoxNome = new GridBagConstraints();
		gbc_vBoxNome.insets = new Insets(5, 5, 5, 5);
		gbc_vBoxNome.fill = GridBagConstraints.BOTH;
		gbc_vBoxNome.anchor = GridBagConstraints.FIRST_LINE_START;
		gbc_vBoxNome.gridx = 1;
		gbc_vBoxNome.gridy = 0;
		pForm.add(vBoxNome, gbc_vBoxNome);
		
		
		vBoxNome.add(lblSearchField);
		
		textField = new JTextField();
		textField.setPreferredSize(new Dimension(200, 20));
		textField.setAlignmentX(0.0f);
		vBoxNome.add(textField);
		
		JButton btnLimpar = new JButton("Limpar");
		btnLimpar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				refreshTable();
				textField.setText("");
			}
		});
		btnLimpar.setPreferredSize(new Dimension(100, 36));
		btnLimpar.setHorizontalTextPosition(SwingConstants.CENTER);
		btnLimpar.setAlignmentY(0.0f);
		GridBagConstraints gbc_btnLimpar = new GridBagConstraints();
		gbc_btnLimpar.insets = new Insets(5, 0, 5, 5);
		gbc_btnLimpar.gridx = 2;
		gbc_btnLimpar.gridy = 0;
		pForm.add(btnLimpar, gbc_btnLimpar);
		
		JButton btnSearch = new JButton("Pesquisar");
		btnSearch.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				table.setModel(new TabelaClientesModel(controller.getClientes(cmbBType.getSelectedItem().toString(),"%"+textField.getText()+"%")));
			}
		});
		btnSearch.setAlignmentY(Component.TOP_ALIGNMENT);
		btnSearch.setPreferredSize(new Dimension(100, 36));
		btnSearch.setHorizontalTextPosition(SwingConstants.CENTER);
		GridBagConstraints gbc_btnSearch = new GridBagConstraints();
		gbc_btnSearch.insets = new Insets(5, 0, 5, 5);
		gbc_btnSearch.fill = GridBagConstraints.BOTH;
		gbc_btnSearch.anchor = GridBagConstraints.LINE_START;
		gbc_btnSearch.gridx = 3;
		gbc_btnSearch.gridy = 0;
		pForm.add(btnSearch, gbc_btnSearch);
		
		JButton btnCreate = new JButton("Cadastrar");
		btnCreate.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				GoToForm(TipoFormularioUsuario.CRIAR, "");
			}
		});
		btnCreate.setToolTipText("Cadastrar um novo cliente no sistema");
		btnCreate.setPreferredSize(new Dimension(100, 36));
		btnCreate.setHorizontalTextPosition(SwingConstants.CENTER);
		btnCreate.setAlignmentY(0.0f);
		GridBagConstraints gbc_btnCreate = new GridBagConstraints();
		gbc_btnCreate.insets = new Insets(5, 0, 5, 25);
		gbc_btnCreate.fill = GridBagConstraints.BOTH;
		gbc_btnCreate.anchor = GridBagConstraints.LINE_END;
		gbc_btnCreate.gridx = 5;
		gbc_btnCreate.gridy = 0;
		pForm.add(btnCreate, gbc_btnCreate);
		
		Component horizontalStrut = Box.createHorizontalStrut(20);
		GridBagConstraints gbc_horizontalStrut = new GridBagConstraints();
		gbc_horizontalStrut.insets = new Insets(0, 0, 5, 5);
		gbc_horizontalStrut.weightx = 1.0;
		gbc_horizontalStrut.gridx = 4;
		gbc_horizontalStrut.gridy = 0;
		pForm.add(horizontalStrut, gbc_horizontalStrut);

		JPanel pTable = new JPanel();
		add(pTable, BorderLayout.CENTER);
		GridBagLayout gbl_pTable = new GridBagLayout();
		gbl_pTable.columnWeights = new double[]{0.0};
		gbl_pTable.rowWeights = new double[]{0.0};
		pTable.setLayout(gbl_pTable);
		
				table = new JTable(new TabelaClientesModel(controller.getClientes()));
				table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
				table.setFillsViewportHeight(true);
				table.addMouseListener(new MouseAdapter() {
					@Override
					public void mouseClicked(MouseEvent e) {
						if (e.getClickCount() == 2) {
							int row = table.getSelectedRow();
							GoToForm(TipoFormularioUsuario.EDITAR, table.getValueAt(row, 0).toString());

						}
					}
				});
				GridBagConstraints gbc = new GridBagConstraints();
				gbc.weighty = 1.0;
				gbc.weightx = 1.0;
				gbc.gridwidth = 0;
				gbc.gridheight = 0;
				gbc.insets = new Insets(0, 25, 25, 25);
				gbc.fill = GridBagConstraints.BOTH;
				gbc.gridx = 0;
				gbc.gridy = 0;
				JScrollPane scrollPane = new JScrollPane(table);
				pTable.add(scrollPane, gbc);
	}
	
	public void refreshTable() {
		table.setModel(new TabelaClientesModel(controller.getClientes()));
	}
	
	private void GoToForm(TipoFormularioUsuario tipo, String id) {
		getParent().add(new ClienteFormView(controller ,tipo, id));
		CardLayout cdl = (CardLayout) getParent().getLayout();
		cdl.next(getParent());
	}
}
