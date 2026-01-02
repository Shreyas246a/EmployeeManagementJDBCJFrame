package employeeManagement;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;
import javax.swing.JOptionPane;

import java.awt.Font;
import javax.swing.JTextField;
import javax.swing.JButton;
import java.awt.Color;
import java.awt.event.ActionListener;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.awt.event.ActionEvent;

public class DeleteEmployeeFrame extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private static DeleteEmployeeFrame frame;
	private JTextField textField;
	/**
	 * Launch the application.
	 */
	
	public static void getFrame() {
		if(frame == null || !frame.isDisplayable()) {
			frame = new DeleteEmployeeFrame();
		}
		frame.setVisible(true);
		frame.toFront();
	}
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				getFrame();
			}
		});
	}

	/**
	 * Create the frame.
	 */
	private DeleteEmployeeFrame() {
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		setBounds(100, 100, 512, 128);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JLabel lblNewLabel = new JLabel("Enter ID:");
		lblNewLabel.setBounds(10, 34, 71, 25);
		lblNewLabel.setFont(new Font("Yu Gothic UI Semibold", Font.BOLD, 18));
		contentPane.add(lblNewLabel);
		
		textField = new JTextField();
		textField.setBounds(85, 34, 233, 26);
		contentPane.add(textField);
		textField.setColumns(10);
		
		JButton btnNewButton = new JButton("Delete Employee");
		btnNewButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				try(Connection con = JdbcConnection.getConnection(DatabaseCreds.getUrl(), DatabaseCreds.getUname(), DatabaseCreds.getPass())){
					int id = Integer.parseInt(textField.getText());
					PreparedStatement ps = con.prepareStatement("Delete from employees where employeeid=?");
					ps.setInt(1, id);
					int res = ps.executeUpdate();
					if(res > 0) {
						JOptionPane.showMessageDialog(btnNewButton, "Deleted Successfully","Success",JOptionPane.PLAIN_MESSAGE);
					}else {
						JOptionPane.showMessageDialog(btnNewButton, "Deletion failed enter correct data","Failed",JOptionPane.ERROR_MESSAGE);
						
					}
					
				}catch(Exception ex) {
					ex.printStackTrace();
				}
				
			}
		});
		btnNewButton.setFont(new Font("Yu Gothic UI Semibold", Font.BOLD, 14));
		btnNewButton.setBackground(new Color(255, 0, 0));
		btnNewButton.setBounds(335, 34, 137, 23);
		contentPane.add(btnNewButton);

	}

}
