
package employee.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class UpdateEmployee extends JFrame implements ActionListener {

    JTextField tffname, tfaddress, tfphone, tfemail, tfsalary, tfeducation, tfdesignation;
    JLabel lblname, lbldob, lblaadhar, lblempId;
    JButton updateBtn, backBtn;
    String empId;

    UpdateEmployee(String empId) {
        this.empId = empId;

        setTitle("EmployeeVista - Update Employee");
        getContentPane().setBackground(new Color(245, 247, 250));
        setLayout(null);

        // ==================== HEADER ====================
        JLabel heading = new JLabel("Update Employee Details");
        heading.setFont(new Font("Poppins", Font.BOLD, 28));
        heading.setForeground(new Color(44, 62, 80));
        heading.setBounds(280, 25, 400, 50);
        add(heading);

        // ==================== MAIN CARD PANEL ====================
        JPanel panel = new JPanel();
        panel.setBackground(Color.WHITE);
        panel.setBounds(60, 100, 780, 480);
        panel.setLayout(null);
        panel.setBorder(BorderFactory.createLineBorder(new Color(189, 195, 199), 1));
        add(panel);

        int y = 30;
        int gap = 55;

        // Row 1
        addLabel(panel, "Name", 40, y);
        lblname = addDisplayLabel(panel, "", 220, y);

        addLabel(panel, "Father's Name", 420, y);
        tffname = addTextField(panel, 620, y);

        y += gap;

        // Row 2
        addLabel(panel, "Date of Birth", 40, y);
        lbldob = addDisplayLabel(panel, "", 220, y);

        addLabel(panel, "Salary", 420, y);
        tfsalary = addTextField(panel, 620, y);

        y += gap;

        // Row 3
        addLabel(panel, "Address", 40, y);
        tfaddress = addTextField(panel, 220, y);

        addLabel(panel, "Phone", 420, y);
        tfphone = addTextField(panel, 620, y);

        y += gap;

        // Row 4
        addLabel(panel, "Email", 40, y);
        tfemail = addTextField(panel, 220, y);

        addLabel(panel, "Highest Education", 420, y);
        tfeducation = addTextField(panel, 620, y);

        y += gap;

        // Row 5
        addLabel(panel, "Designation", 40, y);
        tfdesignation = addTextField(panel, 220, y);

        addLabel(panel, "Aadhar Number", 420, y);
        lblaadhar = addDisplayLabel(panel, "", 620, y);

        y += gap;

        // Row 6 - Employee ID
        addLabel(panel, "Employee ID", 40, y);
        lblempId = addDisplayLabel(panel, "", 220, y);

        // Load existing data
        loadEmployeeData();

        // ==================== BUTTONS ====================
        updateBtn = createModernButton("Update Details", new Color(46, 204, 113));
        updateBtn.setBounds(220, 620, 180, 45);
        updateBtn.addActionListener(this);
        add(updateBtn);

        backBtn = createModernButton("Back", new Color(231, 76, 60));
        backBtn.setBounds(480, 620, 180, 45);
        backBtn.addActionListener(this);
        add(backBtn);

        setSize(900, 750);
        setLocation(250, 50);
        setVisible(true);
    }

    private void loadEmployeeData() {
        try {
            Conn c = new Conn();
            String query = "SELECT * FROM employee WHERE empId = '" + empId + "'";
            ResultSet rs = c.s.executeQuery(query);

            if (rs.next()) {
                lblname.setText(rs.getString("name"));
                tffname.setText(rs.getString("fname"));
                lbldob.setText(rs.getString("dob"));
                tfaddress.setText(rs.getString("address"));
                tfsalary.setText(rs.getString("salary"));
                tfphone.setText(rs.getString("phone"));
                tfemail.setText(rs.getString("email"));
                tfeducation.setText(rs.getString("education"));
                tfdesignation.setText(rs.getString("designation"));
                lblaadhar.setText(rs.getString("aadhar"));
                lblempId.setText(rs.getString("empId"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Helper methods for clean UI
    private void addLabel(JPanel p, String text, int x, int y) {
        JLabel lbl = new JLabel(text);
        lbl.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        lbl.setBounds(x, y, 160, 30);
        p.add(lbl);
    }

    private JLabel addDisplayLabel(JPanel p, String text, int x, int y) {
        JLabel lbl = new JLabel(text);
        lbl.setFont(new Font("Segoe UI", Font.BOLD, 16));
        lbl.setForeground(new Color(44, 62, 80));
        lbl.setBounds(x, y, 180, 30);
        p.add(lbl);
        return lbl;
    }

    private JTextField addTextField(JPanel p, int x, int y) {
        JTextField tf = new JTextField();
        tf.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        tf.setBounds(x, y, 180, 35);
        tf.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(189, 195, 199)),
                BorderFactory.createEmptyBorder(5, 10, 5, 10)));
        p.add(tf);
        return tf;
    }

    private JButton createModernButton(String text, Color bgColor) {
        JButton btn = new JButton(text);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 16));
        btn.setBackground(bgColor);
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.setBorder(BorderFactory.createEmptyBorder());
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        return btn;
    }

    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == updateBtn) {
            try {
                Conn c = new Conn();
                String query = "UPDATE employee SET " +
                        "fname = '" + tffname.getText() + "', " +
                        "salary = '" + tfsalary.getText() + "', " +
                        "address = '" + tfaddress.getText() + "', " +
                        "phone = '" + tfphone.getText() + "', " +
                        "email = '" + tfemail.getText() + "', " +
                        "education = '" + tfeducation.getText() + "', " +
                        "designation = '" + tfdesignation.getText() + "' " +
                        "WHERE empId = '" + empId + "'";

                c.s.executeUpdate(query);
                JOptionPane.showMessageDialog(null, "Employee details updated successfully!");
                setVisible(false);
                new Home();

            } catch (Exception e) {
                e.printStackTrace();
                JOptionPane.showMessageDialog(null, "Error updating details!");
            }
        } else {
            setVisible(false);
            new Home();
        }
    }

    public static void main(String[] args) {
        new UpdateEmployee("");   // For testing only
    }
}