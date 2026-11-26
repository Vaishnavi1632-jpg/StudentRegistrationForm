import javax.swing.*;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableRowSorter;
import java.awt.*;
import java.awt.event.*;
import java.io.*;
import java.util.regex.Pattern;

/**
 * Student Registration Form (Java Swing)
 *
 * Name   : <your name>
 * Roll No: <your roll no>
 * ZPRN   : <your zprn>
 *
 * Main window = clean registration form (like a normal form).
 * Saved registrations are shown only when you click "View Registrations".
 */
public class StudentRegistrationForm extends JFrame implements ActionListener {

    // Form fields
    private JTextField txtName, txtEmail, txtRoll, txtZprn, txtPhone, txtAddress;
    private JComboBox<String> cmbDivision, cmbDepartment, cmbYear, cmbEvent, cmbMode;
    private JRadioButton rbMale, rbFemale, rbOther;
    private JButton btnSubmit, btnReset, btnView, btnExit;

    // Data (kept in memory + saved in file); shown only in the "View" window
    private DefaultTableModel model;

    private static final String FILE_NAME = "registrations.csv";
    private static final String[] COLUMNS = {"Name", "Email", "Roll No", "Division", "ZPRN", "Phone",
            "Department", "Year", "Gender", "Address", "Event", "Mode"};

    public StudentRegistrationForm() {
        setTitle("ZCOER - Student Registration Form");
        setSize(1000, 620);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(8, 8));

        model = new DefaultTableModel(COLUMNS, 0) {
            @Override public boolean isCellEditable(int r, int c) { return false; }
        };
        loadFromFile();

