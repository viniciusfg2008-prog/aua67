package pacote05;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import net.miginfocom.swing.MigLayout;
import javax.swing.JLabel;
import javax.swing.JTextField;
import javax.swing.JRadioButton;
import javax.swing.JButton;
import javax.swing.ButtonGroup;
import java.awt.Font;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import javax.swing.JComboBox;

public class calculadora extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField textField;
	private JTextField textField_1;
	private final ButtonGroup buttonGroup = new ButtonGroup();
	private final ButtonGroup buttonGroup_1 = new ButtonGroup();
	private final ButtonGroup buttonGroup_2 = new ButtonGroup();

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					calculadora frame = new calculadora();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the frame.
	 */
	public calculadora() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 450, 300);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(new MigLayout("", "[grow][][grow][][][][grow]", "[grow][][][][][][][grow]"));
		
		JLabel lblNewLabel = new JLabel("Cadastro de Cliente - Academia TREINO FIT");
		lblNewLabel.setFont(new Font("Tahoma", Font.BOLD, 14));
		contentPane.add(lblNewLabel, "cell 1 0 5 1,alignx center");
		
		JLabel lblNewLabel_2 = new JLabel("Nome:");
		contentPane.add(lblNewLabel_2, "cell 1 1,alignx right");
		
		textField = new JTextField();
		contentPane.add(textField, "cell 2 1 4 1,growx");
		textField.setColumns(10);
		
		JLabel lblNewLabel_1 = new JLabel("Telefone:");
		contentPane.add(lblNewLabel_1, "cell 1 2,alignx right");
		
		textField_1 = new JTextField();
		contentPane.add(textField_1, "cell 2 2 4 1,growx");
		textField_1.setColumns(10);
		
		JLabel lblNewLabel_3 = new JLabel("Tipo de Plano:");
		contentPane.add(lblNewLabel_3, "cell 1 3,alignx trailing");
		
		JComboBox<TipoPlano> cbPlano = new JComboBox<>(TipoPlano.values());
		contentPane.add(cbPlano, "cell 2 3 4 1,growx");
		
		JLabel lblNewLabel_4 = new JLabel("Duração:");
		contentPane.add(lblNewLabel_4, "cell 1 4,alignx trailing");
		
		JComboBox<TipoDuracao> cbDuracao = new JComboBox<>(TipoDuracao.values());
		contentPane.add(cbDuracao, "cell 2 4 4 1,growx");
		
		JLabel lblNewLabel_5 = new JLabel("Frequência Semanal:");
		contentPane.add(lblNewLabel_5, "cell 1 5,alignx trailing");
		
		JButton btnNewButton = new JButton("Calcular");
		btnNewButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
			}
		});
		
		JComboBox<TipoFrequencia> cbFrequencia = new JComboBox<>(TipoFrequencia.values());
		contentPane.add(cbFrequencia, "cell 2 5 4 1,growx");
		contentPane.add(btnNewButton, "cell 2 7 2 1,alignx center");
		
		JLabel lblValorf = new JLabel("Valor Final:");
		contentPane.add(lblValorf, "cell 4 7,alignx right");
		
		  
		  
		

	}

}
