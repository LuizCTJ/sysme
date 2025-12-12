package views;

import javax.swing.JPanel;
import java.awt.Color;
import java.awt.BorderLayout;
import javax.swing.JButton;
import javax.swing.JLabel;
import java.awt.FlowLayout;
import javax.swing.SwingConstants;

import constants.TipoFormularioUsuario;
import controllers.ClienteController;
import models.ClienteModel;
import models.TabelaClienteModel;
import views.ClienteView;

import java.awt.Component;
import java.awt.Dimension;
import javax.swing.JTextField;
import javax.swing.ListSelectionModel;
import javax.swing.Box;
import java.awt.GridBagLayout;
import java.awt.GridBagConstraints;
import java.awt.Insets;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JComboBox;
import javax.swing.DefaultComboBoxModel;
import java.awt.Font;
import static javax.swing.JOptionPane.showMessageDialog;
import javax.swing.border.LineBorder;
import javax.swing.JSeparator;

public class ClienteFormView extends JPanel {

	private static final long serialVersionUID = 1L;
	private JTextField txtTelefone;
	private JTextField txtEndereco;
	private JTextField txtCEP;
	private JTextField txtEmail;
	private JTextField txtCPFCNPJ;
	private JTextField txtNome;
	private JComboBox cmbMes;
	private JComboBox cmbAno;
	private final ClienteController controller;
	private JTable table;

	/**
	 * Create the panel.
	 */
	
