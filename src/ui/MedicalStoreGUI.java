
package ui;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

import model.Medicine;
import service.MedicineService;

public class MedicalStoreGUI extends JFrame {

    private JTextField txtId;
    private JTextField txtName;
    private JTextField txtCompany;
    private JTextField txtPrice;
    private JTextField txtQuantity;
    private JTextField txtExpiry;

    private JButton btnAdd;
    private JButton btnUpdate;
    private JButton btnDelete;
    private JButton btnSearch;
    private JButton btnClear;

    private JTable medicineTable;
    private DefaultTableModel tableModel;

    private MedicineService medicineService;

    public MedicalStoreGUI() {

        medicineService = new MedicineService();

        setTitle("Medical Store Management System");
        setSize(1150, 650);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel mainPanel = new JPanel(
            new BorderLayout(10, 10)
        );

        JLabel heading = new JLabel(
            "MEDICAL STORE MANAGEMENT SYSTEM",
            SwingConstants.CENTER
        );

        heading.setFont(
            new Font("Arial", Font.BOLD, 25)
        );

        mainPanel.add(heading, BorderLayout.NORTH);

        JPanel formPanel = new JPanel(
            new GridLayout(6, 2, 10, 15)
        );

        formPanel.setBorder(
            BorderFactory.createTitledBorder(
                "Medicine Information"
            )
        );

        formPanel.add(new JLabel("Medicine ID:"));
        txtId = new JTextField();
        formPanel.add(txtId);

        formPanel.add(new JLabel("Medicine Name:"));
        txtName = new JTextField();
        formPanel.add(txtName);

        formPanel.add(new JLabel("Company:"));
        txtCompany = new JTextField();
        formPanel.add(txtCompany);

        formPanel.add(new JLabel("Price:"));
        txtPrice = new JTextField();
        formPanel.add(txtPrice);

        formPanel.add(new JLabel("Quantity:"));
        txtQuantity = new JTextField();
        formPanel.add(txtQuantity);

        formPanel.add(new JLabel("Expiry Date:"));
        txtExpiry = new JTextField();
        formPanel.add(txtExpiry);

        String[] columns = {
            "Medicine ID",
            "Name",
            "Company",
            "Price",
            "Quantity",
            "Expiry Date"
        };

        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(
                int row, int column
            ) {
                return false;
            }
        };

        medicineTable = new JTable(tableModel);

        JScrollPane scrollPane = new JScrollPane(
            medicineTable
        );

        scrollPane.setBorder(
            BorderFactory.createTitledBorder(
                "Medicine Records"
            )
        );

        JPanel centerPanel = new JPanel(
            new GridLayout(1, 2, 15, 15)
        );

        centerPanel.add(formPanel);
        centerPanel.add(scrollPane);

        mainPanel.add(
            centerPanel, BorderLayout.CENTER
        );

        JPanel buttonPanel = new JPanel(
            new GridLayout(1, 5, 10, 10)
        );

        btnAdd = new JButton("Add Medicine");
        btnUpdate = new JButton("Update");
        btnDelete = new JButton("Delete");
        btnSearch = new JButton("Search");
        btnClear = new JButton("Clear");

        buttonPanel.add(btnAdd);
        buttonPanel.add(btnUpdate);
        buttonPanel.add(btnDelete);
        buttonPanel.add(btnSearch);
        buttonPanel.add(btnClear);

        mainPanel.add(
            buttonPanel, BorderLayout.SOUTH
        );

        add(mainPanel);

        btnAdd.addActionListener(e -> addMedicine());
        btnSearch.addActionListener(e -> searchMedicine());
        btnUpdate.addActionListener(e -> updateMedicine());
        btnDelete.addActionListener(e -> deleteMedicine());
        btnClear.addActionListener(e -> clearFields());

        medicineTable.getSelectionModel()
            .addListSelectionListener(e -> {
                if (!e.getValueIsAdjusting()) {
                    loadSelectedMedicine();
                }
            });

