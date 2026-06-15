package Project;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;
import java.io.*;

public class project extends JFrame implements ActionListener {

    JComboBox<String> dataType;
    JButton openButton, clearButton, exitButton;
    JTable table;
    DefaultTableModel model;

    public project() {

        setTitle("Student & Employee Data Reader");
        setSize(900, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel topPanel = new JPanel();

        dataType = new JComboBox<>();
        dataType.addItem("Student Data");
        dataType.addItem("Employee Data");

        openButton = new JButton("Open File");
        clearButton = new JButton("Clear");
        exitButton = new JButton("Exit");

        openButton.addActionListener(this);
        clearButton.addActionListener(this);
        exitButton.addActionListener(this);

        topPanel.add(new JLabel("Select Data Type:"));
        topPanel.add(dataType);
        topPanel.add(openButton);
        topPanel.add(clearButton);
        topPanel.add(exitButton);

        add(topPanel, BorderLayout.NORTH);

        model = new DefaultTableModel();
        table = new JTable(model);

        add(new JScrollPane(table), BorderLayout.CENTER);

        setVisible(true);
    }

    private void setStudentColumns() {

        model.setColumnCount(0);

        model.addColumn("Student ID");
        model.addColumn("Name");
        model.addColumn("Age");
        model.addColumn("Course");
        model.addColumn("Marks");
    }

    private void setEmployeeColumns() {

        model.setColumnCount(0);

        model.addColumn("Employee ID");
        model.addColumn("Name");
        model.addColumn("Age");
        model.addColumn("Designation");
        model.addColumn("Experience");
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        if (e.getSource() == openButton) {

            JFileChooser chooser = new JFileChooser();

            int result = chooser.showOpenDialog(this);

            if (result == JFileChooser.APPROVE_OPTION) {

                File file = chooser.getSelectedFile();

                try {

                    BufferedReader br =
                            new BufferedReader(new FileReader(file));

                    model.setRowCount(0);

                    if (dataType.getSelectedItem().equals("Student Data")) {
                        setStudentColumns();
                    } else {
                        setEmployeeColumns();
                    }

                    String line;

                    while ((line = br.readLine()) != null) {

                        String[] data = line.split(",");

                        if (data.length == 5) {
                            model.addRow(data);
                        }
                    }

                    br.close();

                    JOptionPane.showMessageDialog(this,
                            "Data Loaded Successfully!");

                } catch (Exception ex) {

                    JOptionPane.showMessageDialog(this,
                            "Error Reading File!");
                }
            }
        }

        if (e.getSource() == clearButton) {
            model.setRowCount(0);
        }

        if (e.getSource() == exitButton) {
            System.exit(0);
        }
    }

    public static void main(String[] args) {
        new project();
    }
}