	public ClienteFormView(ClienteController cc ,TipoFormularioUsuario tipo, String id) {
		controller = cc;
		String actionText = tipo == TipoFormularioUsuario.CRIAR ? "Criar usuário" : "Editar usuário";
		ClienteModel user = id != "" ? controller.getCliente(id): new ClienteModel();
		setLayout(new BorderLayout(0, 0));
		
		JPanel pForms = new JPanel();
		pForms.setAlignmentY(Component.TOP_ALIGNMENT);
		add(pForms, BorderLayout.CENTER);
		GridBagLayout gbl_pForms = new GridBagLayout();
		gbl_pForms.rowHeights = new int[]{0, 0, 0, 0, 0, 0, 0, 0, 0, 0};
		gbl_pForms.columnWeights = new double[]{1.0};
		gbl_pForms.rowWeights = new double[]{0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 1.0, 0.0};
		pForms.setLayout(gbl_pForms);
		
		Box horizontalBox = Box.createHorizontalBox();
		GridBagConstraints gbc_horizontalBox = new GridBagConstraints();
		gbc_horizontalBox.fill = GridBagConstraints.HORIZONTAL;
		gbc_horizontalBox.anchor = GridBagConstraints.BASELINE;
		gbc_horizontalBox.insets = new Insets(0, 25, 5, 25);
		gbc_horizontalBox.gridx = 0;
		gbc_horizontalBox.gridy = 0;
		pForms.add(horizontalBox, gbc_horizontalBox);
		
		JLabel lblNome = new JLabel("Nome");
		lblNome.setPreferredSize(new Dimension(75, 0));
		horizontalBox.add(lblNome);
		
		txtNome = new JTextField(user.getNome());
		txtNome.setColumns(10);
		horizontalBox.add(txtNome);
		
		Box horizontalBox_1 = Box.createHorizontalBox();
		GridBagConstraints gbc_horizontalBox_1 = new GridBagConstraints();
		gbc_horizontalBox_1.fill = GridBagConstraints.HORIZONTAL;
		gbc_horizontalBox_1.anchor = GridBagConstraints.BASELINE;
		gbc_horizontalBox_1.insets = new Insets(5, 25, 5, 25);
		gbc_horizontalBox_1.gridx = 0;
		gbc_horizontalBox_1.gridy = 1;
		pForms.add(horizontalBox_1, gbc_horizontalBox_1);
		
		JLabel lblCPFCNPJ = new JLabel("CPF/CNPJ");
		lblCPFCNPJ.setPreferredSize(new Dimension(75, 0));
		horizontalBox_1.add(lblCPFCNPJ);
		
		txtCPFCNPJ = new JTextField(user.getCpfCnpj());
		txtCPFCNPJ.setColumns(10);
		horizontalBox_1.add(txtCPFCNPJ);
		
		Box horizontalBox_2 = Box.createHorizontalBox();
		GridBagConstraints gbc_horizontalBox_2 = new GridBagConstraints();
		gbc_horizontalBox_2.fill = GridBagConstraints.HORIZONTAL;
		gbc_horizontalBox_2.anchor = GridBagConstraints.BASELINE;
		gbc_horizontalBox_2.insets = new Insets(5, 25, 5, 25);
		gbc_horizontalBox_2.gridx = 0;
		gbc_horizontalBox_2.gridy = 2;
		pForms.add(horizontalBox_2, gbc_horizontalBox_2);
		
		JLabel lblEmail = new JLabel("Email");
		lblEmail.setPreferredSize(new Dimension(75, 0));
		horizontalBox_2.add(lblEmail);
		
		txtEmail = new JTextField(user.getEmail());
		txtEmail.setColumns(10);
		horizontalBox_2.add(txtEmail);
		
		Box horizontalBox_3 = Box.createHorizontalBox();
		GridBagConstraints gbc_horizontalBox_3 = new GridBagConstraints();
		gbc_horizontalBox_3.fill = GridBagConstraints.HORIZONTAL;
		gbc_horizontalBox_3.anchor = GridBagConstraints.BASELINE;
		gbc_horizontalBox_3.insets = new Insets(5, 25, 5, 25);
		gbc_horizontalBox_3.gridx = 0;
		gbc_horizontalBox_3.gridy = 3;
		pForms.add(horizontalBox_3, gbc_horizontalBox_3);
		
		JLabel lblCEP = new JLabel("CEP");
		lblCEP.setPreferredSize(new Dimension(75, 0));
		horizontalBox_3.add(lblCEP);
		
		txtCEP = new JTextField(user.getCep());
		horizontalBox_3.add(txtCEP);
		txtCEP.setColumns(10);
		
		Box horizontalBox_4 = Box.createHorizontalBox();
		GridBagConstraints gbc_horizontalBox_4 = new GridBagConstraints();
		gbc_horizontalBox_4.fill = GridBagConstraints.HORIZONTAL;
		gbc_horizontalBox_4.anchor = GridBagConstraints.BASELINE;
		gbc_horizontalBox_4.insets = new Insets(5, 25, 5, 25);
		gbc_horizontalBox_4.gridx = 0;
		gbc_horizontalBox_4.gridy = 4;
		pForms.add(horizontalBox_4, gbc_horizontalBox_4);
		
		JLabel lblEndereco = new JLabel("Endereço");
		lblEndereco.setPreferredSize(new Dimension(75, 0));
		horizontalBox_4.add(lblEndereco);
		
		txtEndereco = new JTextField(user.getEndereco());
		horizontalBox_4.add(txtEndereco);
		txtEndereco.setColumns(10);
		
		Box horizontalBox_5 = Box.createHorizontalBox();
		GridBagConstraints gbc_horizontalBox_5 = new GridBagConstraints();
		gbc_horizontalBox_5.fill = GridBagConstraints.HORIZONTAL;
		gbc_horizontalBox_5.anchor = GridBagConstraints.BASELINE;
		gbc_horizontalBox_5.insets = new Insets(5, 25, 5, 25);
		gbc_horizontalBox_5.weightx = 1.0;
		gbc_horizontalBox_5.gridx = 0;
		gbc_horizontalBox_5.gridy = 5;
		pForms.add(horizontalBox_5, gbc_horizontalBox_5);
		
		JLabel lblTelefone = new JLabel("Telefone");
		lblTelefone.setPreferredSize(new Dimension(75, 0));
		horizontalBox_5.add(lblTelefone);
		
		txtTelefone = new JTextField(user.getTelefone());
		horizontalBox_5.add(txtTelefone);
		txtTelefone.setColumns(10);
		
		JSeparator separator = new JSeparator();
		GridBagConstraints gbc_separator = new GridBagConstraints();
		gbc_separator.fill = GridBagConstraints.HORIZONTAL;
		gbc_separator.insets = new Insets(10, 0, 5, 0);
		gbc_separator.gridx = 0;
		gbc_separator.gridy = 6;
		pForms.add(separator, gbc_separator);
		
		Box hbFilters = Box.createHorizontalBox();
		GridBagConstraints gbc_hbFilters = new GridBagConstraints();
		gbc_hbFilters.insets = new Insets(5, 25, 5, 25);
		gbc_hbFilters.anchor = GridBagConstraints.NORTHWEST;
		gbc_hbFilters.gridx = 0;
		gbc_hbFilters.gridy = 7;
		pForms.add(hbFilters, gbc_hbFilters);
		
		JPanel pTopBar = new JPanel();
		add(pTopBar, BorderLayout.NORTH);
		FlowLayout fl_pTopBar = new FlowLayout(FlowLayout.LEFT, 25, 5);
		pTopBar.setLayout(fl_pTopBar);
		
		JLabel lblAcao = new JLabel(actionText);
		lblAcao.setFont(new Font("Tahoma", Font.PLAIN, 16));
		lblAcao.setPreferredSize(new Dimension(200, 36));
		lblAcao.setAlignmentY(Component.TOP_ALIGNMENT);
		lblAcao.setHorizontalTextPosition(SwingConstants.CENTER);
		lblAcao.setHorizontalAlignment(SwingConstants.LEFT);
		pTopBar.add(lblAcao);
		
		JPanel pActions = new JPanel();
		add(pActions, BorderLayout.SOUTH);
		GridBagLayout gbl_pActions = new GridBagLayout();
		gbl_pActions.columnWeights = new double[]{0.0, 0.0, 0.0, 0.0};
		gbl_pActions.rowWeights = new double[]{0.0};
		pActions.setLayout(gbl_pActions);
		
		JButton btnVoltar = new JButton("Voltar");
		btnVoltar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				getParent().remove(1);
			}
		});
		btnVoltar.setPreferredSize(new Dimension(100, 36));
		GridBagConstraints gbc_btnVoltar = new GridBagConstraints();
		gbc_btnVoltar.anchor = GridBagConstraints.NORTHWEST;
		gbc_btnVoltar.insets = new Insets(5, 25, 5, 5);
		gbc_btnVoltar.gridx = 0;
		gbc_btnVoltar.gridy = 0;
		pActions.add(btnVoltar, gbc_btnVoltar);
		
		JButton btnAcao = new JButton(actionText);
		btnAcao.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				if(tipo == TipoFormularioUsuario.CRIAR) {
					cc.createCliente(getInputData());
					}
				else {
					cc.updateCliente(getInputData(), user.getId());
				}
				ClienteView cv = (ClienteView) getParent().getComponent(0);
				cv.refreshTable();
			}
		});
		btnAcao.setPreferredSize(new Dimension(150, 36));
		GridBagConstraints gbc_btnAcao = new GridBagConstraints();
		gbc_btnAcao.insets = new Insets(5, 0, 5, 25);
		gbc_btnAcao.anchor = GridBagConstraints.NORTHWEST;
		gbc_btnAcao.gridx = 3;
		gbc_btnAcao.gridy = 0;
		pActions.add(btnAcao, gbc_btnAcao);
		
		Component horizontalStrut_1 = Box.createHorizontalStrut(20);
		GridBagConstraints gbc_horizontalStrut_1 = new GridBagConstraints();
		gbc_horizontalStrut_1.weightx = 1.0;
		gbc_horizontalStrut_1.insets = new Insets(0, 0, 5, 5);
		gbc_horizontalStrut_1.gridx = 1;
		gbc_horizontalStrut_1.gridy = 0;
		pActions.add(horizontalStrut_1, gbc_horizontalStrut_1);
		
		
		if(tipo == TipoFormularioUsuario.CRIAR) { return;}
		
		JLabel lblMês = new JLabel("Mês");
		lblMês.setHorizontalAlignment(SwingConstants.LEFT);
		lblMês.setPreferredSize(new Dimension(50, 14));
		hbFilters.add(lblMês);
		
		cmbMes = new JComboBox();
		cmbMes.setModel(new DefaultComboBoxModel(new String[] {"Janeiro", "Fevereiro", "Março", "Abril", "Maio", "Junho", "Julho", "Agosto", "Setembro", "Outubro", "Novembro", "Dezembro"}));
		cmbMes.setSelectedIndex(0);
		cmbMes.setPreferredSize(new Dimension(100, 22));
		cmbMes.setAlignmentX(Component.RIGHT_ALIGNMENT);
		hbFilters.add(cmbMes);
		
		Component horizontalStrut = Box.createHorizontalStrut(20);
		horizontalStrut.setMinimumSize(new Dimension(10, 0));
		hbFilters.add(horizontalStrut);
		
		JLabel lblAno = new JLabel("Ano");
		lblAno.setHorizontalAlignment(SwingConstants.LEFT);
		lblAno.setPreferredSize(new Dimension(50, 14));
		hbFilters.add(lblAno);
		
		cmbAno = new JComboBox();
		cmbAno.setModel(new DefaultComboBoxModel(new String[] {"2025"}));
		cmbAno.setPreferredSize(new Dimension(100, 22));
		hbFilters.add(cmbAno);
		
		Component horizontalStrut_2 = Box.createHorizontalStrut(20);
		horizontalStrut_2.setPreferredSize(new Dimension(40, 0));
		hbFilters.add(horizontalStrut_2);
		
		JButton btnSearch = new JButton("Pesquisar");
		btnSearch.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String[] filters = getFilterData();
				table.setModel(new TabelaClienteModel(controller.getClienteRelatorio(id, filters[1], filters[0])));
			}
		});
		hbFilters.add(btnSearch);
		
		JScrollPane spTable = new JScrollPane();
		GridBagConstraints gbc_spTable = new GridBagConstraints();
		gbc_spTable.weighty = 1.0;
		gbc_spTable.weightx = 1.0;
		gbc_spTable.insets = new Insets(5, 25, 5, 25);
		gbc_spTable.fill = GridBagConstraints.BOTH;
		gbc_spTable.gridx = 0;
		gbc_spTable.gridy = 8;
		pForms.add(spTable, gbc_spTable);
		
		table = new JTable(new TabelaClienteModel(controller.getClienteRelatorio(id, "1", "2025")));
		table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
		table.setFillsViewportHeight(true);
		spTable.setViewportView(table);
		
		JButton btnDeletar = new JButton("Deletar");
		btnDeletar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				cc.deleteCliente(user);
				ClienteView cv = (ClienteView) getParent().getComponent(0);
				cv.refreshTable();
			}
		});
		btnDeletar.setPreferredSize(new Dimension(100, 36));
		GridBagConstraints gbc_btnDeletar = new GridBagConstraints();
		gbc_btnDeletar.insets = new Insets(5, 0, 5, 5);
		gbc_btnDeletar.gridx = 2;
		gbc_btnDeletar.gridy = 0;
		pActions.add(btnDeletar, gbc_btnDeletar);
		
	}
	
	public String[] getFilterData() {
		String ano = cmbAno.getSelectedItem().toString();
		int mes = cmbMes.getSelectedIndex()+1;
		
		return new String[] {ano, Integer.toString(mes)};
	}
	
	
	public ClienteModel getInputData() {
		String cep = txtCEP.getText();
		String endereco = txtEndereco.getText();
		String telefone = txtTelefone.getText();
		String email = txtEmail.getText();
		String cpfcnpj = txtCPFCNPJ.getText();
		String nome = txtNome.getText();
		
		if(cep.isEmpty() || endereco.isEmpty() || telefone.isEmpty() || email.isEmpty() || cpfcnpj.isEmpty()|| nome.isEmpty()) {
			return null;
			} 
		
		return new ClienteModel(0, nome, cpfcnpj, email, cep, endereco, telefone);
	}
}