        setVisible(true);
    }

    private void addMedicine() {

        if (!validateFields()) {
            return;
        }

        String id = txtId.getText().trim();
        String name = txtName.getText().trim();
        String company = txtCompany.getText().trim();
        double price = Double.parseDouble(
            txtPrice.getText().trim()
        );
        int quantity = Integer.parseInt(
            txtQuantity.getText().trim()
        );
        String expiry = txtExpiry.getText().trim();

        Medicine medicine = new Medicine(
            id, name, company, price, quantity, expiry
        );

        boolean added = medicineService.addMedicine(medicine);

        if (added) {
            refreshTable();

            JOptionPane.showMessageDialog(
                this,
                "Medicine added successfully!"
            );

            clearFields();

        } else {
            JOptionPane.showMessageDialog(
                this,
                "Medicine ID already exists!"
            );
        }
    }

    private void searchMedicine() {

        String id = txtId.getText().trim();

        if (id.isEmpty()) {
            JOptionPane.showMessageDialog(
                this,
                "Please enter Medicine ID."
            );
            return;
        }

        Medicine medicine =
            medicineService.searchMedicine(id);

        if (medicine != null) {

            txtName.setText(medicine.getName());
            txtCompany.setText(medicine.getCompany());

            txtPrice.setText(
                String.valueOf(medicine.getPrice())
            );

            txtQuantity.setText(
                String.valueOf(medicine.getQuantity())
            );

            txtExpiry.setText(medicine.getExpiryDate());

            JOptionPane.showMessageDialog(
                this,
                "Medicine found successfully!"
            );

        } else {
            JOptionPane.showMessageDialog(
                this,
                "Medicine not found!"
            );
        }
    }

    private void updateMedicine() {

        if (!validateFields()) {
            return;
        }

        String id = txtId.getText().trim();
        String name = txtName.getText().trim();
        String company = txtCompany.getText().trim();
        double price = Double.parseDouble(
            txtPrice.getText().trim()
        );
        int quantity = Integer.parseInt(
            txtQuantity.getText().trim()
        );
        String expiry = txtExpiry.getText().trim();

        boolean updated = medicineService.updateMedicine(
            id, name, company, price, quantity, expiry
        );

        if (updated) {

            refreshTable();

            JOptionPane.showMessageDialog(
                this,
                "Medicine updated successfully!"
            );

            clearFields();

        } else {
            JOptionPane.showMessageDialog(
                this,
                "Medicine not found!"
            );
        }
    }

    private void deleteMedicine() {

        String id = txtId.getText().trim();

        if (id.isEmpty()) {
            JOptionPane.showMessageDialog(
                this,
                "Please enter Medicine ID."
            );
            return;
        }

        Medicine medicine =
            medicineService.searchMedicine(id);

        if (medicine == null) {
            JOptionPane.showMessageDialog(
                this,
                "Medicine not found!"
            );
            return;
        }

        int choice = JOptionPane.showConfirmDialog(
            this,
            "Are you sure you want to delete this medicine?",
            "Delete Confirmation",
            JOptionPane.YES_NO_OPTION
        );

        if (choice == JOptionPane.YES_OPTION) {

            medicineService.deleteMedicine(id);

            refreshTable();

            JOptionPane.showMessageDialog(
                this,
                "Medicine deleted successfully!"
            );

            clearFields();
        }
    }

    private void clearFields() {

        txtId.setText("");
        txtName.setText("");
        txtCompany.setText("");
        txtPrice.setText("");
        txtQuantity.setText("");
        txtExpiry.setText("");

        medicineTable.clearSelection();
    }

    private boolean validateFields() {

        String id = txtId.getText().trim();
        String name = txtName.getText().trim();
        String company = txtCompany.getText().trim();
        String priceText = txtPrice.getText().trim();
        String quantityText = txtQuantity.getText().trim();
        String expiry = txtExpiry.getText().trim();

        if (id.isEmpty() || name.isEmpty() ||
            company.isEmpty() || priceText.isEmpty() ||
            quantityText.isEmpty() || expiry.isEmpty()) {

            JOptionPane.showMessageDialog(
                this,
                "Please fill in all fields."
            );

            return false;
        }

        try {

            double price = Double.parseDouble(priceText);
            int quantity = Integer.parseInt(quantityText);

            if (price <= 0 || quantity < 0) {
                JOptionPane.showMessageDialog(
                    this,
                    "Price must be positive and quantity cannot be negative."
                );
                return false;
            }

        } catch (NumberFormatException ex) {

            JOptionPane.showMessageDialog(
                this,
                "Please enter valid price and quantity."
            );

            return false;
        }

        return true;
    }

    private void refreshTable() {

        tableModel.setRowCount(0);

        for (Medicine m : medicineService.getAllMedicines()) {

            Object[] row = {
                m.getMedicineId(),
                m.getName(),
                m.getCompany(),
                m.getPrice(),
                m.getQuantity(),
                m.getExpiryDate()
            };

            tableModel.addRow(row);
        }
    }

    private void loadSelectedMedicine() {

        int selectedRow = medicineTable.getSelectedRow();

        if (selectedRow >= 0) {

            txtId.setText(
                tableModel.getValueAt(selectedRow, 0).toString()
            );

            txtName.setText(
                tableModel.getValueAt(selectedRow, 1).toString()
            );

            txtCompany.setText(
                tableModel.getValueAt(selectedRow, 2).toString()
            );

            txtPrice.setText(
                tableModel.getValueAt(selectedRow, 3).toString()
            );

            txtQuantity.setText(
                tableModel.getValueAt(selectedRow, 4).toString()
            );

            txtExpiry.setText(
                tableModel.getValueAt(selectedRow, 5).toString()
            );
        }
    }
}
