package employeeManagement;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.SwingConstants;
import java.awt.Font;
import javax.swing.JTextField;
import java.awt.Color;
import java.awt.BorderLayout;
import javax.swing.SpringLayout;
import javax.swing.JButton;
import javax.swing.border.TitledBorder;
import javax.swing.border.SoftBevelBorder;
import javax.swing.border.BevelBorder;
import java.awt.event.ActionListener;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.awt.event.ActionEvent;

public class FindEmployeeFrame extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JPanel panel;
	private JLabel lblNewLabel;
	private JTextField idNamefield;
	private JPanel DetailPanel;
	private JLabel lblNewLabel_3;
	private JLabel lblNewLabel_4;
	private JLabel lblNewLabel_5;
	private JLabel IdDisplayField;
	private JLabel NameDisplayField;
	private JLabel SalDisplayField;
	private JLabel DeptDisplayField;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					FindEmployeeFrame frame = new FindEmployeeFrame();
					frame.setVisible(false);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the frame.
	 */
	public FindEmployeeFrame() {
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		setBounds(100, 100, 622, 390);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(new BorderLayout(0, 0));
		
		panel = new JPanel();
		contentPane.add(panel, BorderLayout.CENTER);
		SpringLayout sl_panel = new SpringLayout();
		panel.setLayout(sl_panel);
		
		lblNewLabel = new JLabel("Enter Id or Name:");
		sl_panel.putConstraint(SpringLayout.NORTH, lblNewLabel, 10, SpringLayout.NORTH, panel);
		sl_panel.putConstraint(SpringLayout.WEST, lblNewLabel, 0, SpringLayout.WEST, panel);
		sl_panel.putConstraint(SpringLayout.SOUTH, lblNewLabel, 60, SpringLayout.NORTH, panel);
		sl_panel.putConstraint(SpringLayout.EAST, lblNewLabel, 186, SpringLayout.WEST, panel);
		lblNewLabel.setFont(new Font("Yu Gothic UI Semibold", Font.BOLD, 16));
		lblNewLabel.setHorizontalAlignment(SwingConstants.CENTER);
		panel.add(lblNewLabel);
		
		idNamefield = new JTextField();
		sl_panel.putConstraint(SpringLayout.NORTH, idNamefield, 10, SpringLayout.NORTH, panel);
		sl_panel.putConstraint(SpringLayout.WEST, idNamefield, 6, SpringLayout.EAST, lblNewLabel);
		sl_panel.putConstraint(SpringLayout.SOUTH, idNamefield, 49, SpringLayout.NORTH, panel);
		sl_panel.putConstraint(SpringLayout.EAST, idNamefield, -141, SpringLayout.EAST, panel);
		panel.add(idNamefield);
		idNamefield.setColumns(10);
		
		DetailPanel = new JPanel();
		sl_panel.putConstraint(SpringLayout.NORTH, DetailPanel, 19, SpringLayout.SOUTH, lblNewLabel);
		sl_panel.putConstraint(SpringLayout.WEST, DetailPanel, 44, SpringLayout.WEST, panel);
		sl_panel.putConstraint(SpringLayout.SOUTH, DetailPanel, -47, SpringLayout.SOUTH, panel);
		sl_panel.putConstraint(SpringLayout.EAST, DetailPanel, -54, SpringLayout.EAST, panel);
		DetailPanel.setBackground(new Color(0, 255, 255));
		panel.add(DetailPanel);
		DetailPanel.setLayout(null);
		
		JLabel lblNewLabel_1 = new JLabel("Employee Details");
		lblNewLabel_1.setBounds(161, 5, 125, 22);
		lblNewLabel_1.setFont(new Font("Yu Gothic UI Semibold", Font.BOLD, 16));
		DetailPanel.add(lblNewLabel_1);
		
		JLabel lblNewLabel_2 = new JLabel("Id:");
		lblNewLabel_2.setFont(new Font("Yu Gothic UI Semibold", Font.BOLD, 16));
		lblNewLabel_2.setBounds(69, 47, 93, 22);
		DetailPanel.add(lblNewLabel_2);
		
		lblNewLabel_3 = new JLabel("Name:");
		lblNewLabel_3.setFont(new Font("Yu Gothic UI Semibold", Font.BOLD, 16));
		lblNewLabel_3.setBounds(69, 80, 93, 22);
		DetailPanel.add(lblNewLabel_3);
		
		lblNewLabel_4 = new JLabel("Salary:");
		lblNewLabel_4.setFont(new Font("Yu Gothic UI Semibold", Font.BOLD, 16));
		lblNewLabel_4.setBounds(69, 113, 93, 22);
		DetailPanel.add(lblNewLabel_4);
		
		lblNewLabel_5 = new JLabel("Department:");
		lblNewLabel_5.setFont(new Font("Yu Gothic UI Semibold", Font.BOLD, 16));
		lblNewLabel_5.setBounds(69, 148, 106, 22);
		DetailPanel.add(lblNewLabel_5);
		
		IdDisplayField = new JLabel("");
		IdDisplayField.setFont(new Font("Yu Gothic Medium", Font.BOLD, 18));
		IdDisplayField.setBounds(182, 46, 306, 30);
		DetailPanel.add(IdDisplayField);
		
		NameDisplayField = new JLabel("");
		NameDisplayField.setFont(new Font("Yu Gothic Medium", Font.BOLD, 18));
		NameDisplayField.setBounds(182, 79, 306, 30);
		DetailPanel.add(NameDisplayField);
		
		SalDisplayField = new JLabel("");
		SalDisplayField.setFont(new Font("Yu Gothic Medium", Font.BOLD, 18));
		SalDisplayField.setBounds(182, 112, 306, 30);
		DetailPanel.add(SalDisplayField);
		
		DeptDisplayField = new JLabel("");
		DeptDisplayField.setFont(new Font("Yu Gothic Medium", Font.BOLD, 18));
		DeptDisplayField.setBounds(182, 147, 306, 30);
		DetailPanel.add(DeptDisplayField);
		
		JButton btnNewButton = new JButton("Search");
		btnNewButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				try(Connection con = JdbcConnection.getConnection(DatabaseCreds.getUrl(), DatabaseCreds.getUname(), DatabaseCreds.getPass())){	
					String nameId = idNamefield.getText();
					ResultSet rs;
					PreparedStatement ps;
					
					if(Character.isDigit(nameId.charAt(0))) {
						int id = Integer.parseInt(nameId);
						ps = con.prepareStatement("Select e.EmployeeId,e.EmployeeName,e.salary,d.departmentName from Employees e join departments d on e.departmentId = d.departmentId where e.Employeeid = ?");
						ps.setInt(1, id);
						rs = ps.executeQuery();
						
						if(!rs.next()){
							JOptionPane.showMessageDialog(btnNewButton,"No Details found please use valid name or id","Not Found",JOptionPane.ERROR_MESSAGE);
							return;
						}else{
						IdDisplayField.setText(String.valueOf(rs.getInt(1)));
						NameDisplayField.setText(rs.getString(2));
						SalDisplayField.setText(String.valueOf(rs.getInt(3)));
						DeptDisplayField.setText(rs.getString(4));
						}
					}else {
						ps = con.prepareStatement("Select e.EmployeeId,e.EmployeeName,e.salary,d.departmentName from Employees e join departments d on e.departmentId = d.departmentId where e.EmployeeName like ?");
						ps.setString(1, nameId);;
						rs = ps.executeQuery();
						
						if(!rs.next()){
							JOptionPane.showMessageDialog(btnNewButton,"No Details found please use valid name or id","Not Found",JOptionPane.ERROR_MESSAGE);
							return;
						}else{
						IdDisplayField.setText(String.valueOf(rs.getInt(1)));
						NameDisplayField.setText(rs.getString(2));
						SalDisplayField.setText(String.valueOf(rs.getInt(3)));
						DeptDisplayField.setText(rs.getString(4));
						}
					}
					
				}catch(Exception ex) {
					ex.printStackTrace();
				}
				
			}
		});
		sl_panel.putConstraint(SpringLayout.NORTH, btnNewButton, 10, SpringLayout.NORTH, panel);
		sl_panel.putConstraint(SpringLayout.WEST, btnNewButton, 24, SpringLayout.EAST, idNamefield);
		sl_panel.putConstraint(SpringLayout.SOUTH, btnNewButton, 49, SpringLayout.NORTH, panel);
		sl_panel.putConstraint(SpringLayout.EAST, btnNewButton, 117, SpringLayout.EAST, idNamefield);
		btnNewButton.setBorder(new SoftBevelBorder(BevelBorder.RAISED, null, null, null, null));
		panel.add(btnNewButton);
	}
}