        add(createHeader(), BorderLayout.NORTH);
        add(createForm(), BorderLayout.CENTER);
        add(createButtons(), BorderLayout.SOUTH);
        setVisible(true);
    }

    // ---------------- Main form UI ----------------
    private JPanel createHeader() {
        JPanel p = new JPanel(new BorderLayout());
        p.setBackground(new Color(25, 60, 120));
        p.setBorder(BorderFactory.createEmptyBorder(14, 10, 14, 10));
        JLabel l = new JLabel("Student Registration Form", JLabel.CENTER);
        l.setFont(new Font("Segoe UI", Font.BOLD, 24));
        l.setForeground(Color.WHITE);
        p.add(l, BorderLayout.CENTER);
        return p;
    }

    private JPanel createForm() {
        JPanel p = new JPanel(new GridBagLayout());
        p.setBorder(BorderFactory.createTitledBorder("Participant Details"));

        txtName = new JTextField();
        txtEmail = new JTextField();
        txtRoll = new JTextField();
        txtZprn = new JTextField();
        txtPhone = new JTextField();
        txtAddress = new JTextField();
        cmbDivision = new JComboBox<>(new String[]{"Select", "A", "B", "C"});
        cmbDepartment = new JComboBox<>(new String[]{"Select", "Computer", "IT", "AI & DS",
                "E&TC", "Mechanical", "Civil"});
        cmbYear = new JComboBox<>(new String[]{"Select", "FE", "SE", "TE", "BE"});
        cmbEvent = new JComboBox<>(new String[]{"Select", "Java Workshop", "Python Workshop",
                "Web Development Workshop", "AI & ML Seminar", "Hackathon", "Technical Quiz"});
        cmbMode = new JComboBox<>(new String[]{"Select", "Individual", "Team"});

        rbMale = new JRadioButton("Male");
        rbFemale = new JRadioButton("Female");
        rbOther = new JRadioButton("Other");
        ButtonGroup bg = new ButtonGroup();
        bg.add(rbMale); bg.add(rbFemale); bg.add(rbOther);
        JPanel genderPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 6, 0));
        genderPanel.add(rbMale); genderPanel.add(rbFemale); genderPanel.add(rbOther);

        addRow(p, 0, 0, "Student Name *", txtName);
        addRow(p, 0, 1, "Email ID *", txtEmail);
        addRow(p, 0, 2, "Roll Number *", txtRoll);
        addRow(p, 0, 3, "Division *", cmbDivision);
        addRow(p, 0, 4, "Gender *", genderPanel);
        addRow(p, 0, 5, "Event / Workshop *", cmbEvent);

        addRow(p, 1, 0, "ZPRN *", txtZprn);
        addRow(p, 1, 1, "Phone *", txtPhone);
        addRow(p, 1, 2, "Department *", cmbDepartment);
        addRow(p, 1, 3, "Year *", cmbYear);
        addRow(p, 1, 4, "Address", txtAddress);
        addRow(p, 1, 5, "Participation *", cmbMode);

        FocusAdapter upper = new FocusAdapter() {
            @Override public void focusLost(FocusEvent e) {
                txtRoll.setText(txtRoll.getText().trim().toUpperCase());
                txtZprn.setText(txtZprn.getText().trim().toUpperCase());
            }
        };
        txtRoll.addFocusListener(upper);
        txtZprn.addFocusListener(upper);

        JPanel wrapper = new JPanel(new GridBagLayout()); // keeps the form centered
        wrapper.add(p);
        return wrapper;
    }

    // Every label and every input uses the SAME size so all rows line up perfectly
    private static final Dimension LABEL_SIZE = new Dimension(150, 32);
    private static final Dimension FIELD_SIZE = new Dimension(240, 32);
    private static final Font LABEL_FONT = new Font("Segoe UI", Font.BOLD, 13);
    private static final Font FIELD_FONT = new Font("Segoe UI", Font.PLAIN, 14);

    private void addRow(JPanel p, int col, int row, String label, Component field) {
        JLabel lbl = new JLabel(label);
        lbl.setFont(LABEL_FONT);
        lbl.setPreferredSize(LABEL_SIZE);

        field.setPreferredSize(FIELD_SIZE);
        field.setMinimumSize(FIELD_SIZE);
        field.setFont(FIELD_FONT);
        if (field instanceof JPanel) {                 // gender radio buttons
            for (Component c : ((JPanel) field).getComponents()) c.setFont(FIELD_FONT);
        }

        GridBagConstraints g = new GridBagConstraints();
        g.anchor = GridBagConstraints.WEST;
        g.fill = GridBagConstraints.NONE;
        g.gridy = row;

        g.gridx = col * 2;
        g.insets = new Insets(9, col == 0 ? 20 : 30, 9, 8);
        p.add(lbl, g);

        g.gridx = col * 2 + 1;
        g.insets = new Insets(9, 0, 9, col == 0 ? 10 : 20);
        p.add(field, g);
    }

    private JPanel createButtons() {
        JPanel p = new JPanel(new FlowLayout(FlowLayout.CENTER, 14, 10));
        btnSubmit = new JButton("Register");
        btnReset = new JButton("Reset");
        btnView = new JButton("View Registrations");
        btnExit = new JButton("Exit");
        for (JButton b : new JButton[]{btnSubmit, btnReset, btnView, btnExit}) {
            b.setPreferredSize(new Dimension(b == btnView ? 160 : 110, 34));
            b.addActionListener(this);
            p.add(b);
        }
        return p;
    }

    // ---------------- Events ----------------
    @Override
    public void actionPerformed(ActionEvent e) {
        Object s = e.getSource();
        if (s == btnSubmit) submitForm();
        else if (s == btnReset) resetForm();
        else if (s == btnView) showRegistrations();
        else if (s == btnExit) {
            if (JOptionPane.showConfirmDialog(this, "Exit application?", "Exit",
                    JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION) {
                System.exit(0);
            }
        }
    }

    private void submitForm() {
        if (!validateInput()) return;
        String zprn = txtZprn.getText().trim().toUpperCase();

        // Same student cannot register twice for the same event
        for (int i = 0; i < model.getRowCount(); i++) {
            if (model.getValueAt(i, 4).toString().equalsIgnoreCase(zprn)
                    && model.getValueAt(i, 10).equals(cmbEvent.getSelectedItem())) {
                error("This ZPRN is already registered for " + cmbEvent.getSelectedItem() + ".");
                return;
            }
        }
        model.addRow(getFormData());
        saveToFile();
        JOptionPane.showMessageDialog(this,
                "Registration successful!\n\nName: " + txtName.getText().trim()
                + "\nEvent: " + cmbEvent.getSelectedItem()
                + "\nParticipation: " + cmbMode.getSelectedItem(),
                "Success", JOptionPane.INFORMATION_MESSAGE);
        resetForm();
    }

    // Separate window with the table of saved registrations
    private void showRegistrations() {
        JDialog dlg = new JDialog(this, "Registered Participants", true);
        dlg.setSize(1000, 450);
        dlg.setLocationRelativeTo(this);
        dlg.setLayout(new BorderLayout(6, 6));

        JTable table = new JTable(model);
        table.setRowHeight(22);
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        table.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 12));
        TableRowSorter<DefaultTableModel> sorter = new TableRowSorter<>(model);
        table.setRowSorter(sorter);

        JPanel top = new JPanel(new FlowLayout(FlowLayout.LEFT));
        top.add(new JLabel("Search (name / roll / ZPRN / event):"));
        JTextField txtSearch = new JTextField(20);
        top.add(txtSearch);
        top.add(Box.createHorizontalStrut(20));
        top.add(new JLabel("Total Registrations: " + model.getRowCount()));
        txtSearch.getDocument().addDocumentListener(new DocumentListener() {
            void f() {
                String t = txtSearch.getText().trim();
                sorter.setRowFilter(t.isEmpty() ? null
                        : RowFilter.regexFilter("(?i)" + Pattern.quote(t), 0, 2, 4, 10));
            }
            public void insertUpdate(DocumentEvent e) { f(); }
            public void removeUpdate(DocumentEvent e) { f(); }
            public void changedUpdate(DocumentEvent e) { f(); }
        });

        JButton btnDelete = new JButton("Delete Selected");
        JButton btnClose = new JButton("Close");
        btnDelete.addActionListener(ev -> {
            int vr = table.getSelectedRow();
            if (vr < 0) { error("Select a record to delete."); return; }
            if (JOptionPane.showConfirmDialog(dlg, "Delete the selected record?", "Confirm",
                    JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION) {
                model.removeRow(table.convertRowIndexToModel(vr));
                saveToFile();
            }
        });
        btnClose.addActionListener(ev -> dlg.dispose());
        JPanel bottom = new JPanel(new FlowLayout(FlowLayout.CENTER, 12, 8));
        bottom.add(btnDelete);
        bottom.add(btnClose);

        dlg.add(top, BorderLayout.NORTH);
        dlg.add(new JScrollPane(table), BorderLayout.CENTER);
        dlg.add(bottom, BorderLayout.SOUTH);
        dlg.setVisible(true);
    }

    // ---------------- Helpers ----------------
    private boolean validateInput() {
        String name = txtName.getText().trim();
        String email = txtEmail.getText().trim();
        String roll = txtRoll.getText().trim();
        String zprn = txtZprn.getText().trim();
        String phone = txtPhone.getText().trim();

        if (!name.matches("[A-Za-z ]+")) { error("Enter a valid name (letters and spaces only)."); return false; }
        if (!email.matches("^[\\w.+-]+@[\\w-]+\\.[\\w.]+$")) { error("Enter a valid email ID."); return false; }
        if (!roll.matches("[A-Za-z0-9]{1,15}")) { error("Roll number can contain letters and digits only (e.g. IT2333)."); return false; }
        if (cmbDivision.getSelectedIndex() == 0) { error("Please select a division."); return false; }
        if (!zprn.matches("[A-Za-z0-9]{6,15}")) { error("ZPRN must be 6-15 letters/digits (e.g. 125UIT1161)."); return false; }
        if (!phone.matches("[6-9]\\d{9}")) { error("Enter a valid 10-digit phone number."); return false; }
        if (cmbDepartment.getSelectedIndex() == 0) { error("Please select a department."); return false; }
        if (cmbYear.getSelectedIndex() == 0) { error("Please select a year."); return false; }
        if (!rbMale.isSelected() && !rbFemale.isSelected() && !rbOther.isSelected()) {
            error("Please select gender."); return false;
        }
        if (cmbEvent.getSelectedIndex() == 0) { error("Please select an event / workshop."); return false; }
        if (cmbMode.getSelectedIndex() == 0) { error("Please select participation type."); return false; }
        return true;
    }

    private Object[] getFormData() {
        String gender = rbMale.isSelected() ? "Male" : rbFemale.isSelected() ? "Female" : "Other";
        return new Object[]{
            txtName.getText().trim(), txtEmail.getText().trim(),
            txtRoll.getText().trim().toUpperCase(), cmbDivision.getSelectedItem(),
            txtZprn.getText().trim().toUpperCase(), txtPhone.getText().trim(),
            cmbDepartment.getSelectedItem(), cmbYear.getSelectedItem(), gender,
            txtAddress.getText().trim().replace(";", ","),
            cmbEvent.getSelectedItem(), cmbMode.getSelectedItem()
        };
    }

    private void resetForm() {
        txtName.setText(""); txtEmail.setText(""); txtRoll.setText("");
        txtZprn.setText(""); txtPhone.setText(""); txtAddress.setText("");
        cmbDivision.setSelectedIndex(0);
        cmbDepartment.setSelectedIndex(0);
        cmbYear.setSelectedIndex(0);
        cmbEvent.setSelectedIndex(0);
        cmbMode.setSelectedIndex(0);
        rbMale.setSelected(false); rbFemale.setSelected(false); rbOther.setSelected(false);
        txtName.requestFocus();
    }

    // ---------------- File handling ----------------
    private void saveToFile() {
        try (PrintWriter pw = new PrintWriter(new FileWriter(FILE_NAME))) {
            for (int i = 0; i < model.getRowCount(); i++) {
                StringBuilder sb = new StringBuilder();
                for (int j = 0; j < model.getColumnCount(); j++) {
                    if (j > 0) sb.append(";");
                    sb.append(model.getValueAt(i, j));
                }
                pw.println(sb);
            }
        } catch (IOException ex) {
            error("Could not save data: " + ex.getMessage());
        }
    }

    private void loadFromFile() {
        File f = new File(FILE_NAME);
        if (!f.exists()) return;
        try (BufferedReader br = new BufferedReader(new FileReader(f))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(";", -1);
                if (parts.length == COLUMNS.length) model.addRow(parts);
            }
        } catch (IOException ex) {
            error("Could not load data: " + ex.getMessage());
        }
    }

    private void error(String m) { JOptionPane.showMessageDialog(this, m, "Error", JOptionPane.ERROR_MESSAGE); }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(StudentRegistrationForm::new);
    }
}
