package employeeManagement;

import java.awt.EventQueue;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.border.EmptyBorder;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Color;

public class UpdateEmployeeFrame extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField txtId, txtName, txtSalary;
	private JComboBox<String> deptCombo;
	private static UpdateEmployeeFrame frame;
	/**
	 * Launch the application.
	 */
	public static void getFrame(int empid) {
		if(frame == null || !frame.isDisplayable()) {
		frame = new UpdateEmployeeFrame(empid);
		}
		frame.setVisible(true);
		frame.toFront();
	}
	private void loadDepartments() {
	    try {
	        Connection con = JdbcConnection.getConnection(
	            DatabaseCreds.getUrl(),
	            DatabaseCreds.getUname(),
	            DatabaseCreds.getPass()
	        );

	        String sql = "SELECT departmentName FROM departments";
	        PreparedStatement ps = con.prepareStatement(sql);
	        ResultSet rs = ps.executeQuery();

	        while (rs.next()) {
	            deptCombo.addItem(rs.getString("departmentName"));
	        }

	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	}

	private void loadEmployeeData(int empId) {
	    try {
	        Connection con = JdbcConnection.getConnection(
	            DatabaseCreds.getUrl(),
	            DatabaseCreds.getUname(),
	            DatabaseCreds.getPass()
	        );

	        String sql = """
	            SELECT e.EmployeeId, e.EmployeeName, e.salary, d.departmentName
	            FROM Employees e
	            JOIN departments d ON e.departmentId = d.departmentId
	            WHERE e.EmployeeId = ?
	        """;

	        PreparedStatement ps = con.prepareStatement(sql);
	        ps.setInt(1, empId);
	        ResultSet rs = ps.executeQuery();
	        if(!rs.next()) {
	        	JOptionPane.showMessageDialog(contentPane, "Employee not found");
	        	frame.dispose();
	        }
	            txtId.setText(String.valueOf(rs.getInt("EmployeeId")));
	            txtName.setText(rs.getString("EmployeeName"));
	            txtSalary.setText(String.valueOf(rs.getInt("salary")));
	            deptCombo.setSelectedItem(rs.getString("departmentName"));
	        

	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	}
	private void updateEmployee() {
		try(Connection con = JdbcConnection.getConnection(DatabaseCreds.getUrl(), DatabaseCreds.getUname(), DatabaseCreds.getPass())){
			
	        String sql = """
	                UPDATE Employees
	                SET EmployeeName = ?, salary = ?, departmentId = 
	                (SELECT departmentId FROM departments WHERE departmentName = ?)
	                WHERE EmployeeId = ?
	            """;

	        PreparedStatement ps = con.prepareStatement(sql);
	        ps.setString(1, txtName.getText());
	        ps.setInt(2, Integer.parseInt(txtSalary.getText()));
	        ps.setString(3, deptCombo.getSelectedItem().toString());
	        ps.setInt(4, Integer.parseInt(txtId.getText()));
	        int updated = ps.executeUpdate();

	        if (updated > 0) {
	            JOptionPane.showMessageDialog(this, "Employee updated successfully!");
	            dispose(); // close window
	        }
		}catch(Exception ex) {
			JOptionPane.showMessageDialog(contentPane, "Update Failed","Failed",JOptionPane.ERROR_MESSAGE);
			ex.printStackTrace();
		}
	}
	public void init() {
		JLabel lblId = new JLabel("Employee ID:");
		lblId.setFont(new Font("Yu Gothic UI Semibold", Font.BOLD, 18));
		lblId.setSize(new Dimension(8, 0));
	    lblId.setBounds(47, 64, 121, 30);
	    getContentPane().add(lblId);

	    txtId = new JTextField();
	    txtId.setBackground(new Color(255, 255, 255));
	    txtId.setFont(new Font("Yu Gothic UI Light", Font.PLAIN, 16));
	    txtId.setBounds(178, 58, 253, 36);
	    txtId.setEditable(false);
	    getContentPane().add(txtId);

	    JLabel lblName = new JLabel("Name:");
	    lblName.setFont(new Font("Yu Gothic UI Semibold", Font.BOLD, 18));
	    lblName.setSize(new Dimension(8, 0));
	    lblName.setBounds(47, 118, 62, 30);
	    getContentPane().add(lblName);

	    txtName = new JTextField();
	    txtName.setFont(new Font("Yu Gothic UI Light", Font.PLAIN, 16));
	    txtName.setBounds(178, 112, 253, 36);
	    getContentPane().add(txtName);
	    
	   	JLabel lblSalary = new JLabel("Salary:");
	   	lblSalary.setFont(new Font("Yu Gothic UI Semibold", Font.BOLD, 18));
	   	lblSalary.setSize(new Dimension(8, 0));
	   	lblSalary.setBounds(47, 174, 108, 31);
	   	getContentPane().add(lblSalary);

	    txtSalary = new JTextField();
	    txtSalary.setFont(new Font("Yu Gothic UI Light", Font.PLAIN, 16));
	    txtSalary.setBounds(178, 170, 253, 36);
	    getContentPane().add(txtSalary);

	    JLabel lblDept = new JLabel("Department:");
	    lblDept.setFont(new Font("Yu Gothic UI Semibold", Font.BOLD, 18));
	    lblDept.setSize(new Dimension(8, 0));
	    lblDept.setBounds(47, 225, 135, 43);
	    getContentPane().add(lblDept);

	    deptCombo = new JComboBox<>();
	    deptCombo.setBounds(178, 232, 252, 36);
	    getContentPane().add(deptCombo);

	    JButton btnUpdate = new JButton("Update");
	    btnUpdate.setBounds(224, 298, 173, 43);
	    getContentPane().add(btnUpdate);
	    btnUpdate.addActionListener(e -> updateEmployee());
	}
	/**
	 * Create the frame.
	 */
	private UpdateEmployeeFrame(int id) {
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		setBounds(100, 100, 550, 407);
		contentPane = new JPanel();
		contentPane.setSize(new Dimension(8, 0));
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		init();
		loadDepartments();
		loadEmployeeData(id);

	}

}
