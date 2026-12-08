
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Font;
import java.awt.GridLayout;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;
import javax.swing.table.DefaultTableModel;

public class HospitalManagementSystem extends JFrame {

    JTextField nameField, ageField, diseaseField;
    JTextField doctorField, contactField, searchField;
    JComboBox<String> genderBox;
    JTable patientTable;
    DefaultTableModel model;

    public HospitalManagementSystem() {

        setTitle("Hospital Management System");
        setSize(1000, 650);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel mainPanel = new JPanel(new BorderLayout(15, 15));
        mainPanel.setBackground(new Color(240, 248, 255));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(15, 20, 15, 20));

        // Heading
        JLabel heading = new JLabel(
            "HOSPITAL MANAGEMENT SYSTEM",
            JLabel.CENTER
        );

        heading.setFont(new Font("Arial", Font.BOLD, 26));
        heading.setForeground(new Color(20, 80, 130));

        mainPanel.add(heading, BorderLayout.NORTH);

        // Patient form
        JPanel formPanel = new JPanel(new GridLayout(7, 2, 10, 12));
        formPanel.setBackground(Color.WHITE);
        formPanel.setBorder(BorderFactory.createTitledBorder(
            "Patient Registration"
        ));

        nameField = new JTextField();
        ageField = new JTextField();
        diseaseField = new JTextField();
        doctorField = new JTextField();
        contactField = new JTextField();

        genderBox = new JComboBox<>(
            new String[]{"Male", "Female", "Other"}
        );

        formPanel.add(new JLabel("Patient Name:"));
        formPanel.add(nameField);

        formPanel.add(new JLabel("Age:"));
        formPanel.add(ageField);

        formPanel.add(new JLabel("Gender:"));
        formPanel.add(genderBox);

        formPanel.add(new JLabel("Disease:"));
        formPanel.add(diseaseField);

        formPanel.add(new JLabel("Doctor Name:"));
        formPanel.add(doctorField);

        formPanel.add(new JLabel("Contact Number:"));
        formPanel.add(contactField);

        JButton addButton = new JButton("Add Patient");
        JButton clearButton = new JButton("Clear Fields");

        addButton.setBackground(new Color(30, 150, 90));
        addButton.setForeground(Color.WHITE);

        clearButton.setBackground(new Color(230, 170, 40));
        clearButton.setForeground(Color.BLACK);

        formPanel.add(addButton);
        formPanel.add(clearButton);

        // Patient table
        String[] columns = {
            "Patient ID", "Name", "Age",
            "Gender", "Disease", "Doctor", "Contact"
        };

        model = new DefaultTableModel(columns, 0);
        patientTable = new JTable(model);

        patientTable.setRowHeight(28);
        patientTable.getTableHeader().setFont(
            new Font("Arial", Font.BOLD, 13)
        );

        JScrollPane scrollPane = new JScrollPane(patientTable);

        JPanel tablePanel = new JPanel(new BorderLayout(5, 10));
        tablePanel.setBackground(Color.WHITE);
        tablePanel.setBorder(BorderFactory.createTitledBorder(
            "Patient Records"
        ));

        searchField = new JTextField(15);

        JButton searchButton = new JButton("Search");
        JButton deleteButton = new JButton("Delete Selected");

        JPanel searchPanel = new JPanel();
        searchPanel.setBackground(Color.WHITE);

        searchPanel.add(new JLabel("Search Patient:"));
        searchPanel.add(searchField);
        searchPanel.add(searchButton);
        searchPanel.add(deleteButton);

        tablePanel.add(searchPanel, BorderLayout.NORTH);
        tablePanel.add(scrollPane, BorderLayout.CENTER);

        // Center layout
        JPanel centerPanel = new JPanel(new BorderLayout(10, 10));
        centerPanel.setBackground(new Color(240, 248, 255));

        centerPanel.add(formPanel, BorderLayout.NORTH);
        centerPanel.add(tablePanel, BorderLayout.CENTER);

        mainPanel.add(centerPanel, BorderLayout.CENTER);

        // Add patient
        addButton.addActionListener(e -> addPatient());

        // Clear fields
        clearButton.addActionListener(e -> clearFields());

        // Delete patient
        deleteButton.addActionListener(e -> {
            int selected = patientTable.getSelectedRow();

            if (selected != -1) {
                model.removeRow(
                    patientTable.convertRowIndexToModel(selected)
                );
                JOptionPane.showMessageDialog(
                    this, "Patient deleted successfully!"
                );
            } else {
                JOptionPane.showMessageDialog(
                    this, "Please select a patient."
                );
            }
        });

        // Search patient
        searchButton.addActionListener(e -> {
            String search = searchField.getText()
                .trim().toLowerCase();

            patientTable.setRowSorter(
                new javax.swing.table.TableRowSorter<>(model)
            );

            javax.swing.table.TableRowSorter<DefaultTableModel> sorter =
                (javax.swing.table.TableRowSorter<DefaultTableModel>)
                patientTable.getRowSorter();

            if (search.isEmpty()) {
                sorter.setRowFilter(null);
            } else {
                sorter.setRowFilter(
                    javax.swing.RowFilter.regexFilter(
                        "(?i)" + java.util.regex.Pattern.quote(search), 1
                    )
                );
            }
        });

        add(mainPanel);
        setVisible(true);
    }

    private void addPatient() {

        String name = nameField.getText().trim();
        String ageText = ageField.getText().trim();
        String disease = diseaseField.getText().trim();
        String doctor = doctorField.getText().trim();
        String contact = contactField.getText().trim();

        if (name.isEmpty() || ageText.isEmpty()
                || disease.isEmpty() || doctor.isEmpty()
                || contact.isEmpty()) {

            JOptionPane.showMessageDialog(
                this, "Please fill all the fields!"
            );
            return;
        }

        int age;

        try {
            age = Integer.parseInt(ageText);

            if (age <= 0 || age > 120) {
                throw new NumberFormatException();
            }

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(
                this, "Enter a valid age between 1 and 120."
            );
            return;
        }

        if (!contact.matches("[0-9]{10}")) {
            JOptionPane.showMessageDialog(
                this, "Enter a valid 10-digit contact number."
            );
            return;
        }

        int id = model.getRowCount() + 1;

        model.addRow(new Object[]{
            "P" + String.format("%03d", id),
            name,
            age,
            genderBox.getSelectedItem(),
            disease,
            doctor,
            contact
        });

        JOptionPane.showMessageDialog(
            this, "Patient registered successfully!"
        );

        clearFields();
    }

    private void clearFields() {
        nameField.setText("");
        ageField.setText("");
        diseaseField.setText("");
        doctorField.setText("");
        contactField.setText("");
        genderBox.setSelectedIndex(0);
        searchField.setText("");

        if (patientTable.getRowSorter() != null) {
            ((javax.swing.table.TableRowSorter<?>)
                patientTable.getRowSorter()).setRowFilter(null);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(
            () -> new HospitalManagementSystem()
        );
    }
}
