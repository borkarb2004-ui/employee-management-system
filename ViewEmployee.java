package employee.management.system;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;
import net.proteanit.sql.DbUtils;

public class ViewEmployee extends JFrame implements ActionListener {

    JTable table;
    Choice cemployeeId;
    JButton search, print, update, back;

    ViewEmployee() {
        setTitle("EmployeeVista - View Employees");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        getContentPane().setBackground(new Color(245, 247, 250)); // Soft modern background
        setLayout(null);

        // ==================== HEADER ====================
        JLabel header = new JLabel("Employee Directory");
        header.setFont(new Font("Poppins", Font.BOLD, 28));
        header.setForeground(new Color(44, 62, 80));
        header.setBounds(40, 25, 400, 45);
        add(header);

        // ==================== SEARCH PANEL ====================
        JPanel searchPanel = new JPanel();
        searchPanel.setBackground(Color.WHITE);
        searchPanel.setBounds(40, 90, 820, 65);
        searchPanel.setLayout(null);
        searchPanel.setBorder(BorderFactory.createLineBorder(new Color(189, 195, 199), 1));
        add(searchPanel);

        JLabel searchlbl = new JLabel("Search by Employee ID");
        searchlbl.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        searchlbl.setBounds(30, 22, 180, 25);
        searchPanel.add(searchlbl);

        cemployeeId = new Choice();
        cemployeeId.setFont(new Font("Segoe UI", Font.PLAIN, 15));
        cemployeeId.setBounds(220, 20, 180, 30);
        searchPanel.add(cemployeeId);

        // Load Employee IDs
        loadEmployeeIds();

        // ==================== BUTTONS ====================
        search = createModernButton("Search", new Color(52, 152, 219));
        search.setBounds(430, 18, 100, 35);
        search.addActionListener(this);
        searchPanel.add(search);

        print = createModernButton("Print", new Color(46, 204, 113));
        print.setBounds(545, 18, 100, 35);
        print.addActionListener(this);
        searchPanel.add(print);

        update = createModernButton("Update", new Color(241, 196, 15));
        update.setBounds(660, 18, 100, 35);
        update.addActionListener(this);
        searchPanel.add(update);

        back = createModernButton("Back", new Color(231, 76, 60));
        back.setBounds(775, 18, 100, 35);
        back.addActionListener(this);
        searchPanel.add(back);

        // ==================== TABLE ====================
        table = new JTable();
        table.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        table.setRowHeight(28);
        table.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 15));
        table.getTableHeader().setBackground(new Color(44, 62, 80));
        table.getTableHeader().setForeground(Color.WHITE);
        table.setSelectionBackground(new Color(52, 152, 219));

        JScrollPane jsp = new JScrollPane(table);
        jsp.setBounds(40, 180, 820, 420);
        jsp.getViewport().setBackground(Color.WHITE);
        add(jsp);

        // Load full table initially
        loadAllEmployees();

        setSize(900, 680);
        setLocation(250, 80);
        setVisible(true);
    }

    // ==================== HELPER METHODS ====================
    private void loadEmployeeIds() {
        try {
            Conn c = new Conn();
            ResultSet rs = c.s.executeQuery("SELECT empId FROM employee ORDER BY empId");
            while (rs.next()) {
                cemployeeId.add(rs.getString("empId"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void loadAllEmployees() {
        try {
            Conn c = new Conn();
            ResultSet rs = c.s.executeQuery("SELECT * FROM employee");
            table.setModel(DbUtils.resultSetToTableModel(rs));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private JButton createModernButton(String text, Color color) {
        JButton btn = new JButton(text);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btn.setBackground(color);
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.setBorder(BorderFactory.createEmptyBorder());
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        return btn;
    }

    // ==================== ACTION PERFORMED ====================
    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == search) {
            String query = "SELECT * FROM employee WHERE empId = '" + cemployeeId.getSelectedItem() + "'";
            try {
                Conn c = new Conn();
                ResultSet rs = c.s.executeQuery(query);
                table.setModel(DbUtils.resultSetToTableModel(rs));
            } catch (Exception e) {
                e.printStackTrace();
            }

        } else if (ae.getSource() == print) {
            try {
                table.print();
            } catch (Exception e) {
                e.printStackTrace();
            }

        } else if (ae.getSource() == update) {
            setVisible(false);
            new UpdateEmployee(cemployeeId.getSelectedItem());

        } else if (ae.getSource() == back) {
            setVisible(false);
            new Home();
        }
    }

    public static void main(String[] args) {
        new ViewEmployee();
    }
}