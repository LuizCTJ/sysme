package sysme;

import java.awt.EventQueue;
import java.awt.Frame;
import java.awt.Toolkit;
import java.awt.event.ContainerEvent;
import java.awt.event.ContainerListener;
import java.awt.Dimension;
import javax.swing.JFrame;
import java.awt.Color;
import javax.swing.JPanel;

import views.*;
import controllers.*;
import javax.swing.BoxLayout;
import java.awt.Component;
import javax.swing.JButton;
import java.awt.BorderLayout;
import java.awt.CardLayout;
import java.awt.GridBagLayout;
import java.awt.GridBagConstraints;
import java.awt.Insets;
import javax.swing.JSeparator;
import javax.swing.SwingConstants;
import javax.swing.JTextField;
import java.awt.Label;
import javax.swing.Box;
import java.awt.Font;

public class App {

	private JFrame frmSysme;
	private ClienteController cc = new ClienteController();
	private OrcamentoController oc = new OrcamentoController();
	private ServicoController sc = new ServicoController();
	
	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					App window = new App();
					window.frmSysme.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the application.
	 */
	public App() {
		initialize();
	}

	/**
	 * Initialize the contents of the frame.
	 */
	private void initialize() {
		frmSysme = new JFrame();
		frmSysme.getContentPane().setBackground(new Color(255, 255, 0));
		frmSysme.getContentPane().setLayout(new BorderLayout());

		JPanel pView = new JPanel();
		pView.setLayout(new CardLayout());
		frmSysme.getContentPane().add(pView, BorderLayout.CENTER);

		pView.addContainerListener(new ContainerListener() {
			@Override
			public void componentAdded(ContainerEvent e) {
				pView.repaint();
				pView.revalidate();
			}

			@Override
			public void componentRemoved(ContainerEvent e) {
				pView.repaint();
				pView.revalidate();
			}
		});
		
		JPanel pNavegation = new JPanel();
		pNavegation.setAlignmentY(Component.TOP_ALIGNMENT);
		pNavegation.setAlignmentX(Component.LEFT_ALIGNMENT);
		pNavegation.setPreferredSize(new Dimension(250, 2147483647));
		frmSysme.getContentPane().add(pNavegation, BorderLayout.WEST);
		GridBagLayout gbl_pNavegation = new GridBagLayout();
		gbl_pNavegation.columnWeights = new double[]{1.0, 0.0};
		gbl_pNavegation.rowWeights = new double[]{0.0, 0.0, 0.0, 1.0, 0.0};
		pNavegation.setLayout(gbl_pNavegation);
		
				JButton btnServico = new JButton("Serviços");
				btnServico.setPreferredSize(new Dimension(73, 50));
				btnServico.setSize(new Dimension(0, 50));
				btnServico.addActionListener(e -> {
					pView.removeAll();
					pView.add(new ServicoView(sc));
				});
				btnServico.setMaximumSize(new Dimension(Integer.MAX_VALUE, 50));
				GridBagConstraints gbc_btnServico = new GridBagConstraints();
				gbc_btnServico.anchor = GridBagConstraints.NORTH;
				gbc_btnServico.fill = GridBagConstraints.HORIZONTAL;
				gbc_btnServico.insets = new Insets(5, 5, 5, 5);
				gbc_btnServico.gridx = 0;
				gbc_btnServico.gridy = 0;
				pNavegation.add(btnServico, gbc_btnServico);
		
				JButton btnOrcamento = new JButton("Orçamentos");
				btnOrcamento.setPreferredSize(new Dimension(91, 50));
				btnOrcamento.addActionListener(e -> {
					pView.removeAll();
					pView.add(new OrcamentoView(oc));
				});
				
						JButton btnCliente = new JButton("Clientes");
						btnCliente.setPreferredSize(new Dimension(71, 50));
						btnCliente.addActionListener(e -> {
							pView.removeAll();
							pView.add(new ClienteView(cc));
						});
						btnCliente.setMaximumSize(new Dimension(Integer.MAX_VALUE, 50));
						GridBagConstraints gbc_btnCliente = new GridBagConstraints();
						gbc_btnCliente.anchor = GridBagConstraints.NORTH;
						gbc_btnCliente.fill = GridBagConstraints.BOTH;
						gbc_btnCliente.insets = new Insets(5, 5, 5, 5);
						gbc_btnCliente.gridx = 0;
						gbc_btnCliente.gridy = 1;
						pNavegation.add(btnCliente, gbc_btnCliente);
				btnOrcamento.setMaximumSize(new Dimension(Integer.MAX_VALUE, 50));
				GridBagConstraints gbc_btnOrcamento = new GridBagConstraints();
				gbc_btnOrcamento.anchor = GridBagConstraints.NORTH;
				gbc_btnOrcamento.insets = new Insets(5, 5, 5, 5);
				gbc_btnOrcamento.fill = GridBagConstraints.BOTH;
				gbc_btnOrcamento.gridx = 0;
				gbc_btnOrcamento.gridy = 2;
				pNavegation.add(btnOrcamento, gbc_btnOrcamento);
				
				JSeparator separator = new JSeparator();
				separator.setOrientation(SwingConstants.VERTICAL);
				GridBagConstraints gbc_separator = new GridBagConstraints();
				gbc_separator.gridheight = 5;
				gbc_separator.fill = GridBagConstraints.VERTICAL;
				gbc_separator.gridx = 1;
				gbc_separator.gridy = 0;
				pNavegation.add(separator, gbc_separator);
				
				Label SysMe = new Label("SysMe");
				SysMe.setFont(new Font("Comic Sans MS", Font.PLAIN, 16));
				SysMe.setAlignment(Label.CENTER);
				GridBagConstraints gbc_SysMe = new GridBagConstraints();
				gbc_SysMe.insets = new Insets(0, 5, 5, 5);
				gbc_SysMe.gridx = 0;
				gbc_SysMe.gridy = 4;
				pNavegation.add(SysMe, gbc_SysMe);
				
				Component verticalStrut = Box.createVerticalStrut(20);
				GridBagConstraints gbc_verticalStrut = new GridBagConstraints();
				gbc_verticalStrut.fill = GridBagConstraints.BOTH;
				gbc_verticalStrut.anchor = GridBagConstraints.NORTH;
				gbc_verticalStrut.insets = new Insets(0, 0, 0, 5);
				gbc_verticalStrut.gridx = 0;
				gbc_verticalStrut.gridy = 3;
				pNavegation.add(verticalStrut, gbc_verticalStrut);

		frmSysme.setTitle("Sysme");
		frmSysme.setBackground(new Color(255, 255, 255));
		frmSysme.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frmSysme.setExtendedState(Frame.MAXIMIZED_BOTH);

		Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
		int sWidth = (int) screenSize.getWidth();
		int sHeight = (int) screenSize.getHeight();

		frmSysme.setBounds(0, 0, (int) Math.floor(sWidth * 0.75), (int) Math.round(sHeight * 0.75));
	}

}
