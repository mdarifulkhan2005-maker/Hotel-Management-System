package ui;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import model.Room;
import service.HotelService;

public class HotelManagementGUI extends JFrame {
    private JTextField txtId = new JTextField();
    private JComboBox<String> cmbType = new JComboBox<>(new String[]{"Standard", "Deluxe", "Suite"});
    private JTextField txtPrice = new JTextField();
    private JComboBox<String> cmbStatus = new JComboBox<>(new String[]{"Available", "Occupied"});
    private DefaultTableModel tableModel;
    private JTable roomTable;
    private HotelService hotelService = new HotelService();

    public HotelManagementGUI() {
        setTitle("Hotel Management System");
        setSize(1050, 620);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel main = new JPanel(new BorderLayout(12, 12));
        main.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        JLabel title = new JLabel("HOTEL MANAGEMENT SYSTEM", SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 26));
        title.setForeground(new Color(25, 70, 125));
        main.add(title, BorderLayout.NORTH);

        JPanel form = new JPanel(new GridLayout(4, 2, 10, 12));
        form.setBorder(BorderFactory.createTitledBorder("Room Information"));
        form.add(new JLabel("Room ID:")); form.add(txtId);
        form.add(new JLabel("Room Type:")); form.add(cmbType);
        form.add(new JLabel("Price per Night:")); form.add(txtPrice);
        form.add(new JLabel("Status:")); form.add(cmbStatus);

        String[] columns = {"Room ID", "Room Type", "Price per Night", "Status"};
        tableModel = new DefaultTableModel(columns, 0) {
            @Override public boolean isCellEditable(int row, int column) { return false; }
        };
        roomTable = new JTable(tableModel);
        roomTable.setRowHeight(25);
        JScrollPane scroll = new JScrollPane(roomTable);
        scroll.setBorder(BorderFactory.createTitledBorder("Room List"));

        JPanel center = new JPanel(new GridLayout(1, 2, 12, 12));
        center.add(form); center.add(scroll);
        main.add(center, BorderLayout.CENTER);

        JPanel buttons = new JPanel(new GridLayout(1, 5, 8, 8));
        JButton add = new JButton("Add Room");
        JButton update = new JButton("Update");
        JButton delete = new JButton("Delete");
        JButton search = new JButton("Search");
        JButton clear = new JButton("Clear");
        buttons.add(add); buttons.add(update); buttons.add(delete);
        buttons.add(search); buttons.add(clear);
        main.add(buttons, BorderLayout.SOUTH);
        add(main);

        add.addActionListener(e -> addRoom());
        update.addActionListener(e -> updateRoom());
        delete.addActionListener(e -> deleteRoom());
        search.addActionListener(e -> searchRoom());
        clear.addActionListener(e -> clearFields());
        roomTable.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting() && roomTable.getSelectedRow() >= 0)
                loadSelectedRoom();
        });

        refreshTable();
        setVisible(true);
    }

    private boolean validateFields() {
        if (txtId.getText().trim().isEmpty() || txtPrice.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter Room ID and price.");
            return false;
        }
        try {
            double price = Double.parseDouble(txtPrice.getText().trim());
            if (price <= 0) {
                JOptionPane.showMessageDialog(this, "Price must be greater than zero.");
                return false;
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Please enter a valid price.");
            return false;
        }
        return true;
    }

    private Room makeRoom() {
        return hotelService.createRoom(txtId.getText().trim(),
            (String)cmbType.getSelectedItem(),
            Double.parseDouble(txtPrice.getText().trim()),
            (String)cmbStatus.getSelectedItem());
    }

    private void addRoom() {
        if (!validateFields()) return;
        if (hotelService.addRoom(makeRoom())) {
            refreshTable();
            JOptionPane.showMessageDialog(this, "Room added successfully!");
            clearFields();
        } else JOptionPane.showMessageDialog(this, "Room ID already exists!");
    }

    private void searchRoom() {
        Room room = hotelService.searchRoom(txtId.getText().trim());
        if (room == null) {
            JOptionPane.showMessageDialog(this, "Room not found!");
            return;
        }
        txtPrice.setText(String.valueOf(room.getPricePerNight()));
        cmbType.setSelectedItem(room.getRoomType());
        cmbStatus.setSelectedItem(room.getStatus());
        JOptionPane.showMessageDialog(this, room.getRoomDescription());
    }

    private void updateRoom() {
        if (!validateFields()) return;
        boolean updated = hotelService.updateRoom(txtId.getText().trim(),
            (String)cmbType.getSelectedItem(),
            Double.parseDouble(txtPrice.getText().trim()),
            (String)cmbStatus.getSelectedItem());
        if (updated) {
            refreshTable();
            JOptionPane.showMessageDialog(this, "Room updated successfully!");
        } else JOptionPane.showMessageDialog(this, "Room not found!");
    }

    private void deleteRoom() {
        String id = txtId.getText().trim();
        if (id.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter Room ID.");
            return;
        }
        int choice = JOptionPane.showConfirmDialog(this,
            "Are you sure you want to delete this room?",
            "Delete Confirmation", JOptionPane.YES_NO_OPTION);
        if (choice == JOptionPane.YES_OPTION) {
            if (hotelService.deleteRoom(id)) {
                refreshTable();
                JOptionPane.showMessageDialog(this, "Room deleted successfully!");
                clearFields();
            } else JOptionPane.showMessageDialog(this, "Room not found!");
        }
    }

    private void refreshTable() {
        tableModel.setRowCount(0);
        for (Room room : hotelService.getAllRooms()) {
            tableModel.addRow(new Object[]{room.getRoomId(), room.getRoomType(),
                room.getPricePerNight(), room.getStatus()});
        }
    }

    private void loadSelectedRoom() {
        int row = roomTable.getSelectedRow();
        txtId.setText(tableModel.getValueAt(row, 0).toString());
        cmbType.setSelectedItem(tableModel.getValueAt(row, 1).toString());
        txtPrice.setText(tableModel.getValueAt(row, 2).toString());
        cmbStatus.setSelectedItem(tableModel.getValueAt(row, 3).toString());
    }

    private void clearFields() {
        txtId.setText("");
        txtPrice.setText("");
        cmbType.setSelectedIndex(0);
        cmbStatus.setSelectedIndex(0);
        roomTable.clearSelection();
    }
}
