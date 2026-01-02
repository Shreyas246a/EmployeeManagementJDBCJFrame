package employeeManagement;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.SwingConstants;
import java.awt.Color;
import java.awt.Font;
import java.awt.TrayIcon.MessageType;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.HashMap;

import javax.swing.border.SoftBevelBorder;
import javax.swing.border.BevelBorder;
import javax.swing.JTextField;
import javax.swing.JButton;
import javax.swing.border.EtchedBorder;
import javax.swing.JComboBox;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class EmployeeAddFrame extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField IDField;
	private JTextField nameField;
	private JTextField salaryField;
	static EmployeeAddFrame frame;
	static HashMap<String, Integer> departments;
	final static String url = "jdbc:mysql://localhost:3306/employedb";
	final static String uname = "root";
	final static String pass= "root123";
	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				showFrame();
			}
		});
	}
	
    public static void showFrame() {
        if (frame == null || !frame.isDisplayable()) {
            frame = new EmployeeAddFrame();
        }
        frame.setVisible(true);
        frame.toFront();
    }
    
    private static void loadDepartments(JComboBox<String> b) {
    	departments = new HashMap<String, Integer>();
    	Connection con = JdbcConnection.getConnection(url, uname, pass);
    	try {
			Statement s = con.createStatement();
			ResultSet rs = s.executeQuery("Select departmentId,departmentName from departments");
			b.addItem("");
			while(rs.next()) {
				departments.put(rs.getString(2),rs.getInt(1));
				b.addItem(rs.getString(2));
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
    	
    }

	/**
	 * Create the frame.
	 */
	private EmployeeAddFrame() {
		setBounds(100, 100, 560, 327);
	    setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		contentPane = new JPanel();
		contentPane.setBorder(new SoftBevelBorder(BevelBorder.RAISED, null, null, null, null));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JLabel lblNewLabel = new JLabel("Add New Employee");
		lblNewLabel.setForeground(new Color(0, 0, 102));
		lblNewLabel.setBorder(new SoftBevelBorder(BevelBorder.RAISED, null, null, null, null));
		lblNewLabel.setFont(new Font("Yu Gothic Medium", Font.BOLD, 18));
		lblNewLabel.setBackground(new Color(192, 192, 192));
		lblNewLabel.setOpaque(true);
		lblNewLabel.setLabelFor(this);
		lblNewLabel.setHorizontalAlignment(SwingConstants.CENTER);
		lblNewLabel.setBounds(0, 0, 547, 65);
		contentPane.add(lblNewLabel);
		
		JLabel lblNewLabel_1 = new JLabel("Name:");
		lblNewLabel_1.setFont(new Font("Yu Gothic UI", Font.BOLD, 18));
		lblNewLabel_1.setBounds(24, 135, 53, 25);
		contentPane.add(lblNewLabel_1);
		
		JLabel Idlabel = new JLabel("ID:");
		Idlabel.setFont(new Font("Yu Gothic UI", Font.BOLD, 18));
		Idlabel.setBounds(24, 87, 22, 25);
		contentPane.add(Idlabel);
		
		JLabel salLabel = new JLabel("Salary:");
		salLabel.setFont(new Font("Yu Gothic UI", Font.BOLD, 18));
		salLabel.setBounds(24, 183, 53, 25);
		contentPane.add(salLabel);
		
		IDField = new JTextField();
		IDField.setBounds(87, 85, 217, 37);
		contentPane.add(IDField);
		IDField.setColumns(10);
		
		nameField = new JTextField();
		nameField.setColumns(10);
		nameField.setBounds(87, 133, 217, 37);
		contentPane.add(nameField);
		
		salaryField = new JTextField();
		salaryField.setColumns(10);
		salaryField.setBounds(87, 181, 217, 37);
		contentPane.add(salaryField);
		
		
		
		JComboBox<String> DepartmentList = new JComboBox();
		DepartmentList.setBorder(new SoftBevelBorder(BevelBorder.LOWERED, null, null, null, null));
		DepartmentList.setFont(new Font("Yu Gothic UI", Font.BOLD, 14));
		DepartmentList.setSelectedIndex(-1);
		DepartmentList.setBounds(127, 229, 177, 37);
		
		loadDepartments(DepartmentList);
		
		contentPane.add(DepartmentList);
		
		JLabel lblDepartment = new JLabel("Department:");
		lblDepartment.setLabelFor(DepartmentList);
		lblDepartment.setFont(new Font("Yu Gothic UI", Font.BOLD, 18));
		lblDepartment.setBounds(10, 233, 107, 25);
		contentPane.add(lblDepartment);
		
		JButton AddEmployeeBtn = new JButton("Add");
		AddEmployeeBtn.setForeground(new Color(51, 0, 51));
		AddEmployeeBtn.setFont(new Font("Verdana", Font.BOLD, 16));
		AddEmployeeBtn.setBackground(new Color(0, 255, 102));
		AddEmployeeBtn.setBorder(new EtchedBorder(EtchedBorder.LOWERED, null, null));
		AddEmployeeBtn.setBounds(369, 104, 120, 46);
		contentPane.add(AddEmployeeBtn);
		AddEmployeeBtn.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				int empid = Integer.parseInt(IDField.getText());
				String name = nameField.getText();
				int sal = Integer.parseInt(salaryField.getText());
				int depId = departments.get(DepartmentList.getSelectedItem());
						try(Connection con = JdbcConnection.getConnection(url, uname, pass)) {
							PreparedStatement stmt = con.prepareStatement("Insert into employees values(?,?,?,?)");
							stmt.setInt(1, empid);
							stmt.setString(2, name);
							stmt.setInt(3, sal);
							stmt.setInt(4, depId);
							int res = stmt.executeUpdate();
							if(res > 0) {
								JOptionPane.showMessageDialog(AddEmployeeBtn,"Successfully Added","Success",JOptionPane.INFORMATION_MESSAGE);
								
							}
							
						}catch(Exception s) {
							JOptionPane.showMessageDialog(AddEmployeeBtn,s.getMessage(),"Error Adding",JOptionPane.ERROR_MESSAGE);
						}
			}
		});
		
		JButton btnClear = new JButton("Clear");
		btnClear.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				IDField.setText("");
				nameField.setText("");
				salaryField.setText("");
				DepartmentList.setSelectedIndex(0);
			}
		});
		btnClear.setForeground(new Color(51, 0, 51));
		btnClear.setFont(new Font("Verdana", Font.BOLD, 16));
		btnClear.setBorder(new EtchedBorder(EtchedBorder.LOWERED, null, null));
		btnClear.setBackground(new Color(255, 0, 51));
		btnClear.setBounds(369, 172, 120, 46);
		contentPane.add(btnClear);


	}
}
