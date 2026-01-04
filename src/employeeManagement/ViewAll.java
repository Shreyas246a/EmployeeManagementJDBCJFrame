package employeeManagement;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;
import javax.xml.crypto.Data;

import java.awt.ScrollPane;
import java.awt.Scrollbar;
import java.sql.Connection;
import java.sql.ResultSet;

import javax.swing.JScrollPane;
import javax.swing.JScrollBar;
import java.awt.BorderLayout;
import java.awt.Font;
import javax.swing.JLabel;
import javax.swing.SwingConstants;
import javax.swing.border.SoftBevelBorder;
import javax.swing.border.BevelBorder;
import java.awt.Component;
import java.awt.Rectangle;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.print.PrinterException;
import java.awt.event.ActionEvent;
import java.awt.FlowLayout;

public class ViewAll extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private static ViewAll obj;
	private JTable table;
	/**
	 * Launch the application.
	 */
	public static void getComponent() {
		if(obj==null || !obj.isDisplayable()) {
			obj = new ViewAll();
		}
		obj.setVisible(true);
		obj.toFront();
	}
	
	public void loadEmployee() {
		DefaultTableModel model = (DefaultTableModel) table.getModel();
		model.setRowCount(0);
		try(Connection con = JdbcConnection.getConnection(DatabaseCreds.getUrl(), DatabaseCreds.getUname(), DatabaseCreds.getPass())){
			String query = "Select e.EmployeeId,e.EmployeeName,e.salary,d.departmentName from Employees e join departments d on e.departmentId = d.departmentId";
			ResultSet rs = con.createStatement().executeQuery(query);
			while(rs.next()) {
				model.addRow(new Object[] {rs.getInt(1),rs.getString(2),rs.getInt(3),rs.getString(4)});
			}
		}catch(Exception e) {
			
		}
		
	}
	
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				getComponent();
			}
		});
	}

	/**
	 * Create the frame.
	 */
	@SuppressWarnings("serial")
	private ViewAll() {
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		setBounds(100, 100, 767, 548);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(new BorderLayout(0, 0));
		
		JScrollPane scrollPane = new JScrollPane();
		scrollPane.setAlignmentY(Component.BOTTOM_ALIGNMENT);
		contentPane.add(scrollPane, BorderLayout.CENTER);
		JScrollBar scrollBar = new JScrollBar();
		scrollPane.setRowHeaderView(scrollBar);
		table = new JTable();
		table.setFont(new Font("Yu Gothic UI", Font.PLAIN, 12));
		table.setEnabled(false);
		table.setRowSelectionAllowed(false);
		table.setRowHeight(30);
		table.setModel(new DefaultTableModel(
			new Object[][] {
			},
			new String[] {
				 "ID", "Name", "Salary","Department"
			}
		) {
			boolean[] columnEditables = new boolean[] {
				false, true, true, true, true
			};
			public boolean isCellEditable(int row, int column) {
				return columnEditables[column];
			}
		});
		table.getTableHeader().setReorderingAllowed(false);
		loadEmployee();
		scrollPane.setViewportView(table);
		
		JLabel lblNewLabel = new JLabel("All Employee Details");
		lblNewLabel.setBounds(new Rectangle(0, 10, 0, 310));
		lblNewLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
		lblNewLabel.setHorizontalAlignment(SwingConstants.CENTER);
		lblNewLabel.setFont(new Font("Yu Gothic UI Semibold", Font.BOLD, 32));
		lblNewLabel.setBorder(new SoftBevelBorder(BevelBorder.RAISED, null, null, null, null));
		contentPane.add(lblNewLabel, BorderLayout.NORTH);
		
		JPanel panel = new JPanel();
		contentPane.add(panel, BorderLayout.SOUTH);
		panel.setLayout(new FlowLayout(FlowLayout.CENTER, 5, 5));
		
		JButton btnNewButton = new JButton("Print");
		btnNewButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				try {
					table.print();
				} catch (PrinterException e1) {
					// TODO Auto-generated catch block
					e1.printStackTrace();
				}
			}
		});
		btnNewButton.setFont(new Font("Yu Gothic UI Semilight", Font.PLAIN, 16));
		btnNewButton.setVerticalAlignment(SwingConstants.BOTTOM);
		btnNewButton.setHorizontalAlignment(SwingConstants.LEFT);
		btnNewButton.setBounds(new Rectangle(3, 243, 0, 0));
		btnNewButton.setAlignmentY(1.0f);
		btnNewButton.setAlignmentX(1.0f);
		panel.add(btnNewButton);

	}
}
