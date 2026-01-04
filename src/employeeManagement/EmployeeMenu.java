package employeeManagement;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JLabel;
import javax.swing.JOptionPane;

import java.awt.Font;
import javax.swing.SwingConstants;
import java.awt.SystemColor;
import java.awt.Color;
import javax.swing.border.MatteBorder;
import java.awt.Component;
import javax.swing.border.SoftBevelBorder;
import javax.swing.border.BevelBorder;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.awt.Cursor;
import javax.swing.GroupLayout;
import javax.swing.GroupLayout.Alignment;
import javax.swing.LayoutStyle.ComponentPlacement;


public class EmployeeMenu extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	
	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					EmployeeMenu frame = new EmployeeMenu();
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
	public EmployeeMenu() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 574, 393);
		contentPane = new JPanel();
		contentPane.setAlignmentX(Component.LEFT_ALIGNMENT);
		contentPane.setBackground(new Color(255, 255, 255));
		contentPane.setBorder(new MatteBorder(1, 1, 1, 1, (Color) new Color(255, 255, 255)));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JLabel headerLabel = new JLabel("Employee Management System");
		headerLabel.setToolTipText("d");
		headerLabel.setOpaque(true);
		headerLabel.setHorizontalAlignment(SwingConstants.CENTER);
		headerLabel.setForeground(SystemColor.textHighlight);
		headerLabel.setFont(new Font("Yu Gothic Medium", Font.BOLD, 18));
		headerLabel.setBorder(new SoftBevelBorder(BevelBorder.RAISED, null, null, null, null));
		headerLabel.setBackground(Color.GRAY);
		headerLabel.setAlignmentX(1.0f);
		headerLabel.setBounds(0, 0, 558, 54);
		contentPane.add(headerLabel);
		
		JPanel panel = new JPanel();
		panel.setBounds(1, 1, 557, 353);
		panel.setBorder(new SoftBevelBorder(BevelBorder.RAISED, null, null, null, null));
		contentPane.add(panel);
		
		JButton AddEmployeeButton = new JButton("Add Employee");
		AddEmployeeButton.setFocusPainted(false);
		AddEmployeeButton.setBorder(new BevelBorder(BevelBorder.RAISED, null, null, null, null));
		AddEmployeeButton.setBackground(new Color(0, 255, 102));
		AddEmployeeButton.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
		AddEmployeeButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				EmployeeAddFrame.showFrame();
			}
		});
		AddEmployeeButton.setHorizontalTextPosition(SwingConstants.CENTER);
		AddEmployeeButton.setFont(new Font("Yu Gothic Medium", Font.BOLD, 14));
		JButton btnDeleteEmployee = new JButton("Delete Employee");
		btnDeleteEmployee.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				DeleteEmployeeFrame.getFrame();
			}
		});
		btnDeleteEmployee.setHorizontalTextPosition(SwingConstants.CENTER);
		btnDeleteEmployee.setFont(new Font("Yu Gothic Medium", Font.BOLD, 14));
		btnDeleteEmployee.setFocusPainted(false);
		btnDeleteEmployee.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
		btnDeleteEmployee.setBorder(new BevelBorder(BevelBorder.RAISED, null, null, null, null));
		btnDeleteEmployee.setBackground(new Color(255, 0, 51));
		
		JButton btnViewAll = new JButton("View All Employees");
		btnViewAll.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				ViewAll.getComponent();
			}
		});
	
		btnViewAll.setHorizontalTextPosition(SwingConstants.CENTER);
		btnViewAll.setFont(new Font("Yu Gothic Medium", Font.BOLD, 14));
		btnViewAll.setFocusPainted(false);
		btnViewAll.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
		btnViewAll.setBorder(new BevelBorder(BevelBorder.RAISED, null, null, null, null));
		btnViewAll.setBackground(new Color(64, 128, 128));
		
		JButton btnFindEmployee = new JButton("Find Employee ");
		btnFindEmployee.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				FindEmployeeFrame fs = new FindEmployeeFrame();
				fs.setVisible(true);
			}
		});
		btnFindEmployee.setHorizontalTextPosition(SwingConstants.CENTER);
		btnFindEmployee.setFont(new Font("Yu Gothic Medium", Font.BOLD, 14));
		btnFindEmployee.setFocusPainted(false);
		btnFindEmployee.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
		btnFindEmployee.setBorder(new BevelBorder(BevelBorder.RAISED, null, null, null, null));
		btnFindEmployee.setBackground(new Color(64, 128, 128));
		
		JButton btnUpdateEmployeeDetails = new JButton("Update Employee Details");
		btnUpdateEmployeeDetails.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				String s = JOptionPane.showInputDialog("Enter Employee Id to update");
				if(s!=null || !s.trim().isEmpty()) {
					try {
						int id = Integer.parseInt(s);
						UpdateEmployeeFrame.getFrame(id);
					}catch(NumberFormatException es) {
						JOptionPane.showMessageDialog(btnUpdateEmployeeDetails, "Invalid Id");
					}
				}else {
					JOptionPane.showMessageDialog(btnUpdateEmployeeDetails, "Please Enter Valid ID");
					return;

				}

			}
			
		});
		btnUpdateEmployeeDetails.setHorizontalTextPosition(SwingConstants.CENTER);
		btnUpdateEmployeeDetails.setFont(new Font("Yu Gothic Medium", Font.BOLD, 14));
		btnUpdateEmployeeDetails.setFocusPainted(false);
		btnUpdateEmployeeDetails.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
		btnUpdateEmployeeDetails.setBorder(new BevelBorder(BevelBorder.RAISED, null, null, null, null));
		btnUpdateEmployeeDetails.setBackground(new Color(64, 128, 128));
		GroupLayout gl_panel = new GroupLayout(panel);
		gl_panel.setHorizontalGroup(
			gl_panel.createParallelGroup(Alignment.TRAILING)
				.addGroup(gl_panel.createSequentialGroup()
					.addGap(26)
					.addGroup(gl_panel.createParallelGroup(Alignment.LEADING)
						.addComponent(AddEmployeeButton, GroupLayout.PREFERRED_SIZE, 200, GroupLayout.PREFERRED_SIZE)
						.addComponent(btnUpdateEmployeeDetails, GroupLayout.PREFERRED_SIZE, 200, GroupLayout.PREFERRED_SIZE))
					.addPreferredGap(ComponentPlacement.RELATED, 108, Short.MAX_VALUE)
					.addGroup(gl_panel.createParallelGroup(Alignment.LEADING)
						.addComponent(btnDeleteEmployee, GroupLayout.PREFERRED_SIZE, 200, GroupLayout.PREFERRED_SIZE)
						.addComponent(btnFindEmployee, GroupLayout.PREFERRED_SIZE, 200, GroupLayout.PREFERRED_SIZE))
					.addGap(17))
				.addGroup(gl_panel.createSequentialGroup()
					.addContainerGap(154, Short.MAX_VALUE)
					.addComponent(btnViewAll, GroupLayout.PREFERRED_SIZE, 249, GroupLayout.PREFERRED_SIZE)
					.addGap(148))
		);
		gl_panel.setVerticalGroup(
			gl_panel.createParallelGroup(Alignment.LEADING)
				.addGroup(gl_panel.createSequentialGroup()
					.addGap(60)
					.addGroup(gl_panel.createParallelGroup(Alignment.BASELINE)
						.addComponent(AddEmployeeButton, GroupLayout.PREFERRED_SIZE, 75, GroupLayout.PREFERRED_SIZE)
						.addComponent(btnDeleteEmployee, GroupLayout.PREFERRED_SIZE, 75, GroupLayout.PREFERRED_SIZE))
					.addGap(23)
					.addGroup(gl_panel.createParallelGroup(Alignment.BASELINE)
						.addComponent(btnFindEmployee, GroupLayout.PREFERRED_SIZE, 75, GroupLayout.PREFERRED_SIZE)
						.addComponent(btnUpdateEmployeeDetails, GroupLayout.PREFERRED_SIZE, 75, GroupLayout.PREFERRED_SIZE))
					.addGap(18)
					.addComponent(btnViewAll, GroupLayout.PREFERRED_SIZE, 75, GroupLayout.PREFERRED_SIZE)
					.addContainerGap(21, Short.MAX_VALUE))
		);
		panel.setLayout(gl_panel);

	}
}
