package views;

import javax.swing.JPanel;

import constants.TipoFormularioUsuario;
import controllers.OrcamentoController;
import models.OrcamentoModel;
import java.awt.BorderLayout;
import java.awt.CardLayout;
import java.awt.GridBagLayout;
import java.awt.GridBagConstraints;
import javax.swing.JButton;
import java.awt.Component;
import javax.swing.Box;
import java.awt.Insets;
import java.awt.Dimension;
import java.awt.event.ActionListener;
import java.math.BigDecimal;
import java.awt.event.ActionEvent;
import javax.swing.JLabel;
import javax.swing.JTextField;
import javax.swing.JComboBox;
import javax.swing.DefaultComboBoxModel;
import java.awt.FlowLayout;
import java.awt.Font;

public class OrcamentoFormView extends JPanel {

	private static final long serialVersionUID = 1L;
	private final OrcamentoController controller;
	private JTextField txtValor;
	private JTextField txtDesc;
	private JTextField txtDuracao;
	private JComboBox cmbStatus;
	private JComboBox cmbCliente;

	/**
	 * Create the panel.
	 */
	public OrcamentoFormView(OrcamentoController oc,TipoFormularioUsuario tipo, int id) {
		controller = oc;
		String actionText = tipo == TipoFormularioUsuario.CRIAR ? "Criar orçamento" : "Editar orçamento";
		OrcamentoModel orcamento = id != 0 ? controller.getOrcamento(id): new OrcamentoModel();
		
		setLayout(new BorderLayout(0, 0));
		
		JPanel pForm = new JPanel();
		pForm.setAlignmentY(Component.TOP_ALIGNMENT);
		add(pForm, BorderLayout.CENTER);
		GridBagLayout gbl_pForm = new GridBagLayout();
		gbl_pForm.rowHeights = new int[]{0, 0, 0, 0, 0};
		gbl_pForm.columnWeights = new double[]{1.0};
		gbl_pForm.rowWeights = new double[]{0.0, 0.0, 0.0, 0.0, 1.0};
		pForm.setLayout(gbl_pForm);
		
		Box horizontalBox = Box.createHorizontalBox();
		GridBagConstraints gbc_horizontalBox = new GridBagConstraints();
		gbc_horizontalBox.anchor = GridBagConstraints.NORTH;
		gbc_horizontalBox.fill = GridBagConstraints.HORIZONTAL;
		gbc_horizontalBox.insets = new Insets(25, 25, 5, 25);
		gbc_horizontalBox.gridx = 0;
		gbc_horizontalBox.gridy = 0;
		pForm.add(horizontalBox, gbc_horizontalBox);
		
		JLabel lblValor = new JLabel("Valor");
		lblValor.setPreferredSize(new Dimension(75, 0));
		horizontalBox.add(lblValor);
		
		txtValor = new JTextField(orcamento.getValor().toString());
		horizontalBox.add(txtValor);
		txtValor.setColumns(10);
		
		Box horizontalBox_1 = Box.createHorizontalBox();
		GridBagConstraints gbc_horizontalBox_1 = new GridBagConstraints();
		gbc_horizontalBox_1.anchor = GridBagConstraints.NORTH;
		gbc_horizontalBox_1.fill = GridBagConstraints.HORIZONTAL;
		gbc_horizontalBox_1.insets = new Insets(0, 25, 5, 25);
		gbc_horizontalBox_1.gridx = 0;
		gbc_horizontalBox_1.gridy = 1;
		pForm.add(horizontalBox_1, gbc_horizontalBox_1);
		
		JLabel lblDescricao = new JLabel("Descricao");
		lblDescricao.setPreferredSize(new Dimension(75, 0));
		horizontalBox_1.add(lblDescricao);
		
		txtDesc = new JTextField(orcamento.getDescricao());
		txtDesc.setColumns(10);
		horizontalBox_1.add(txtDesc);
		
		Box horizontalBox_2 = Box.createHorizontalBox();
		GridBagConstraints gbc_horizontalBox_2 = new GridBagConstraints();
		gbc_horizontalBox_2.anchor = GridBagConstraints.NORTH;
		gbc_horizontalBox_2.fill = GridBagConstraints.HORIZONTAL;
		gbc_horizontalBox_2.insets = new Insets(0, 25, 5, 25);
		gbc_horizontalBox_2.gridx = 0;
		gbc_horizontalBox_2.gridy = 2;
		pForm.add(horizontalBox_2, gbc_horizontalBox_2);
		
		JLabel lblCliente = new JLabel("Cliente");
		lblCliente.setPreferredSize(new Dimension(75, 0));
		horizontalBox_2.add(lblCliente);
		
		cmbCliente = new JComboBox();
		cmbCliente.setModel(new DefaultComboBoxModel(oc.getClientes()));
		cmbCliente.setSelectedItem(orcamento.getCliente());
		horizontalBox_2.add(cmbCliente);
		
		Box horizontalBox_3 = Box.createHorizontalBox();
		GridBagConstraints gbc_horizontalBox_3 = new GridBagConstraints();
		gbc_horizontalBox_3.anchor = GridBagConstraints.NORTH;
		gbc_horizontalBox_3.fill = GridBagConstraints.HORIZONTAL;
		gbc_horizontalBox_3.insets = new Insets(0, 25, 5, 25);
		gbc_horizontalBox_3.gridx = 0;
		gbc_horizontalBox_3.gridy = 3;
		pForm.add(horizontalBox_3, gbc_horizontalBox_3);
		
		JLabel lblDuracao = new JLabel("Duração");
		lblDuracao.setPreferredSize(new Dimension(75, 0));
		horizontalBox_3.add(lblDuracao);
		
		txtDuracao = new JTextField(String.valueOf(orcamento.getDuracao()));
		txtDuracao.setColumns(10);
		horizontalBox_3.add(txtDuracao);
		
		Box horizontalBox_4 = Box.createHorizontalBox();
		GridBagConstraints gbc_horizontalBox_4 = new GridBagConstraints();
		gbc_horizontalBox_4.anchor = GridBagConstraints.NORTH;
		gbc_horizontalBox_4.fill = GridBagConstraints.HORIZONTAL;
		gbc_horizontalBox_4.insets = new Insets(0, 25, 5, 25);
		gbc_horizontalBox_4.gridx = 0;
		gbc_horizontalBox_4.gridy = 4;
		pForm.add(horizontalBox_4, gbc_horizontalBox_4);
		
		JLabel lblStatus = new JLabel("Status");
		lblStatus.setPreferredSize(new Dimension(75, 0));
		horizontalBox_4.add(lblStatus);
		
		cmbStatus = new JComboBox();
		cmbStatus.setModel(new DefaultComboBoxModel(new String[] {"Pendente", "Aprovado", "Cancelado"}));
		cmbStatus.setSelectedItem(orcamento.getStatus());
		horizontalBox_4.add(cmbStatus);
		
		JPanel pActions = new JPanel();
		add(pActions, BorderLayout.SOUTH);
		GridBagLayout gbl_pActions = new GridBagLayout();
		gbl_pActions.columnWeights = new double[]{0.0, 0.0, 0.0};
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
		gbc_btnVoltar.insets = new Insets(5, 25, 5, 0);
		gbc_btnVoltar.gridx = 0;
		gbc_btnVoltar.gridy = 0;
		pActions.add(btnVoltar, gbc_btnVoltar);
		
		Component horizontalStrut = Box.createHorizontalStrut(20);
		GridBagConstraints gbc_horizontalStrut = new GridBagConstraints();
		gbc_horizontalStrut.weightx = 1.0;
		gbc_horizontalStrut.gridx = 1;
		gbc_horizontalStrut.gridy = 0;
		pActions.add(horizontalStrut, gbc_horizontalStrut);
		
		JButton btnAcao = new JButton(actionText);
		btnAcao.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				if(tipo == TipoFormularioUsuario.CRIAR) {
					oc.createOrcamento(getInputData());
					}
				else {
					oc.updateOrcamentos(getInputData(), id);
				}
				OrcamentoView ov = (OrcamentoView) getParent().getComponent(0);
				ov.refreshTable();
			}
		});
		
		btnAcao.setPreferredSize(new Dimension(150, 36));
		GridBagConstraints gbc_btnAcao = new GridBagConstraints();
		gbc_btnAcao.insets = new Insets(5, 0, 5, 25);
		gbc_btnAcao.gridx = 2;
		gbc_btnAcao.gridy = 0;
		pActions.add(btnAcao, gbc_btnAcao);
		
		JPanel pTopBar = new JPanel();
		FlowLayout flowLayout = (FlowLayout) pTopBar.getLayout();
		flowLayout.setHgap(25);
		flowLayout.setAlignment(FlowLayout.LEFT);
		add(pTopBar, BorderLayout.NORTH);
		
		JLabel lblAcao = new JLabel(actionText);
		lblAcao.setPreferredSize(new Dimension(200, 36));
		lblAcao.setFont(new Font("Tahoma", Font.PLAIN, 16));
		pTopBar.add(lblAcao);
	}
	
	public OrcamentoModel getInputData() {
		int index = controller.getClientIndex(cmbCliente.getSelectedItem().toString());
		OrcamentoModel om = new OrcamentoModel(0, new BigDecimal(txtValor.getText()), txtDesc.getText(), index, Integer.valueOf(txtDuracao.getText()), cmbStatus.getSelectedItem().toString());
		return om;
	}

}
