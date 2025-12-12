package views;

import javax.swing.JPanel;

import constants.TipoFormularioUsuario;
import controllers.ServicoController;
import models.OrcamentoModel;
import models.ServicoModel;

import java.awt.BorderLayout;
import javax.swing.JLabel;
import java.awt.Font;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.GridBagLayout;
import javax.swing.JButton;
import java.awt.GridBagConstraints;
import java.awt.Insets;
import java.awt.Component;
import javax.swing.Box;
import java.awt.event.ActionListener;
import java.math.BigDecimal;
import java.sql.Date;
import java.awt.event.ActionEvent;
import javax.swing.JTextField;
import javax.swing.JComboBox;
import javax.swing.DefaultComboBoxModel;

public class ServicoFormView extends JPanel {

	private static final long serialVersionUID = 1L;
	private final ServicoController controller;
	private JTextField txtDataInicio;
	private JTextField txtDataFim;
	private JComboBox cmbStatus;
	private JComboBox cmbCliente;
	private JComboBox cmbOrcamento;

	/**
	 * Create the panel.
	 */
	public ServicoFormView(ServicoController sc,TipoFormularioUsuario tipo, int id) {
		controller = sc;
		String actionText = tipo == TipoFormularioUsuario.CRIAR ? "Criar serviço" : "Editar serviço";
		ServicoModel servico = id != 0 ? controller.getServico(id): new ServicoModel();
		
		setLayout(new BorderLayout(0, 0));
		
		JPanel pTopBar = new JPanel();
		FlowLayout flowLayout = (FlowLayout) pTopBar.getLayout();
		flowLayout.setHgap(25);
		flowLayout.setAlignment(FlowLayout.LEFT);
		add(pTopBar, BorderLayout.NORTH);
		
		JLabel lblAcao = new JLabel(actionText);
		lblAcao.setPreferredSize(new Dimension(200, 36));
		lblAcao.setFont(new Font("Tahoma", Font.PLAIN, 16));
		pTopBar.add(lblAcao);
		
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
					sc.createServico(getInputData());
					}
				else {
					sc.updateServico(getInputData(), id);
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
		
		JPanel pForm = new JPanel();
		pForm.setAlignmentY(0.0f);
		add(pForm, BorderLayout.CENTER);
		GridBagLayout gbl_pForm = new GridBagLayout();
		gbl_pForm.columnWeights = new double[]{1.0};
		gbl_pForm.rowWeights = new double[]{0.0, 0.0, 0.0, 0.0, 1.0};
		pForm.setLayout(gbl_pForm);
		
		Box horizontalBox = Box.createHorizontalBox();
		GridBagConstraints gbc_horizontalBox = new GridBagConstraints();
		gbc_horizontalBox.fill = GridBagConstraints.HORIZONTAL;
		gbc_horizontalBox.anchor = GridBagConstraints.NORTH;
		gbc_horizontalBox.insets = new Insets(25, 25, 5, 25);
		gbc_horizontalBox.gridx = 0;
		gbc_horizontalBox.gridy = 0;
		pForm.add(horizontalBox, gbc_horizontalBox);
		
		JLabel lblOrcamento = new JLabel("Orçamento");
		lblOrcamento.setPreferredSize(new Dimension(75, 0));
		horizontalBox.add(lblOrcamento);
		
		 cmbOrcamento = new JComboBox(new DefaultComboBoxModel(sc.getOrcamentos()));
		cmbOrcamento.setSelectedItem(servico.getOrcamento());
		horizontalBox.add(cmbOrcamento);
		
		Box horizontalBox_1 = Box.createHorizontalBox();
		GridBagConstraints gbc_horizontalBox_1 = new GridBagConstraints();
		gbc_horizontalBox_1.fill = GridBagConstraints.HORIZONTAL;
		gbc_horizontalBox_1.anchor = GridBagConstraints.NORTH;
		gbc_horizontalBox_1.insets = new Insets(0, 25, 5, 25);
		gbc_horizontalBox_1.gridx = 0;
		gbc_horizontalBox_1.gridy = 1;
		pForm.add(horizontalBox_1, gbc_horizontalBox_1);
		
		JLabel lblDataInicio = new JLabel("Data Inicio");
		lblDataInicio.setPreferredSize(new Dimension(75, 0));
		horizontalBox_1.add(lblDataInicio);
		
		txtDataInicio = new JTextField(servico.getDataInicio().toString());
		txtDataInicio.setColumns(10);
		horizontalBox_1.add(txtDataInicio);
		
		Box horizontalBox_2 = Box.createHorizontalBox();
		GridBagConstraints gbc_horizontalBox_2 = new GridBagConstraints();
		gbc_horizontalBox_2.fill = GridBagConstraints.HORIZONTAL;
		gbc_horizontalBox_2.anchor = GridBagConstraints.NORTH;
		gbc_horizontalBox_2.insets = new Insets(0, 25, 5, 25);
		gbc_horizontalBox_2.gridx = 0;
		gbc_horizontalBox_2.gridy = 2;
		pForm.add(horizontalBox_2, gbc_horizontalBox_2);
		
		JLabel lblCliente = new JLabel("Cliente");
		lblCliente.setPreferredSize(new Dimension(75, 0));
		horizontalBox_2.add(lblCliente);
		
		 cmbCliente = new JComboBox(new DefaultComboBoxModel(sc.getClientes()));
		cmbCliente.setSelectedItem(servico.getCliente());
		horizontalBox_2.add(cmbCliente);
		
		Box horizontalBox_3 = Box.createHorizontalBox();
		GridBagConstraints gbc_horizontalBox_3 = new GridBagConstraints();
		gbc_horizontalBox_3.fill = GridBagConstraints.HORIZONTAL;
		gbc_horizontalBox_3.anchor = GridBagConstraints.NORTH;
		gbc_horizontalBox_3.insets = new Insets(0, 25, 5, 25);
		gbc_horizontalBox_3.gridx = 0;
		gbc_horizontalBox_3.gridy = 3;
		pForm.add(horizontalBox_3, gbc_horizontalBox_3);
		
		JLabel lblDataFim = new JLabel("Data Fim");
		lblDataFim.setPreferredSize(new Dimension(75, 0));
		horizontalBox_3.add(lblDataFim);
		
		txtDataFim = new JTextField(servico.getDataFimPrevista().toString());
		txtDataFim.setColumns(10);
		horizontalBox_3.add(txtDataFim);
		
		Box horizontalBox_4 = Box.createHorizontalBox();
		GridBagConstraints gbc_horizontalBox_4 = new GridBagConstraints();
		gbc_horizontalBox_4.insets = new Insets(0, 25, 5, 25);
		gbc_horizontalBox_4.fill = GridBagConstraints.HORIZONTAL;
		gbc_horizontalBox_4.anchor = GridBagConstraints.NORTH;
		gbc_horizontalBox_4.gridx = 0;
		gbc_horizontalBox_4.gridy = 4;
		pForm.add(horizontalBox_4, gbc_horizontalBox_4);
		
		JLabel lblStatus = new JLabel("Status");
		lblStatus.setPreferredSize(new Dimension(75, 0));
		horizontalBox_4.add(lblStatus);
		
		 cmbStatus = new JComboBox();
		cmbStatus.setModel(new DefaultComboBoxModel(new String[] {"Executando", "Finalizado", "Cancelado"}));
		cmbStatus.setSelectedItem(servico.getStatus());
		horizontalBox_4.add(cmbStatus);
	}
	
	public ServicoModel getInputData() {
		int clienteIndex = controller.getClientIndex(cmbCliente.getSelectedItem().toString());
		int orçamentoIndex = controller.getClientIndex(cmbOrcamento.getSelectedItem().toString());
		
		ServicoModel om = new ServicoModel(0, clienteIndex, orçamentoIndex, Date.valueOf(txtDataInicio.getText()), null,Date.valueOf(txtDataFim.getText()),cmbStatus.getSelectedItem().toString());
		return om;
	}

}
